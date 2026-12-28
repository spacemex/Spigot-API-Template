plugins {
    java
}

val pluginVersion = providers.gradleProperty("version").get()
val mavenGroup = providers.gradleProperty("maven_group").get()

group = mavenGroup
version = pluginVersion

repositories {
    mavenCentral()

    maven(url = uri("https://hub.spigotmc.org/nexus/content/repositories/snapshots/"))
}

val spigotTarget = providers.gradleProperty("spigot_target_api").get()

dependencies {
    implementation("org.spigotmc:spigot-api:$spigotTarget")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

val pluginName = providers.gradleProperty("plugin_name").get()
val entryPoint = providers.gradleProperty("entry_point").get()
val targetedMinecraftVersion = providers.gradleProperty("minecraft_version").get()

tasks.processResources {
    val props = mapOf(
        "plugin_version" to pluginVersion,
        "plugin_name" to pluginName,
        "entry_point" to entryPoint,
        "api" to targetedMinecraftVersion
    )

    inputs.properties(props)

    filesMatching("plugin.yml") {
        expand(props)
    }
}

extensions.configure<BasePluginExtension> {
    archivesName.set("$pluginName-$pluginVersion+$targetedMinecraftVersion")
}

extensions.configure<JavaPluginExtension> {
    withSourcesJar()

    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.release.set(25)
}

tasks.withType<Javadoc> {
    options.encoding = "UTF-8"
}

tasks.withType<AbstractArchiveTask> {
    archiveVersion.set("")
}

tasks.withType<Jar> {
    if (rootProject.file("LICENSE").exists()) {
        from(rootProject.file("LICENSE")) {
            into("META-INF")
        }
    }
}