
FROM tomcat:9.0-jdk21-temurin

# Disable Tomcat shutdown port
RUN sed -i 's/port="8005"/port="-1"/' /usr/local/tomcat/conf/server.xml

# Remove default applications
RUN rm -rf /usr/local/tomcat/webapps/*

# Deploy frontend
COPY Frontend/ /usr/local/tomcat/webapps/ROOT/

# Deploy backend
COPY FindBack.war /usr/local/tomcat/webapps/FindBack.war

EXPOSE 8080

CMD ["catalina.sh", "run"]
