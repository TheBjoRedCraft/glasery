plugins {
    kotlin("jvm") version "2.4.20"
    id("xyz.jpenilla.run-paper") version "3.1.0"
    id("de.eldoria.plugin-yml.paper") version "0.9.0"
    id("com.gradleup.shadow") version "9.2.2"
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}


paper {
    main = "dev.thebjoredcraft.glasery.paper.example.PaperMain"
    apiVersion = "26.3"
    foliaSupported = true

    authors = listOf("TheBjoRedCraft")
}

dependencies {
    api(projects.glaseryApi)
    compileOnly("io.papermc.paper:paper-api:26.3.build.201-stable")
    implementation("com.github.shynixn.mccoroutine:mccoroutine-folia-api:2.23.0")
    implementation("com.github.shynixn.mccoroutine:mccoroutine-folia-core:2.23.0")
}
