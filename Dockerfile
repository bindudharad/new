FROM eclipse-temurin:17
WORKDIR /app
COPY . .
RUN javac Login.java
CMD ["java", "Login"]
