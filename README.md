# AI Interview Assessment Platform

A modern full-stack web application designed for conducting AI-powered mock interviews across various technical domains (Java, Spring Boot, React, AWS, DSA) and generating detailed reports/scorecards.

---

## 🛠️ Prerequisites

Before running the application, make sure you have the following installed on your machine:
1. **Java Development Kit (JDK) 17** or higher
2. **Node.js** (v18 or higher) & **npm**
3. **MySQL Server** running locally

---

## 🚀 Setup & Execution Guide

Follow these steps to get the project running on your system:

### 1. Database Setup (MySQL)
1. Ensure your MySQL server is running.
2. Open your MySQL client (e.g., MySQL Workbench, Command Line, or DBeaver) and create a database named `interviewai_db`:
   ```sql
   CREATE DATABASE interviewai_db;
   ```
3. Open `src/main/resources/application.properties` in a text editor or IDE:
   - Locate the **MySQL Configuration** section.
   - Update `spring.datasource.username` and `spring.datasource.password` to match your local MySQL credentials:
     ```properties
     spring.datasource.username=YOUR_MYSQL_USERNAME (e.g., root)
     spring.datasource.password=YOUR_MYSQL_PASSWORD
     ```

*Note: Hibernate is configured with `ddl-auto=update`, which means it will automatically construct all the tables and relationships on the first launch. A database seeder will also automatically populate the platform with 110 preseeded assessment questions.*

---

### 2. Run the Spring Boot Backend
From the root directory of the project, run the following command to start the backend server:

**On macOS / Linux:**
```bash
./mvnw spring-boot:run
```

**On Windows:**
```cmd
mvnw.cmd spring-boot:run
```

The backend will start on **`http://localhost:8080`**.

---

### 3. Run the React Frontend
1. Open a new terminal window and navigate into the `frontend` folder:
   ```bash
   cd frontend
   ```
2. Install the frontend dependencies:
   ```bash
   npm install
   ```
3. Start the Vite React development server:
   ```bash
   npm run dev
   ```

The frontend will start and be available at **`http://localhost:3000`** (or another port if 3000 is occupied). Open your browser and navigate to that URL.

---

## 🔑 Demo Account / Credentials

To log in and immediately explore the platform without registering a new user, you can use the preseeded test account:

- **Email**: `test@example.com`
- **Password**: `password123`

Alternatively, you can click on the **Register** link on the login page to create a new user account.

---

## 📦 How to Package & Send This Project to Your Friend

To share the project with your friend, you should compress it into a ZIP archive. However, **do not include temporary or generated folders** (such as `node_modules` or `target`) because they are extremely large and will be regenerated automatically when your friend runs the project.

### Quick Packaging Command (macOS Terminal)
Run the following command from the project's root directory to create a clean ZIP file called `interview-platform.zip` that automatically excludes the heavy directories:

```bash
zip -r interview-platform.zip . -x "node_modules/*" "frontend/node_modules/*" "target/*" ".git/*" ".idea/*" ".vscode/*" ".DS_Store" "*/.DS_Store"
```

Send the resulting `interview-platform.zip` to your friend. They can extract it, follow this `README.md`, and run it instantly!

---

## 📷 Screenshots

Below are some previews of the AI Interview Platform interface:

### 1. Dashboard
![Dashboard](screenshots/dashboard.png)

### 2. Configure Interview Session
![Configure Interview](screenshots/select_interview.png)

### 3. Question Screen (AI Assessment)
![Question Screen](screenshots/question_screen.png)

### 4. Scorecard & Detailed Response Report
![Detailed Report](screenshots/result.png)

### 5. Candidate Profile & Completed Badges
![Profile](screenshots/profile.png)

