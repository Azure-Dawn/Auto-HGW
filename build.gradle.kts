import net.labymod.labygradle.common.internal.labymod.addon.model.AddonPermission

plugins {
    id("net.labymod.labygradle")
    id("net.labymod.labygradle.addon")
}

val versions = providers.gradleProperty("net.labymod.minecraft-versions").get().split(";")

group = "dev.azure.dawn"
version = providers.environmentVariable("VERSION").getOrElse("1.0.0")

labyMod {
    defaultPackageName = "dev.azure.dawn.autohgw"

    minecraft {
        registerVersion(versions.toTypedArray()) {
            runs {
                getByName("client") {
                    // Set devLogin = true to use a Minecraft account in the development client.
                }
            }
        }
    }

    addonInfo {
        namespace = "autohgws"
        displayName = "AutoHGW"
        author = "gvvv"
        description = "Pressing a Configurable Hotkey Automatically Sends Exactly `HGW` into the Chat. no Prefix, no Slash, no extra Text — just `HGW`."
        minecraftVersion = "*"
        version = rootProject.version.toString()

        permission(
            AddonPermission.FILE_SYSTEM,
            AddonPermission.EXTERNAL_SERVERS_GET
        )
    }
}

subprojects {
    plugins.apply("net.labymod.labygradle")
    plugins.apply("net.labymod.labygradle.addon")

    group = rootProject.group
    version = rootProject.version

    extensions.findByType(JavaPluginExtension::class.java)?.apply {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}
