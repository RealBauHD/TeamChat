plugins {
    alias(libs.plugins.shadow)
}

repositories {
    maven("https://libraries.minecraft.net/")
}

dependencies {
    implementation(project(":teamchat-common"))

    implementation(libs.adventure.platform.bungeecord)
    implementation(libs.minimessage)

    compileOnly("net.md-5:bungeecord-api:1.21-R0.4")
}

tasks.shadowJar {
    relocate("net.kyori", "dev.bauhd.libs.net.kyori")
}