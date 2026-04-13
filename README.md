# Risk Evaluation API

Aplicación backend desarrollada en Java con Spring Boot
que permite evaluar el nivel de riesgo de un usuario 
en función de sus datos financieros.

---

## 🚀 Tecnologías utilizadas

- Java
- Spring Boot
- Maven
- JUnit 5
- Swagger
- Docker (preparado)

---

## 📌 Descripción

La aplicación evalúa el riesgo de un usuario considerando:

- Ingresos
- Deuda
- Edad
- Historial crediticio

El sistema retorna un nivel de riesgo:

- BAJO
- MEDIO
- ALTO

---

## 🧠 Arquitectura

Se utilizó una arquitectura en capas:

- **domain**: lógica de negocio (reglas)
- **application**: motor de evaluación (`RiskEngine`)
- **infrastructure**: controlador REST

Se aplicó el patrón Strategy para las reglas de evaluación.

---

## 🔍 Endpoint

### POST `/risk/evaluate`

### Request:
```json
{
  "ingresos": 2000,
  "deuda": 5000,
  "edad": 30,
  "historialBueno": true
}