# Base image selection criteria:
# Using a slim version of the official openjdk image to reduce the image size.
# Using Debian Bullseye as it is a stable and widely used distribution.
FROM openjdk:17-jdk-slim as builder
WORKDIR /app
COPY . .
RUN apt-get update && apt-get install -y maven
RUN mvn clean package

# Create the final image
FROM openjdk:17-jre-slim
WORKDIR /app
COPY --from=builder /app/target/savings-backend-0.0.1-SNAPSHOT.jar .
EXPOSE 5477
ENTRYPOINT ["java", "-jar", "savings-backend-0.0.1-SNAPSHOT.jar"]
