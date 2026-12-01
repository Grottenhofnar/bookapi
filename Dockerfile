FROM eclipse-temurin:25-jre-noble

WORKDIR /app
COPY --chown=10001:10001 target/app.jar /app/app.jar

ENV DEPLOYED=true
USER 10001:10001
EXPOSE 7070
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
