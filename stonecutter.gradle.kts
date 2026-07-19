plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.2.x-fabric"

stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    properties {
        tags(version, loader)
    }

    constants {
        match(loader, "fabric", "neoforge")
    }

    swaps["mod_version"] = "\"${properties.get<String>("mod.version")}\";"
    swaps["minecraft"] = "\"${node.metadata.version}\";"
    dependencies["fapi"] = properties.getOrNull<String>("deps.fabric_api") ?: "0"
    dependencies["trutils"] = properties.getOrNull<String>("deps.trutils") ?: "0"

    constants["fabric_model_loading_api"] = (properties.getOrNull<String>("compat.fabric_model_loading_api") ?: "true") == "true"

    replacements {
        string(current.parsed >= "1.21.11") {
            replace("ResourceLocation", "Identifier")
        }

        string(current.parsed <= "1.21.11") {
            replace("net.minecraft.client.renderer.block.dispatch.SingleVariant", "net.minecraft.client.renderer.block.model.SingleVariant")
        }

        string(current.parsed >= "26.1") {
            replace("accessWidener v1 named", "accessWidener v1 official")
        }
    }
}
