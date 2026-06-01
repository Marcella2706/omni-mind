# --- STAGE 1: The Builder ---
# We start with a heavy image that contains Maven and Java 17 to compile the code.
FROM maven:3.9-amazoncorretto-17 AS build
WORKDIR /app

# Copy only the pom.xml first to download dependencies.
# (This caches the downloads so future builds are much faster!)
COPY pom.xml .
RUN mvn dependency:go-offline

# Now copy the actual source code and compile the fat JAR
COPY src ./src
RUN mvn clean package

# --- STAGE 2: The Runner ---
# We throw away the heavy Maven image and start fresh with ONLY the Java 17 runtime.
# This makes your final container incredibly small and secure.
FROM amazoncorretto:17-alpine
WORKDIR /app

# Copy the compiled JAR from Stage 1 into this clean runtime environment
COPY --from=build /app/target/analytics-core-1.0-SNAPSHOT.jar app.jar

# Copy the configuration file we need to start the server
COPY config.yml .

# Open port 8080 so Kubernetes can route traffic here
EXPOSE 8080

# The exact terminal command to start the application
CMD ["java", "-jar", "app.jar", "server", "config.yml"]