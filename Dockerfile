FROM eclipse-temurin:25-jdk AS first
WORKDIR /app

COPY gradlew gradlew
COPY gradle/ gradle/
COPY settings.gradle settings.gradle
COPY build.gradle build.gradle
COPY src/ src/

RUN ["./gradlew", "bootJar"]

FROM eclipse-temurin:25-jre AS second
LABEL maintainer="apdrnlsdl2@gmail.com"
LABEL version="0.0.1"
LABEL description="My homepage dockerfile"

WORKDIR /app
COPY --from=first /app/build/libs/* app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]