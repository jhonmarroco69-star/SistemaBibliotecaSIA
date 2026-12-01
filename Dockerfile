
# Etapa 1: Compilar la aplicación con Tomcat y Ant
FROM tomcat:10.1-jdk21-temurin AS builder

RUN apt-get update && apt-get install -y ant \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY . .

# Configurar la ruta de Tomcat para NetBeans y Ant
RUN ant \
    -Dlibs.CopyLibs.classpath=/app/herramientas/org-netbeans-modules-java-j2seproject-copylibstask.jar \
    -Dj2ee.server.home=/usr/local/tomcat \
    clean dist

# Etapa 2: Ejecutar la aplicación
FROM tomcat:10.1-jdk21-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

COPY --from=builder /app/dist/SistemaBibliotecaSIA.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080

CMD ["catalina.sh", "run"]
