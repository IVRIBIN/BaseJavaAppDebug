FROM openjdk:21-jdk-slim
WORKDIR /app
COPY javaAppDb.jar javaAppDb.jar
# Открываем порт, который использует приложение
#EXPOSE 8080
ENTRYPOINT ["java", "-jar", "javaAppDb.jar"]