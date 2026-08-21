# 🎫 Tickeria - Ticket Management System

Tickeria is a Full Stack application designed to manage workflows using a dynamic Kanban board. It allows the creation of tickets categorized by priority and client, as well as their interactive movement across different physical states of progress.

## 🛠️ Architecture and Tech Stack

The project is divided into a three-tier ecosystem:

1. **Database (Storage)**: MySQL 8.0 running inside an isolated **Docker** container.
2. **Backend (Core)**: **Java 21** with **Spring Boot 4.x** and Hibernate/Spring Data JPA for secure persistence.
3. **Frontend (Interface)**: **Vue 3** (Composition API) managed with **Vite**, styled with **Tailwind CSS**, and connected via **Axios**.

---

## 🚀 Quick Start Guide

To spin up the entire ecosystem locally, run the following commands in order:

### 1. Database (Docker)
Go to the root directory of the project and start the container in background mode:
```bash
docker compose up -d

```
2. Backend (Java Spring Boot)
Open the project in your IDE (VS Code), navigate to TickeriaBackendApplication.java, and run it in Run or Debug mode.
The REST API will be safely listening on http://localhost:8080.

3. Frontend (Vue.js)
Open a new terminal, navigate to the frontend folder, and start the Vite development server:

cd tickeria-frontend
npm run dev



Español
# # 🎫 Tickeria - Sistema de Gestión de Tickets 

Tickeria es una aplicación Full Stack diseñada para gestionar flujos de trabajo mediante un tablero Kanban dinámico. Permite la creación de tickets clasificados por prioridad y cliente, así como su movimiento interactivo entre diferentes estados físicos de progreso.

## 🛠️ Arquitectura y Tecnologías

El proyecto está dividido en un ecosistema de tres capas:

1. **Base de Datos (Almacenamiento)**: MySQL 8.0 corriendo en un contenedor aislado de **Docker**.
2. **Backend (Cerebro)**: **Java 21** con **Spring Boot 4.x** e Hibernate/Spring Data JPA para la persistencia segura.
3. **Frontend (Interfaz)**: **Vue 3** (Composition API) administrado con **Vite**, estilizado con **Tailwind CSS** y conectado mediante **Axios**.

---

## 🚀 Guía de Encendido Rápido

Para levantar todo el ecosistema localmente, ejecuta los siguientes comandos en orden:

### 1. Base de Datos (Docker)
Entra a la raíz del proyecto y arranca el contenedor en segundo plano:
```bash
docker compose up -d

2. Backend (Java Spring Boot)
Abre el proyecto en tu IDE (VS Code), navega hasta TickeriaBackendApplication.java y ejecuta el modo Run o Debug.
La API REST estará escuchando de forma segura en http://localhost:8080.

3. Frontend (Vue.js)
Abre una terminal nueva, muévete a la carpeta de la interfaz e inicia el servidor de desarrollo de Vite:
cd tickeria-frontend
npm run dev
