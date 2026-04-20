// Domain — чистый Kotlin модуль, БЕЗ Android зависимостей
plugins {
    id("java-library")
    id("org.jetbrains.kotlin.jvm")
}

// Фикс 1: jvmToolchain вместо java { sourceCompatibility } + kotlinOptions
// Это единственный способ согласовать compileJava и compileKotlin в java-library плагине
kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(libs.kotlinx.coroutines.android)
}
