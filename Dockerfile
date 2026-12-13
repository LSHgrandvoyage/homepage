FROM eclipse-temurin:25-jre
LABEL maintainer="apdrnlsdl2@gmail.com"
LABEL version="0.0.1"
LABEL description="My homepage dockerfile"

WORKDIR /app
COPY build/libs/homepage-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]