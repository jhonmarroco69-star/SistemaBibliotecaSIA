
# Paso 1: Compilar la aplicación utilizando Apache Ant y JDK 17
FROM eclipse-temurin:17-jdk AS builder

# Instalar Apache Ant
RUN apt-get update && apt-get install -y ant \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

# Copiar el proyecto completo
COPY . .

# Compilar y generar el archivo WAR
RUN ant clean dist

# Paso 2: Servidor Apache Tomcat 10.1
FROM tomcat:10.1-jdk17-temurin

# Limpiar aplicaciones predeterminadas
RUN rm -rf /usr/local/tomcat/webapps/*

# Copiar el WAR generado por NetBeans/Ant
COPY --from=builder /app/dist/SistemaBibliotecaSIA.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080

CMD ["catalina.sh", "run"]
