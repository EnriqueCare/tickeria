## 🛠️ Prerequisites

Before getting started, make sure you have the following tools installed on your system:

* [Git](https://git-scm.com/)
* [Docker Desktop](https://www.docker.com/products/docker-desktop/) (must be open and running)

> **Note:** It is not necessary to have Java, Node.js, Maven, or MySQL installed natively. The entire environment runs isolated inside Docker containers.

---

## 🚀 Installation and Setup Instructions

Follow these simple steps to spin up the entire application on your local machine:

### 1. Clone the repository
Open your terminal and clone the project from GitHub:

```
git clone [https://github.com/EnriqueCare/tickeria.git](https://github.com/EnriqueCare/tickeria.git)
cd tickeria
```
2. Run the project with Docker
Run the following command in the root folder of the project to build the images and start all services (Database, Backend, and Frontend):
```
docker compose up --build
```
🌐 Application Access Points
Once the console logs show that all services are up and running, you can access the following modules from your browser or database client:

Frontend (Web Application): http://localhost:5173

Backend (REST API): http://localhost:8080/api/tickets

Database (MySQL): Available at localhost:3307 (for tools like Navicat or DBeaver)

🛑 Stop the Application
To shut down and remove the running containers, open a terminal in the project folder and run:
```
docker compose down
```

## 🛠️ Requisitos Previos

Antes de comenzar, asegúrate de tener instaladas las siguientes herramientas en tu sistema:

* [Git](https://git-scm.com/)
* [Docker Desktop](https://www.docker.com/products/docker-desktop/) (debe estar abierto y en ejecución)

> **Nota:** No es necesario tener instalado Java, Node.js, Maven ni MySQL de forma nativa. Todo el entorno corre de manera aislada dentro de contenedores de Docker.

---
ESPAÑOL
## 🚀 Instrucciones de Instalación y Ejecución

Sigue estos sencillos pasos para levantar la aplicación completa en tu máquina local:

### 1. Clonar el repositorio
Abre tu terminal y clona el proyecto desde GitHub:

```
git clone [https://github.com/EnriqueCare/tickeria.git](https://github.com/EnriqueCare/tickeria.git)
cd tickeria


```

2. Levantar el proyecto con Docker
Ejecuta el siguiente comando en la raíz del proyecto para construir las imágenes e iniciar todos los servicios (Base de Datos, Backend y Frontend):
```

docker compose up --build

```
🌐 Accesos a la Aplicación
Una vez que la consola muestre que los servicios están corriendo correctamente, puedes acceder a los siguientes módulos desde tu navegador:

Frontend (Aplicación Web): http://localhost:5173 (o http://localhost:80, según tu puerto configurado)

Backend (API REST): http://localhost:8080/api/tickets

Base de Datos (MySQL): Disponible en localhost:3306

🛑 Detener la Aplicación
Para apagar y remover los contenedores en ejecución, abre una terminal en la carpeta del proyecto y ejecuta: 
```
docker compose down
