# Etapa de build
FROM openjdk:17-slim AS builder

WORKDIR /app

RUN apt-get update && apt-get install -y curl

COPY . .

# Baixar dependências
RUN curl -L -o jakarta.servlet-api.jar https://repo1.maven.org/maven2/jakarta/servlet/jakarta.servlet-api/6.0.0/jakarta.servlet-api-6.0.0.jar && \
    curl -L -o mysql-connector-j.jar https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/9.4.0/mysql-connector-j-9.4.0.jar

# Copiar os .jar para dentro da pasta lib (visível pelo Tomcat)
RUN mkdir -p webapp/WEB-INF/lib && \
    cp jakarta.servlet-api.jar webapp/WEB-INF/lib/ && \
    cp mysql-connector-j.jar webapp/WEB-INF/lib/

# Compilar os arquivos .java
RUN mkdir -p webapp/WEB-INF/classes && \
    find webapp/WEB-INF/classes -name "*.java" > sources.txt && \
    javac -cp "webapp/WEB-INF/lib/*" -d webapp/WEB-INF/classes @sources.txt

# Gerar o WAR
RUN cd webapp && jar -cvf ROOT.war *

# Etapa final: imagem do Tomcat
FROM tomcat:10.1-jdk17

RUN rm -rf /usr/local/tomcat/webapps/ROOT*

COPY --from=builder /app/webapp/ROOT.war /usr/local/tomcat/webapps/ROOT.war
