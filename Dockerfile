FROM openjdk:27-ea-jdk-oracle
ADD target/StudentManagementApp-0.0.1-SNAPSHOT.jar student-app.jar
ENTRYPOINT "java" "-jar" "/student-app.jar"
