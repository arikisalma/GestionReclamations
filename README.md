# 📝 Complaint Management System

<p align="center">   
<strong>A web application designed to simplify complaint management and tracking.
</strong>   
  <br>   Developed using Java EE, JSP, Servlets, Hibernate, and MySQL. </p>
<p align="center">   
  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk" alt="Java 17">   
  <img src="https://img.shields.io/badge/Jakarta%20EE-10-blue" alt="Jakarta EE">   
  <img src="https://img.shields.io/badge/Hibernate-ORM-59666C?logo=hibernate" alt="Hibernate">   
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql&logoColor=white" alt="MySQL">   
  <img src="https://img.shields.io/badge/Apache%20Tomcat-10-F8DC75?logo=apachetomcat&logoColor=black" alt="Tomcat">   
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven" alt="Maven"> </p>

## ✨ About
**Complaint Management System** is a web application that facilitates communication between users and administrators through a centralized complaint management platform.
Its main purpose is to allow users to submit complaints and track their progress, while providing administrators with the necessary tools to manage and process them.

## 🚀 Features

| 👤 User Space                  | 🛠️ Administrator Space               |
| :----------------------------- | :------------------------------------ |
| Account registration and login | Access to the administrator dashboard |
| Submit complaints              | View all complaints                   |
| View personal complaints       | Manage complaint statuses             |
| Track complaint progress       | Add comments and responses            |
| View complaint history         | View users and statistics             |

## 🔄 Complaint Lifecycle
A complaint can go through the following statuses:
<p align="center">   
  <img src="https://img.shields.io/badge/EN_ATTENTE-orange?style=for-the-badge" alt="En attente">   
  <img src="https://img.shields.io/badge/EN_COURS-blue?style=for-the-badge" alt="En cours">   
  <img src="https://img.shields.io/badge/RESOLUE-success?style=for-the-badge" alt="Résolue">   
  <img src="https://img.shields.io/badge/REJETEE-red?style=for-the-badge" alt="Rejetée"> </p>

## 🧰 Technologies

| Technology       | Purpose                 |
| ---------------- | ----------------------- |
| Java 17          | Programming language    |
| Jakarta EE       | Server-side development |
| JSP              | Dynamic web pages       |
| Servlets         | HTTP request handling   |
| Hibernate ORM    | Data persistence        |
| MySQL            | Database management     |
| HTML / CSS       | User interface          |
| Maven            | Dependency management   |
| Apache Tomcat 10 | Application server      |

## 🏗️ Architecture
The project follows the **MVC (Model – View – Controller)** design pattern to separate the application's responsibilities.
- **Model:** manages entities and application data.
- **View:** provides user interfaces developed with JSP.
- **Controller:** handles requests using Servlets.
- **DAO:** manages database access.
- **Service:** handles business logic.

## ⚙️ Installation
**1. Clone the repository**
```bash
git clone https://github.com/arikisalma/GestionReclamations.git
```

**2. Create the database**
```sql
CREATE DATABASE gestion_reclamations;
```
**3. Configure the MySQL connection**
Update the database connection settings in `hibernate.cfg.xml` using your own credentials.

**4. Open the project**
Import the project into IntelliJ IDEA as a Maven project and allow Maven to download the required dependencies.

**5. Run the application**
Configure Apache Tomcat 10, deploy the project, and start the server.
Then access the application at:
```text
http://localhost:8080/GestionReclamations/
```

## 👩‍💻 Developed by
<p align="center">
  <strong>ARIKI SALMA</strong> · <strong>BAZZI HAJAR</strong>
  <br>
  Software Engineering Students – Software and Application Development
  <br>
  National School of Applied Sciences of Agadir (ENSA Agadir)
</p>
<p align="center">
  <em>Academic Year 2026–2027</em>
</p>
