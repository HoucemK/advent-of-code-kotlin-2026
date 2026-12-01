plugins {
    kotlin("jvm") version "2.4.21"
    application
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.9.3"
    }

    named<JavaExec>("run") {
        mainClass = project.findProperty("mainClass") as String? ?: "Day01Kt"
    }
}
