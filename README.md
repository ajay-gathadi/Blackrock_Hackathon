# Savings Backend

This project is a Spring Boot application that provides APIs for a micro-investment system.

## Requirements

- Java 17
- Maven

## How to build and run

1.  **Build the project:**
    ```bash
    mvn clean install
    ```
2.  **Run the application:**
    ```bash
    java -jar target/savings-backend-0.0.1-SNAPSHOT.jar
    ```

## How to run with Docker

1.  **Build the Docker image:**
    ```bash
    docker build -t blk-hacking-ind-{name-lastname} .
    ```
2.  **Run the Docker container:**
    ```bash
    docker run -d -p 5477:5477 blk-hacking-ind-{name-lastname}
    ```

## How to run with Docker Compose

```bash
docker-compose up -d
```

## API Endpoints

### Transaction APIs

-   `POST /blackrock/challenge/v1/transactions:parse`
-   `POST /blackrock/challenge/v1/transactions:validator`
-   `POST /blackrock/challenge/v1/transactions:filter`

### Returns APIs

-   `POST /blackrock/challenge/v1/returns:nps`
-   `POST /blackrock/challenge/v1/returns:index`

### Performance API

-   `GET /blackrock/challenge/v1/performance`
