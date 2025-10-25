# Course Registration — Spring Boot + MySQL

Simple University Course Registration System built with Spring Boot and MySQL.

## Features
- Student registration and login (simple session-based auth)
- View available courses with capacity and credits
- Enroll in courses (checks capacity and per-student credit limit)
- View student's enrolled courses

## Requirements
- Java 17+
- Maven
- MySQL server

## Setup

1. Create MySQL database and user (example):
```sql
CREATE DATABASE course_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'course_user'@'localhost' IDENTIFIED BY 'change_me';
GRANT ALL PRIVILEGES ON course_db.* TO 'course_user'@'localhost';
FLUSH PRIVILEGES;
```

2. Import schema and sample data (optional):
```bash
mysql -u course_user -p course_db < schema.sql
mysql -u course_user -p course_db < data.sql
```

3. Update `src/main/resources/application.properties` with your DB username/password.

4. Build and run:
```bash
mvn spring-boot:run
```

Open `http://localhost:8080`

Demo student in sample data: `student` / `password`

