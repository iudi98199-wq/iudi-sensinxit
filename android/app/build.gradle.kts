plugins {
    id("com.android.application")
}

android {
    namespace = "com.iudi.sensixit"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.iudi.sensixit"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
}

val gameArchive = rootProject.file("../IUDI_SENSIX_MASSINHA_FPS.zip")
val generatedGameAssets = layout.buildDirectory.dir("generated/gameAssets")

android.sourceSets.getByName("main").assets.srcDir(generatedGameAssets)

tasks.register<Copy>("extractGameHtml") {
    inputs.file(gameArchive)
    from(zipTree(gameArchive)) {
        include("IUDI_SENSIX_MASSINHA_FPS/IUDI_SENSIX_MASSINHA_FPS.html")
        eachFile {
            path = "index.html"
        }
        includeEmptyDirs = false
    }
    into(generatedGameAssets)
    doFirst {
        if (!gameArchive.isFile) {
            throw GradleException("Não foi possível encontrar o ZIP do jogo: $gameArchive")
        }
    }
}

tasks.named("preBuild").configure {
    dependsOn("extractGameHtml")
}
