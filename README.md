# Tienda de Música Online (Servlets & JSP) 🎵

Aplicación web desarrollada con **Java Servlets**, **JSP** y **PostgreSQL** que implementa una tienda online de CDs de música siguiendo el patrón **MVC (Modelo-Vista-Controlador)** y **DAO (Data Access Object)**.

Permite a los usuarios explorar el catálogo, gestionar un carrito de compra, registrarse, iniciar sesión y confirmar pedidos.

## Características Principales

* **Catálogo y Carrito de Compra:** Visualización de productos (`CD`), adición al carrito (`Carrito`) y cálculo del importe total.
* **Gestión de Usuarios:** Registro (`VistaRegistro.jsp`) e inicio de sesión (`VistaLogin.jsp`) de clientes (`Usuario`).
* **Gestión de Pedidos:** Confirmación y finalización de compra (`Pedido`, `VistaConfirmacion.jsp`, `VistaFinal.jsp`).
* **Persistencia en Base de Datos:** Acceso a datos centralizado mediante `TiendaDAO.java` conectado a **PostgreSQL**.
* **Arquitectura MVC:** Separación clara entre la lógica de control (`tienda.java`), el modelo de datos, el acceso a BD y las vistas en JSP con JSTL.

## Estructura del Proyecto

```text
servlet-main/
├── index.html                        # Página de inicio de la tienda
├── estilo.css                        # Hoja de estilos global
├── imagenes/                         # Recursos gráficos de la interfaz
│   ├── cajera.avif
│   ├── carrito.avif
│   ├── dinero.avif
│   ├── partitura.avif
│   └── tienda.avif
├── jsp/                              # Vistas dinámicas (JSP)
│   ├── VistaCarrito.jsp
│   ├── VistaConfirmacion.jsp
│   ├── VistaFinal.jsp
│   ├── VistaLogin.jsp
│   └── VistaRegistro.jsp
└── WEB-INF/
    ├── web.xml                       # Descriptor de despliegue (configuración de Servlets)
    ├── lib/                          # Librerías externas (JARs)
    │   ├── jakarta.servlet.jsp.jstl-2.0.0.jar
    │   ├── jakarta.servlet.jsp.jstl-api-2.0.0.jar
    │   ├── postgresql-42.7.10.jar
    │   └── servlet-api.jar
    └── classes/                      # Código fuente Java (Servlets, Modelo y DAO)
        ├── CD.java                   # Modelo de producto
        ├── Carrito.java              # Lógica del carrito de la compra
        ├── Pedido.java               # Modelo de pedido
        ├── TiendaDAO.java            # Acceso a la base de datos PostgreSQL
        ├── Usuario.java              # Modelo de usuario
        └── tienda.java               # Servlet controlador principal
```

## Requisitos y Despliegue

### Requisitos previos
* **Java Development Kit (JDK)** 11 o superior.
* **Apache Tomcat 10+** (compatible con `jakarta.servlet`).
* **PostgreSQL** instalado y en ejecución.

### 1. Configurar la Base de Datos
1. Asegúrate de tener el servicio de PostgreSQL activo.
2. Crea la base de datos y las tablas correspondientes según las consultas definidas en `WEB-INF/classes/TiendaDAO.java`.
3. Revisa la URL de conexión, usuario y contraseña en `TiendaDAO.java` y ajústalos a tu entorno local.

### 2. Compilar el código fuente
Sitúate en la carpeta `WEB-INF/classes/` y compila los archivos `.java` incluyendo las librerías de `WEB-INF/lib/`:

* **Linux / macOS:**
  ```bash
  javac -cp "../lib/*" *.java
  ```
* **Windows (CMD / PowerShell):**
  ```powershell
  javac -cp "..\lib\*" *.java
  ```

### 3. Desplegar en Apache Tomcat
1. Copia la carpeta del proyecto (por ejemplo, renombrada a `tienda/`) dentro del directorio `webapps/` de tu instalación de Apache Tomcat.
2. *Nota:* Si Tomcat lanza algún conflicto de librerías al arrancar, elimina `WEB-INF/lib/servlet-api.jar`, ya que Tomcat incluye su propia implementación de la API de Servlets.
3. Inicia Tomcat y accede desde el navegador a:
   ```text
   http://localhost:8080/tienda/
   ```