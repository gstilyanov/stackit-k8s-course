FROM gradle:8.7-jdk17 AS build

WORKDIR /code

COPY build.gradle settings.gradle ./
RUN gradle build --no-daemon > /dev/null 2>&1 || true

COPY src ./src
RUN gradle build --no-daemon

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /code/build/libs/item-app-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]