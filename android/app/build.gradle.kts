plugins { id("com.android.application") }

android {
    namespace = "fr.atable.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "fr.atable.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
    buildTypes {
        getByName("debug") { applicationIdSuffix = ".debug"; resValue("string", "app_name", "À table ! (test)") }
        getByName("release") { resValue("string", "app_name", "À table !"); isMinifyEnabled = false }
    }
    buildFeatures { resValues = true }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}

dependencies { implementation("androidx.webkit:webkit:1.12.1") }

// L'interface est le fichier index.html du dépôt : on le recopie à chaque compilation
val copyWeb by tasks.registering(Copy::class) {
    from("../../index.html"); into("src/main/assets/www")
}
tasks.matching { it.name == "preBuild" }.configureEach { dependsOn(copyWeb) }
