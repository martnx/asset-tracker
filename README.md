# 📦 Enterprise Asset Tracker

A lightweight, full-stack web application for logging, managing, and tracking organizational IT assets (hardware, software, peripherals) throughout their operational lifecycle. Built with **Java Spring Boot**, **Spring Data JPA**, **H2 Database**, and **Vanilla JavaScript**.

---

## 🚀 Features

- **Asset Management (CRUD):** Log new assets, retrieve active inventory, update asset statuses (`AVAILABLE` / `ASSIGNED`), and remove retired records.
- **Dynamic Frontend UI:** Built with pure HTML5, CSS3, and JavaScript (`fetch` API) for smooth, non-reloading asynchronous DOM updates.
- **RESTful API Backend:** Clean architecture separation using Spring Boot REST controllers, repository layers, and JPA entities.
- **Persistent Local Database:** Configured with an embedded H2 database that saves records locally to disk (`./data/assetdb`).

---

## 🛠 Tech Stack

- **Backend:** Java 17 / 21, Spring Boot 3.x (Spring Web, Spring Data JPA)
- **Frontend:** HTML5, CSS3, JavaScript (ES6+ Fetch API)
- **Database:** H2 Database Engine (File-based persistence)
- **Build Tool:** Apache Maven

---

## 📂 Project Structure

```text
asset-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/example/assettracker/
│   │   │   ├── AssetTrackerApplication.java  # Main entry point
│   │   │   ├── Asset.java                    # JPA Entity Model
│   │   │   ├── AssetRepository.java          # JPA Repository Interface
│   │   │   └── AssetController.java          # REST API Controller
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html                # Single Page App Frontend
│   │       └── application.properties        # Application Configuration
│   └── test/
├── pom.xml                                   # Maven Dependencies
└── .gitignore
```

---

## ⚡ Getting Started

### Prerequisites

Ensure you have the following installed on your local machine:
- **Java Development Kit (JDK):** Version 17 or higher
- **IDE:** IntelliJ IDEA, VS Code, or Eclipse
- **Browser:** Modern web browser (Chrome, Firefox, Edge)

### Running the Application Locally

1. **Clone the repository:**
   ```bash
   git clone https://github.com/YOUR_USERNAME/asset-tracker.git
   cd asset-tracker
   ```

2. **Build and Run via Maven:**
   - On Windows:
     ```cmd
     mvnw spring-boot:run
     ```
   - On Linux / macOS:
     ```bash
     ./mvnw spring-boot:run
     ```
   *(Alternatively, open `AssetTrackerApplication.java` inside your IDE and click **Run**).*

3. **Access the Web Interface:**
   Open your browser and navigate to:
   ```text
   http://localhost:8080
   ```

---

## 🔌 API Endpoints

| HTTP Method | Endpoint | Description | Request Body / Params |
| :--- | :--- | :--- | :--- |
| **GET** | `/api/assets` | Retrieve all registered assets | None |
| **POST** | `/api/assets` | Create a new asset record | JSON: `{ "name": "...", "category": "...", "status": "AVAILABLE" }` |
| **PUT** | `/api/assets/{id}/status` | Update status of an asset | URL Param: `?status=ASSIGNED` |
| **DELETE** | `/api/assets/{id}` | Remove an asset record by ID | None |

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).
