plugins {
    kotlin("multiplatform") version "2.4.10"
}
kotlin {
    jvm()
    jvmToolchain(21)
    iosArm64()
    iosSimulatorArm64()
    sourceSets {
        commonTest.dependencies { implementation(kotlin("test")) }
    }
}
