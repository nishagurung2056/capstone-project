FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml /app/pom.xml
COPY auth-service/pom.xml /app/auth-service/pom.xml
COPY transaction-service/pom.xml /app/transaction-service/pom.xml
COPY creditcard-service/pom.xml /app/creditcard-service/pom.xml
COPY giftcard-service/pom.xml /app/giftcard-service/pom.xml
COPY loan-service/pom.xml /app/loan-service/pom.xml
COPY locker-service/pom.xml /app/locker-service/pom.xml
RUN --mount=type=cache,target=/root/.m2 mvn -q -f /app/pom.xml -pl auth-service -am dependency:go-offline
COPY . /app
RUN --mount=type=cache,target=/root/.m2 mvn -q -f /app/pom.xml -pl auth-service -am package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/auth-service/target/auth-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar"]


