# Build stage: Compile the application
FROM eclipse-temurin:17-jdk-slim AS builder
WORKDIR /app
COPY . .
RUN apt-get update && apt-get install -y maven && rm -rf /var/lib/apt/lists/*
RUN mvn clean package -DskipTests

# Runtime stage: Create the final image with only JRE
FROM eclipse-temurin:17-jre-slim
WORKDIR /app
COPY --from=builder /app/target/savings-backend-0.0.1-SNAPSHOT.jar .
EXPOSE 5477
ENTRYPOINT ["java", "-jar", "savings-backend-0.0.1-SNAPSHOT.jar"]
