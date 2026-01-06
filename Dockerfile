# Build Stage
FROM eclipse-temurin:21-jdk-jammy as build

WORKDIR /workspace/app

COPY common-build/ .
COPY . ./services/item

RUN chmod +x ./gradlew
RUN ./gradlew :services:item:build -x test

RUN mv /workspace/app/services/item/build/libs/item.jar /workspace/app/services/item/build/libs/app.jar

# Package Stage
FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
COPY --from=build /workspace/app/services/item/build/libs/app.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
