plugins {
    id("java-platform")
}

javaPlatform {
    allowDependencies()
}

// https://docs.gradle.org/current/userguide/platforms.html
dependencies {
    api(platform("org.springframework.boot:spring-boot-dependencies:" + property("version_springBoot")))

    constraints {
        api("com.formdev:flatlaf:" + property("version_flatLaf"))
        api("com.formdev:flatlaf-intellij-themes:" + property("version_flatLaf"))
    }
}
