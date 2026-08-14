# Kong HTTP Log Receiver API

API REST construida con **Java 17**, **Spring Boot 3.2.2** y **Maven** para recibir logs enviados por el plugin `http-log` de [Konghq](https://konghq.com/).

La API almacena la información de los registros recibidos en un archivo de log local (`application.log`), formateando cada entrada en una sola línea y respondiendo con un estado JSON confirmando la recepción.

---

## 🚀 Requisitos Previos

- **Java 17** o superior.
- **Apache Maven 3.8+**.

---

## 🛠️ Tecnologías

- Java 17
- Spring Boot 3.2.2 (Web Starter)
- SLF4J / Logback (Logging)
- Maven

---

## 📌 Endpoint HTTP

### **`POST /logging/logs`**

Recibe el contenido enviado por el plugin de Kong en el body de la petición HTTP.

#### Ejemplo de Petición (cURL):
```bash
curl -X POST http://localhost:8080/logging/logs \
  -H "Content-Type: application/json" \
  -d '{"latencies":{"proxy":12,"kong":3},"service":{"name":"usuarios-service"},"request":{"method":"GET","uri":"/api/v1/usuarios"}}'
```

#### Respuesta Exitosas (HTTP 200 OK):
```json
{
  "status": true
}
```

#### Respuesta de Error (HTTP 500 Internal Server Error):
```json
{
  "status": false
}
```

---

## 📂 Formato de Almacenamiento de Logs

Los registros se guardan en el archivo local **`application.log`** ubicado en la raíz del proyecto. Cada registro recibido se limpia para eliminar saltos de línea y formatearse en una **única línea**.

Ejemplo de línea generada en `application.log`:
```text
2026-08-11 02:14:40.123 [http-nio-8080-exec-1] INFO  com.example.loggingapi.controller.LoggingController - KONG_LOG: {"latencies":{"proxy":12,"kong":3},"service":{"name":"usuarios-service"},"request":{"method":"GET","uri":"/api/v1/usuarios"}}
```

---

## ⚙️ Configuración en Kong (`http-log` plugin)

Al configurar el plugin en tu servicio o ruta de Kong:

* **Endpoint URL (`config.http_endpoint`)**: `http://<HOST_API>:8080/logging/logs`
* **Método (`config.method`)**: `POST`
* **Content-Type (`config.content_type`)**: `application/json`

---

## 💻 Ejecución Local

Para levantar el proyecto en tu entorno local:

```bash
mvn spring-boot:run
or

& "C:\Program Files (x86)\apache-maven-3.9.12\bin\mvn.cmd" spring-boot:run


```

La aplicación se iniciará en el puerto por defecto `8080`.
