# Acadence

## Problem Statement
Traditional Learning Management Systems (LMS) are often static, fragmented, and lack personalization. Students struggle to manage their time efficiently, while educators lack intuitive tools to structure dynamic content. Acadence aims to bridge this gap by providing an intelligent, premium platform that not only hosts courses and tracks progress but also uses AI to generate personalized study plans, ensuring an engaging, highly tailored learning experience.

## Features
- **Role-Based Access Control:** Distinct roles for Students and Admins (Instructors).
- **Course & Module Browsing:** Visually rich course catalog with real-time search functionality.
- **Interactive Learning Environment:** Integrated video lectures and rich text notes with progress tracking.
- **Dynamic Quizzes:** Topic-level assessments with instant scoring.
- **AI Study Plan Generator:** Automated, optimized study schedules based on course complexity.
- **Study Logs & Leaderboard:** Built-in time tracking and a competitive ranking system.
- **Admin Dashboard:** Comprehensive CRUD interface for managing courses, modules, videos, and questions.

## Tech Stack
**Frontend:**
- React (v19)
- Tailwind CSS
- React Router DOM
- Axios

**Backend:**
- Java 21
- Spring Boot 3.x
- Spring Data JPA
- MySQL Database
- SpringDoc OpenAPI (Swagger)

## Architecture
Acadence follows a modern **Client-Server Architecture**:
- **Presentation Layer (Frontend):** A Single Page Application (SPA) built with React that handles all UI rendering, routing, and state management.
- **Application Layer (Backend):** A Spring Boot REST API that processes business logic, handles AI study plan generation, and manages authentication/roles.
- **Data Layer:** A MySQL Database managed via Spring Data JPA for persistent storage of users, courses, quizzes, and analytics.

## Frontend Setup
1. Navigate to the frontend directory:
   ```bash
   cd acadence-frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the development server:
   ```bash
   npm start
   ```
   *The application will open at `http://localhost:3000`.*

## Backend Setup
1. Navigate to the backend directory:
   ```bash
   cd AcadenceBackend
   ```
2. Run the Spring Boot application using Maven:
   ```bash
   # On Windows
   .\mvnw spring-boot:run
   
   # On Mac/Linux
   ./mvnw spring-boot:run
   ```
   *The server will start on `http://localhost:8080`. The database will be automatically seeded on startup.*

## API Endpoints
*Complete interactive documentation is available via Swagger at `http://localhost:8080/swagger-ui.html` when the backend is running.*

**Core Endpoints:**
- `GET /users`, `GET /users/{id}`
- `GET /courses`, `GET /courses/{id}`
- `GET /subjects/course/{courseId}`
- `GET /topics/subject/{subjectId}`
- `GET /questions/topic/{topicId}`
- `POST /quiz-results`
- `POST /study-plans/generate`
- `GET /rankings`

## Database Design
The relational database is structured as follows:
- **User:** Stores authentication details, roles (`STUDENT`, `ADMIN`), and profile info.
- **Course:** The top-level educational container (1-to-Many with Subjects).
- **Subject (Module):** Groups specific learning topics (1-to-Many with Topics).
- **Topic:** Contains the actual learning material, video URLs, and notes.
- **Question:** Multiple-choice questions linked to a specific Topic.
- **QuizResult:** Tracks a User's score on a specific Topic's quiz.
- **StudyPlan:** Stores AI-generated JSON schedules linked to a User and Course.
- **StudyLog:** Tracks study sessions and hours spent.

## AI Tools Used
- **Google Gemini (DeepMind):** Used exclusively as an agentic AI coding assistant (Antigravity) to architect the platform, migrate the backend from Node.js to Java Spring Boot, debug full-stack communication, implement dynamic frontend designs, and generate custom course illustrations.

## Screenshots
*(Add screenshots of the Dashboard, Course Catalog, Learn Page, and Quiz interface here)*

## Demo Video Link
*(Insert link to the video demonstration here)*
