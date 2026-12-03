
FROM tomcat:9.0-jdk21-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

COPY Frontend/ /usr/local/tomcat/webapps/ROOT/

COPY FindBack.war /usr/local/tomcat/webapps/FindBack.war

EXPOSE 8080

CMD ["catalina.sh", "run"]
