# 🏆 SportEntry – Sports Activities Management System

SportEntry is a Java-based desktop application developed to simplify the management of college sports activities. It provides a centralized platform for students to register for individual and team sports events, view event schedules, track participation and check competition results.

The application also provides administrative functionality to manage event outcomes and monitor student participation.

## ✨ Features

### 👤 Student Module
- **User Registration & Login:** Secure account access using email and password.
- **Eligibility Validation:** Checks student eligibility by verifying PRN against the Year Down (YD) records.
- **Individual Event Registration:** Register for individual sports activities.
- **Team Event Registration:** Create teams and register team members for sports competitions.
- **Participation History:** View previously registered events.
- **Winner History:** View achievements and positions secured in competitions.
- **Student Profile:** View personal and academic details.

### 🏅 Sports Categories

**Individual Sports**
- Running (100m, 200m, 500m)
- High Jump
- Long Jump
- Shot Put
- Javelin
- Discus Throw

**Team Sports**
- Kabaddi
- Cricket
- Basketball
- Football
- Badminton
- Rugby

### 🛠️ Admin Module
- View upcoming and occurred sports events.
- View individual event participants.
- Filter participants by gender.
- View team registrations and team members.
- Mark upcoming events as occurred.
- Record competition winners and their positions.
- View event results.

### 📢 Updates & Notifications
- Display college sports-related announcements.
- Keep students informed about sports activities and updates.

## 🧰 Tech Stack
Java - Core application development 
Java Swing - Graphical User Interface 
JDBC - Database connectivity 
MySQL - Relational database 
MySQL Connector/J - Java-MySQL integration 
Eclipse IDE - Development environment 

## 🏗️ Project Structure

```text
Sports2/
│
├── src/
│   └── com/swappy/sp/
│       ├── Mainwindow.java
│       ├── Login.java
│       ├── LoginDialog.java
│       ├── SignUpDialog.java
│       ├── User.java
│       ├── DbUtil.java
│       ├── jdbchelper.java
│       │
│       ├── Individual.java
│       ├── Team.java
│       ├── Participation.java
│       │
│       ├── Event.java
│       ├── EventAd.java
│       ├── Update.java
│       │
│       ├── Participants.java
│       ├── ParticipantsTeam.java
│       ├── TeamMembers.java
│       │
│       ├── Result.java
│       ├── Profile.java
│       ├── AdminProfile.java
│       │
│       └── Sports Registration Forms
│
├── bin/
│   └── Compiled class files
│
├── .classpath
├── .project
└── README.md
```

## ⚙️ Installation & Setup

### 1. Prerequisites

Make sure you have installed:

- Java JDK 8 or later (Java 8 compatibility is configured).
- MySQL Server 8.0.
- MySQL Connector/J.
- Eclipse IDE (recommended).

### 2. Clone the Repository

```bash
git clone <YOUR_REPOSITORY_URL>
```

Navigate to the project directory:

```bash
cd Sports2
```

### 3. Configure MySQL Database

1. Start your MySQL server.
2. Create the database named `dkte`.
3. Configure the required database tables according to the SQL queries used in `jdbchelper.java`.
4. Update the database connection details in `DbUtil.java`.

Database configuration:

```java
private static final String DB_DRIVER =
    "com.mysql.cj.jdbc.Driver";

private static final String DB_URL =
    "jdbc:mysql://localhost:3306/dkte";

private static final String DB_USER = "your_username";
private static final String DB_PASSWD = "your_password";
```

**Note:** The database schema/SQL initialization script is not included in the current project files. The required tables must be created before running the application.

### 4. Add MySQL Connector

Add MySQL Connector/J to the project's build path in Eclipse.

### 5. Run the Application

1. Open the project in Eclipse.
2. Navigate to `src/com/swappy/sp/Mainwindow.java`.
3. Run `Mainwindow.java` as a Java Application.

The application will launch the SportEntry interface.

## 🗄️ Database Connectivity

The application uses JDBC to interact with MySQL.

Database operations include:
- Student registration and authentication.
- Student eligibility validation.
- Individual and team participation records.
- Event schedules and statuses.
- Participant information.
- Competition results and rankings.
- Sports announcements.

## 🎯 Project Objective

The main objective of SportEntry is to digitize college sports activity management, reduce manual registration work, simplify participant tracking, and provide an organized system for managing sports events and their results.

## 👨‍💻 Development

Developed as a college project using Java Swing, JDBC, and MySQL.

