plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    gradlePluginPortal()
    maven("https://maven.kikugie.dev/releases")
}

dependencies {
    implementation("com.gradleup.shadow:shadow-gradle-plugin:9.6.1")
    implementation("me.modmuss50:mod-publish-plugin:2.2.1")
    implementation("dev.kikugie:stonecutter:0.10.2")
}
