# FitTrack-AI: AI-Powered Fitness & Workout Management  

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Microservices-green?logo=springboot)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-Eureka%20%7C%20Config-blue)
![React](https://img.shields.io/badge/React-Frontend-61DAFB?logo=react)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-336791?logo=postgresql)
![MongoDB](https://img.shields.io/badge/MongoDB-NoSQL-4DB33D?logo=mongodb)
![Kafka](https://img.shields.io/badge/Apache%20Kafka-Event%20Streaming-000000?logo=apachekafka)
![Keycloak](https://img.shields.io/badge/Keycloak-Security-FF4F00?logo=keycloak)
![Docker](https://img.shields.io/badge/Docker-Containerized%20Deployment-2496ED?logo=docker)
![Gemini API](https://img.shields.io/badge/Gemini%20API-AI%20Integration-purple)

---

## Project Overview  

**FitTrack-AI** is a **microservices-based full-stack fitness application** that provides **AI-powered personalized workout recommendations**, **activity tracking**, and **progress monitoring** using modern technologies like **Spring Boot**, **React**, **Gemini API**, and **Keycloak** for secure authentication.

Traditional fitness apps are often **monolithic** and lack scalability or personalization.  
FitTrack-AI leverages **microservices architecture**, **AI integration**, and **hybrid databases** for a truly modern fitness experience.

---

## Key Features  

✅ AI-Powered Recommendations using Gemini API  
✅ Microservices Architecture (Spring Boot + Spring Cloud)  
✅ React Frontend for smooth and responsive UI  
✅ Keycloak + PKCE Authentication (OAuth2 Secure Flow)  
✅ PostgreSQL + MongoDB Hybrid Data Management  
✅ Kafka Integration for Real-Time Event Streaming  
✅ Config Server & Eureka Server for Config + Discovery  
✅ Docker for Containerized Deployment  

---

## System Architecture  

The system consists of the following components:  

- **React Frontend**  
- **Keycloak** (OAuth2 + PKCE Authentication)  
- **Spring Boot Microservices:**
  - User Service  
  - Activity Service  
  - AI Recommendation Service  
  - Progress Service  
- **Eureka Server** (Service Registry)  
- **Config Server** (Centralized Configuration)  
- **Kafka** (Event Communication)  
- **PostgreSQL** (Relational Database)  
- **MongoDB** (AI / NoSQL Data)  
- **Gemini API** (AI Workout Generation)  

## Tech Stack  

| Layer | Technologies |
|-------|---------------|
| **Frontend** | React, JavaScript, Axios, Tailwind CSS |
| **Backend** | Spring Boot (Microservices), Spring Cloud, Spring Security |
| **Authentication** | Keycloak (OAuth2 + PKCE) |
| **Databases** | PostgreSQL, MongoDB |
| **Event Streaming** | Apache Kafka |
| **AI Integration** | Gemini API |
| **Configuration & Discovery** | Spring Cloud Config Server, Eureka Server |
| **Containerization** | Docker |
| **Testing** | JUnit, Postman, React Testing Library |

---

## Microservices Overview  

| Service | Functionality |
|----------|----------------|
| **User Service** | Manages user registration, login, and profiles |
| **Activity Service** | Handles activity tracking and workout logs |
| **AI Recommendation Service** | Generates personalized workouts via Gemini API |
| **Gateway Service Acts** |  as a single entry point for routing requests to various microservices |
| **Config Server** | Centralized configuration for all services |
| **Eureka Server** | Service registration and discovery |

---

## Installation & Setup  

### 1. Prerequisites  
- Java 17+  
- Node.js & npm  
- PostgreSQL & MongoDB  
- Keycloak server setup  
- Internet access for Gemini API  
- Docker (optional)

---

### 2. Backend Setup  

```bash
# Clone the repository
git clone https://github.com/Uzmaalia/FitTrack-AI.git
cd FitTrack-AI

# Navigate into each microservice
cd user-service

# Build and run
mvn clean install
mvn spring-boot:run
