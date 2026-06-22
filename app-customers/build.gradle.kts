plugins {
    id("java")
    id("org.springframework.boot") version "4.0.6"
    id("io.spring.dependency-management") version "1.1.7"
    id("io.freefair.lombok") version "9.2.0"
}

group = "uce.edu.ec"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

extra["springCloudVersion"] = "2025.1.0"

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    // esta linea de descomenta si se usa consu
   // implementation("org.springframework.cloud:spring-cloud-starter-consul-discovery")
    implementation("org.postgresql:postgresql")
    implementation("org.modelmapper:modelmapper:3.2.6")
// Para exponer los endpoints de monitoreo (incluye Micrometer)
    implementation("org.springframework.boot:spring-boot-starter-actuator")

// Para que las métricas se puedan exponer en el formato de Prometheus
    implementation("io.micrometer:micrometer-registry-prometheus")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.cloud:spring-cloud-dependencies:${property("springCloudVersion")}")
    }
}
