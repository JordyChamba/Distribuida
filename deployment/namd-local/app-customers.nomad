job "book-store" {
  datacenters = ["dc1"]

  group "servers" {

    count=1

    network {
      port "http" {}
    }

    task "app-customers" {
      driver = "java"

      artifact {
        source      = "https://github.com/JordyChamba/Distribuida/releases/tag/VERSION_1.0.0"
        destination = "local/app-customers-0.0.1-SNAPSHOT.jar"
        mode        = "any"
      }

     config {
       #jar_path    = "C:/Users/fing.labcom/Music/Distribuida/app-customers/app-customers-0.0.1-SNAPSHOT.jar"
       jar_path    = "local/app-customers-0.0.1-SNAPSHOT.jar"
       jvm_options = ["-Xmx1024m", "-Xms128m"]
      }

      env {
        SERVER_PORT = "${NOMAD_PORT_http}"
        SERVER_HOST = "192.168.73.10"
      }
      service {
        provider = "nomad"
        name = "app-customers"
        port = "http"
      }

    }
  }
}