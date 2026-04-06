plugins {
    `kotlin-dsl`
    id("java-gradle-plugin")
}

group = "ru.bershed332.android.kursach.plugins"

gradlePlugin {
    plugins {
        create("developPropertiesPlugin") {
            id = "ru.bershed332.android.kursach.plugins.developproperties"
            implementationClass = "ru.bershed332.android.kursach.plugins.developproperties.DevelopPropertiesPlugin"
        }
    }
}
