plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.4.x-fabric"

stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    properties {
        tags(version, loader)
    }

    constants {
        match(loader, "fabric", "neoforge")
    }

    swaps["mod_version"] = "\"${properties["mod.version"]}\";"
    swaps["minecraft"] = "\"${node.metadata.version}\";"
    targets["fapi"] = properties.getOrNull("deps.fabric_api") ?: "0"
    targets["trutils"] = properties.getOrNull("deps.trutils") ?: "0"

    constants["fabric_model_loading_api"] = (properties.getOrNull("compat.fabric_model_loading_api") ?: "true") == "true"

    replacements {
        string(current.parsed >= "1.21.11") {
            replace("ResourceLocation", "Identifier")
        }

        string(current.parsed <= "1.21.11") {
            replace("net.minecraft.client.renderer.block.dispatch.SingleVariant", "net.minecraft.client.renderer.block.model.SingleVariant")
            replace("net.minecraft.client.renderer.block.dispatch.BlockStateModelDispatcher", "net.minecraft.client.renderer.block.model.BlockModelDefinition")
        }

        string(current.parsed >= "26.1") {
            replace("accessWidener v1 named", "accessWidener v1 official")
        }

        string(current.parsed >= "26.3") {
            replace("net.minecraft.resources.RegistryFileCodec", "net.minecraft.core.registries.codec.RegistryFileCodec")
            replace("net.minecraft.resources.RegistryFixedCodec", "net.minecraft.core.registries.codec.RegistryFixedCodec")
            replace("net.minecraft.resources.HolderSetCodec", "net.minecraft.core.registries.codec.HolderSetCodec")
            replace("net/minecraft/resources/RegistryFileCodec", "net/minecraft/core/registries/codec/RegistryFileCodec")
            replace("net/minecraft/resources/RegistryFixedCodec", "net/minecraft/core/registries/codec/RegistryFixedCodec")
        }
    }
}
