FROM maven
COPY src src
COPY pom.xml .
ARG JAVAFX_PLATFORM=linux
RUN mvn clean package -Djavafx.platform=${JAVAFX_PLATFORM}
EXPOSE 8080
CMD ["java", "-jar", "target/codex-naturalis.jar", "--server"]