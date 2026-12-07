FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY backend/ ./backend/
COPY frontend/ ./frontend/

RUN javac backend/*.java

EXPOSE 8080

CMD ["java", "-cp", "backend", "Main"]