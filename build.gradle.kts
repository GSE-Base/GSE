plugins {
    id("java")
    id("java-library")
}

group = "com.gse"
version = "1.0"

allprojects {
    repositories {
        mavenCentral()
        maven("https://maven.lenni0451.net/snapshots")
        maven("https://central.sonatype.com/repository/maven-snapshots")
        maven("https://oss.sonatype.org/content/repositories/snapshots/")
        maven("https://s01.oss.sonatype.org/content/repositories/snapshots/")
    }

    group = "com.gse"
    version = "1.0"
}

dependencies {
    annotationProcessor(rootProject.libs.projectlombok.lombok)
    implementation(rootProject.libs.projectlombok.lombok)
    implementation(rootProject.libs.google.gson)

    api(libs.lwjgl.base)
    api(libs.lwjgl.glfw)
    api(libs.lwjgl.opengl)

    api(libs.gdx.base)
    api(libs.gdx.backend)
    api(libs.gdx.box2d)

    api(libs.gdx.spine)

    api(libs.raphimc.thingl)
    api(libs.raphimc.audiomixer)

    api(libs.commons.core)
    api(libs.commons.animations)
}

subprojects {
    apply(plugin = "java")

    dependencies {
        annotationProcessor(rootProject.libs.projectlombok.lombok)
        implementation(rootProject.libs.projectlombok.lombok)
        implementation(rootProject.libs.google.gson)
    }
}