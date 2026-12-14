plugins {
    id("dev.kikugie.loom-back-compat")
    id("com.modrinth.minotaur")
    alias(ft.plugins.fabric)
    alias(ft.plugins.mixin)
}

// DO NOT set group = ...!
version = "${property("mod.version")}+${sc.current.version}"
base.archivesName = "${property("mod.id") as String}-fabric"

val requiredJava: JavaVersion = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    sc.current.parsed >= "1.20.5" -> JavaVersion.VERSION_21
    sc.current.parsed >= "1.18" -> JavaVersion.VERSION_17
    sc.current.parsed >= "1.17" -> JavaVersion.VERSION_16
    else -> JavaVersion.VERSION_1_8
}

val compatibleVersions: List<String> = sc.properties.rawOrNull("mod", "mc_releases")
    ?.asList().orEmpty().map { it.toString() }

repositories {
    fun strictMaven(url: String, alias: String, vararg groups: String) = exclusiveContent {
        forRepository { maven(url) { name = alias } }
        filter { groups.forEach(::includeGroup) }
    }

    strictMaven("https://www.cursemaven.com", "CurseForge", "curse.maven")
    strictMaven("https://api.modrinth.com/maven", "Modrinth", "maven.modrinth")
}

dependencies {
    minecraft("com.mojang:minecraft:${sc.current.version}")
    loomx.applyMojangMappings()

    modImplementation("net.fabricmc:fabric-loader:${property("deps.fabric_loader")}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric_api")}")

    if (sc.properties.getOrNull("deps.trutils") != null) {
        modImplementation("maven.modrinth:trutils:${property("deps.trutils")}")
    }
}

loom {
    splitEnvironmentSourceSets()

    mods {
        create("codec2schema") {
            sourceSet(sourceSets.main.get())
            sourceSet(sourceSets.getByName("client"))
        }
    }

    fabricModJsonPath = rootProject.file("src/main/resources/fabric.mod.json")

    val awFile = rootProject.file("src/main/resources/codec2schema.accesswidener")
    accessWidenerPath = sc.process(awFile, "build/processed.aw")

    decompilerOptions.named("vineflower") {
        options.put("mark-corresponding-synthetics", "1")
    }

    runConfigs.all {
        preferGradleTask = true
        generateRunConfig = true
        runDirectory = rootProject.file("run")
    }
}

java {
    withSourcesJar()
    targetCompatibility = requiredJava
    sourceCompatibility = requiredJava

    toolchain {
        vendor = JvmVendorSpec.ADOPTIUM
        languageVersion = JavaLanguageVersion.of(requiredJava.majorVersion)
    }
}

fletchingTable {
    fabric.configure(sourceSets.main) {
        sourceSet(sourceSets.getByName("client"))
        entrypoint("codec2schema:common", "io.github.tr100000.codec2schema.api.Codec2SchemaPlugin")
    }

    mixins.configure(sourceSets.main) {
        mixin("codec2schema.mixins.json")
    }
    mixins.configure(sourceSets.getByName("client")) {
        mixin("codec2schema.client.mixins.json") {
            env("CLIENT")
        }
    }
}

tasks {
    val fullVersion = version

    processResources {
        fun MutableMap<String, String>.register(key: String, property: String) {
            val value: String = sc.properties[property]
            inputs.property(key, value)
            set(key, value)
        }

        val props = buildMap {
            register("id", "mod.id")
            register("name", "mod.name")
            register("minecraft", "mod.mc_compat")
        }

        filesMatching("fabric.mod.json") {
            expand(props + ("version" to fullVersion))
        }

        val mixinJava = "JAVA_${requiredJava.majorVersion}"
        filesMatching("*.mixins.json") { expand("java" to mixinJava) }

        exclude("META-INF/neoforge.mods.toml")
    }

    // Includes the license file in the built mod
    withType<Jar> {
        val name = project.property("mod.id")
        inputs.property("mod_id", name)
        from("../../LICENSE") { rename { "$it-$name" } }
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        description = "Builds mod jars and copies results to `build/libs/{mod version}/`"

        inputs.property("version", project.property("mod.version"))
        from(loomx.modJar.flatMap { it.archiveFile }, loomx.modSourcesJar.flatMap { it.archiveFile })
        into(rootProject.layout.buildDirectory.file("libs/${project.property("mod.version")}"))
    }
}

modrinth {
    projectId.set("codec2schema")
    versionNumber.set("${version}-fabric")
    versionName.set("${version}-fabric")
    changelog = rootProject.file("CHANGELOG.md").readText()
    uploadFile.set(loomx.modJar)
    additionalFiles.add(loomx.modSourcesJar)
    compatibleVersions.forEach { gameVersions.add(it.trim()) }
}
