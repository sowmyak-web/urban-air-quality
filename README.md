# 🌍 Urban Air Quality Monitoring System
## 📌 Project Overview
The Urban Air Quality Monitoring System is a web-based application designed to collect, store, and manage air quality data from users. It allows users to input pollutant levels for different locations, which are then stored in a database for analysis and tracking.
This system demonstrates the use of Java Servlets for backend processing, database connectivity using Oracle, and deployment on a local server using Apache Tomcat.
## 🎯 Objectives
- To monitor air quality data in urban areas
- To store pollutant information efficiently in a database
- To demonstrate web application development using Java technologies
- To provide a simple interface for user input and data handling
## 🛠 Technologies Used
- **Java (Servlets)** – Backend logic and request handling  
- **Apache Tomcat** – Web server for deployment  
- **Oracle Database** – Data storage  
- **HTML** – Frontend interface  
## 🧩 System Architecture
1. User enters air quality data through a web form  
2. Data is sent to Java Servlets  
3. Servlets process and validate input  
4. Data is stored in Oracle Database  
5. Response is sent back to the user  
## ⚙️ Features
- Input form for air quality data  
- Storage of pollutant data (e.g., AQI, location, pollutants)  
- Backend processing using Servlets  
- Database connectivity using JDBC  
- Simple and user-friendly interface  
## 📂 Project Structure
AirQuality/
│── index.html
│── WEB-INF/
│ ├── web.xml
│ ├── classes/
│ │ ├── AQIServlet.java
│ │ ├── LocationServlet.java
│ │ └── PollutantServlet.java
│ └── lib/
│ ├── servlet-api.jar
│ └── database driver jar
## 📚 Learning Outcome
This project helped in understanding:
- Java Servlets and web development  
- Database connectivity using JDBC  
- Deployment using Apache Tomcat  
- Handling client-server architecture  
