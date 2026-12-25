import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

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

// The same checks run twice: on the learner's files, and on the solutions.
fun exercises(name: String, folder: String, about: String): TaskProvider<Test> {
    val set = sourceSets.create(name)
    kotlin.sourceSets.named(name) { kotlin.srcDirs("exercises/$folder", "exercises/checks") }
    dependencies {
        add("${name}Implementation", sourceSets.main.get().output)
        add("${name}Implementation", "org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
        add("${name}Implementation", kotlin("test-junit5"))
    }
    return tasks.register<Test>(if (name == "practice") name else "checkSolutions") {
        group = "verification"
        description = about
        testClassesDirs = set.output.classesDirs
        classpath = set.runtimeClasspath
        useJUnitPlatform()
        inputs.dir("data")
        testLogging {
            events("passed", "failed")
            exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.SHORT
        }
    }
}

exercises("practice", "start", "Checks your own answers in exercises/start.")
val checkSolutions = exercises("solutions", "solutions", "Checks the solutions.")

// An unused name in a half-finished exercise is no reason to refuse it.
tasks.named<KotlinCompile>("compilePracticeKotlin") {
    compilerOptions.allWarningsAsErrors.set(false)
}

tasks.check {
    dependsOn(checkSolutions, "compilePracticeKotlin")
}

fun writer(name: String, about: String, main: String) = tasks.register<JavaExec>(name) {
    description = about
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set(main)
}

writer("figures", "Draws the figures again.", "figures.FiguresKt")
writer("site", "Puts the lessons and puzzles into docs/practice.html.", "site.SiteKt")

tasks.test {
    useJUnitPlatform()
    // The tests read these files, so a change in them must run the tests again.
    inputs.dir("docs")
    inputs.dir("data")
    inputs.dir("src/main/kotlin")
    inputs.files(fileTree("android/app/src/main/kotlin"))
}
