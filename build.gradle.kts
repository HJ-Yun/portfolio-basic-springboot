plugins {
    java
    id("org.springframework.boot") version "3.5.14"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.myfirstjob"
version = "0.0.1-SNAPSHOT"
description = "portfolio-basic-springboot"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    //Spring Web
    //1. RESTful API
    //  -> REST has Resources(URI), Verb(GET, POST, PUT/PATCH, DELETE), Representation(JSON)
    //2. MVC Pattern
    //3. Included Tomcat
    implementation("org.springframework.boot:spring-boot-starter-web")

    //Lombok
    //1. Reduce Java code
    //  -> Getter, Setter, NoArgsConstructor, AllArgsConstructor, Builder etc.
    implementation("org.projectlombok:lombok")

    //Spring Security (Authentication & Authorization)
    //1. Filter Chain
    //  -> Before request to controller, Check authorization with multiple filter
    //2. SecurityConfig
    //  -> Customize the permission of each page.
    //3. OAuth 2.0 Client
    //  -> About Social Login
    implementation("org.springframework.boot:spring-boot-starter-security")
    testImplementation("org.springframework.security:spring-security-test")

    //Spring Data JPA
    //1. Connecting between Java and Database(Repository, Entity etc.)
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    //Thymeleaf
    //1. Make templates instead of JSP
    //2. Can check the UI without server (JSP need server)
    //3. Can deploy in JAR
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
    implementation("org.thymeleaf.extras:thymeleaf-extras-springsecurity6")

    //Spring Boot DevTools
    //1. Automatic restart (No need to restart the server when you fix the java code)
    //2. LiveReload (HTML, CSS, JS are automatically applied)
    //3. Use developmentOnly, cause this dependency is only used in development environment.
    "developmentOnly"("org.springframework.boot:spring-boot-devtools")

    //Validation
    //1. Validate the input
    implementation("org.springframework.boot:spring-boot-starter-validation")

    //Querydsl
    //1. Dynamic Query Support
    //  -> Handles complex search conditions easily. (filter by tag + date + author etc.)
    //2. Compile-time Check
    //  -> Detects errors in queries at compile
    //3. High Productivity
    //  -> Provides code auto-completion within the IDE for writing queries.
    val querydslVersion = dependencyManagement.importedProperties["querydsl.version"]
    implementation("com.querydsl:querydsl-jpa:5.0.0:jakarta")
    annotationProcessor("com.querydsl:querydsl-apt:$querydslVersion:jakarta")
    annotationProcessor("jakarta.annotation:jakarta.annotation-api")
    annotationProcessor("jakarta.persistence:jakarta.persistence-api")

    //mySQL
    runtimeOnly("com.mysql:mysql-connector-j")

}

//Querydsl - Direction of QClass
val querydslDir = "src/main/generated"

//Querydsl - Recognize to IDE about java source in "generated" folder.
sourceSets {
    getByName("main") {
        java.srcDirs(querydslDir)
    }
}

//Querydsl - Order to generate java source into "generated" folder.
tasks.withType<JavaCompile> {
    options.generatedSourceOutputDirectory.set(file(querydslDir))
}

//Querydsl - Delete the generated QClass when build is cleaned.
tasks.named("clean") {
    doLast {
        file(querydslDir).deleteRecursively()
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
