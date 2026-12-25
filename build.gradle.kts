plugins {
    kotlin("jvm") version "2.5.0"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    testImplementation(kotlin("test"))
}

kotlin {
    compilerOptions {
        allWarningsAsErrors.set(true)
    }
}

application {
    mainClass.set("MainKt")
}

tasks.register<JavaExec>("figures") {
    description = "Draws the figures again."
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("figures.FiguresKt")
}

tasks.test {
    useJUnitPlatform()
    // GuideTest reads these files, so a change in them must run the tests again.
    inputs.file("docs/guide.md")
    inputs.dir("src/main/kotlin")
}
