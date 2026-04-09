# Dockerized Web Application Deployment

This project demonstrates how a Java web application can be containerized using Docker for consistent deployment across different environments.

## Project Overview

The application is built with Java and Spring Boot, includes a simple HTML/CSS frontend, and is prepared for Docker-based deployment.

## Tech Stack

- Docker
- Linux
- Java 17
- HTML
- CSS
- Git
- Spring Boot

## Features

- Java web application with Spring Boot
- Simple responsive landing page
- Docker container support
- Container-ready deployment workflow

## Run Locally

### Build the application

```bash
mvn clean package
```

### Run the JAR

```bash
java -jar target/dockerized-web-app-0.0.1-SNAPSHOT.jar
```

### Open in browser

```text
http://localhost:8080
```

## Docker Commands

### Build image

```bash
docker build -t dockerized-web-app .
```

### Run container

```bash
docker run -d -p 8080:8080 --name dockerized-web-app dockerized-web-app
```

## Why This Project Matters

This project demonstrates:

- image creation using Docker
- consistent deployment across environments
- container-based execution of a Java web app
- practical deployment structure suitable for Linux servers
