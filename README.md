# DevOps Web Application – Cloud CI/CD Lab

This Maven WAR project follows the teaching examples in the supplied lab manual:
- `Calculator` and `StringUtils` Java classes (Lab 8/9 examples)
- JUnit 4 unit tests (Lab 9)
- JaCoCo line coverage report and 70% Maven coverage check (Lab 10)
- SonarQube Maven analysis (Labs 12–13)
- WAR packaging for Tomcat deployment (Lab 11)
- Jenkins pipeline example (Labs 16, 19–21, 25)

## Runtime compatibility
The project targets Java 21 and Tomcat 10.1. The web layer uses Jakarta Servlet 6.0.
Do not configure a Tomcat 9 adapter for this Tomcat 10.1 server. The sample Jenkinsfile deploys through Tomcat Manager's text API using curl.

## Local/EC2 build commands
```bash
mvn clean test
mvn clean verify
mvn clean package
```
JaCoCo HTML report: `target/site/jacoco/index.html`
JaCoCo XML report: `target/site/jacoco/jacoco.xml`
JUnit XML reports: `target/surefire-reports/`
WAR: `target/devops-webapp.war`

## SonarQube analysis
Provide the server URL and token securely (do not commit tokens):
```bash
mvn clean verify sonar:sonar \
  -Dsonar.host.url=http://SONAR_PRIVATE_IP:9000 \
  -Dsonar.token=YOUR_TOKEN
```
The project imports JaCoCo XML from `target/site/jacoco/jacoco.xml`.

## Tomcat deployment
The pipeline uses:
`http://TOMCAT_PRIVATE_IP:8080/manager/text/deploy?path=/devops-webapp&update=true`
with a Jenkins username/password credential that has the Tomcat `manager-script` role.

## GitHub
Do not commit passwords, SonarQube tokens, private keys, or AWS credentials.
