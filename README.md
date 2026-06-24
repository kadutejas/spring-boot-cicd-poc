1. Project Overview - Jenkins CI/CD pipeline for a Spring Boot REST API
2. Architecture Diagram (ASCII) - showing GitHub → Jenkins → Docker Build → Docker Hub
3. Tech Stack - Jenkins LTS (Java 21), Spring Boot 4.1.0, Java 17, Maven 3.9, Docker
4. Pipeline Stages - Checkout, Build JAR, Test, Docker Build, Docker Push
5. Real Challenges Solved - include these four exactly:
   - Spring Boot 4.1.0 compiler defaulting to Java 25 inside Docker despite Java 17 base image — fixed by explicitly setting maven.compiler.release=17
   - eclipse-temurin:17-jre-alpine has no arm64 manifest on Apple Silicon — switched to standard Temurin image
   - Jenkins LTS now requires Java 21 minimum — upgraded base image from java17 to lts-jdk21
   - Docker socket permission denied inside Jenkins container — fixed with chmod 666 /var/run/docker.sock