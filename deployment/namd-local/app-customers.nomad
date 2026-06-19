job "book-store" {
  datacenters = ["dc1"]

  group "servers" {
    # Cambié el conteo a 2 como lo pusiste en tu último mensaje
    count = 2

    network {
      port "http" {}
    }

    task "app-customers" {
      driver = "raw_exec"

      artifact {
        source      = "https://github.com/JordyChamba/Distribuida/releases/download/VERSION_1.0.1/app-customers-0.0.1-SNAPSHOT.zip"
        destination = "local/"
        mode        = "any"
      }

      config {
        command = "/opt/java/jdk-25.0.3+9-jre/bin/java"
        args = [
          "-Xmx1024m",
          "-Xms128m",

          # Conexión certificada a la Base de Datos (.30)
          "-Dspring.datasource.url=jdbc:postgresql://192.168.43.30:5432/books20262026",
          "-Dspring.datasource.username=postgres",
          "-Dspring.datasource.password=postgres",

          # TRUCO ACTUALIZADO: Forzamos el dialecto y apagamos el acceso a metadatos nativos
          "-Dspring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect",
          "-Dspring.jpa.properties.hibernate.boot.allow_jdbc_metadata_access=false",

          # HABILITAMOS CONSUL DESDE JAVA (Spring se encarga de registrarse en la IP .20)
          "-Dspring.cloud.consul.enabled=true",
          "-Dspring.cloud.consul.discovery.enabled=true",
          "-Dspring.cloud.consul.host=192.168.43.20",
          "-Dspring.cloud.consul.port=8500",

          # LE DECIMOS A SPRING CLOUD CONSUL EXACTAMENTE QUÉ PUERTO USAR
          "-Dspring.cloud.consul.discovery.port=${NOMAD_PORT_http}",
          "-Dspring.cloud.consul.discovery.hostname=${NOMAD_IP_http}",

          "-jar",
          "local/app-customers-0.0.1-SNAPSHOT.jar"
        ]
      }

      env {
        SERVER_PORT = "${NOMAD_PORT_http}"
        SERVER_HOST = "${NOMAD_IP_http}"
        //SERVER_HOST = "192.168.73.10"
      }

      # CAMBIO CLAVE: Usamos el proveedor nativo de Nomad para que no pida Consul local.
      # ¡No te preocupes! Spring Boot se seguirá registrando en Consul internamente gracias a los args de arriba.
      service {
        provider = "nomad"
        name     = "app-customers"
        port     = "http"
      }
    }
  }
}