# Employee Management System Pro (EMS Pro)

A professional, full-stack Employee Management System built with **Spring Boot**, **Hibernate (JPA)**, and **Thymeleaf**.

## 🌟 Key Features
- **Modern UI**: Clean, responsive frontend built with Bootstrap 5 and custom CSS.
- **Full CRUD**: Create, Read, Update, and Delete employees.
- **Smart Validation**: Real-time server-side validation for emails, salaries, and required fields.
- **Embedded Database**: Uses H2 database (file-based) for instant setup—no database install required.
- **Clean Architecture**: Follows Controller-Service-Repository-Model pattern.

## 🛠 Tech Stack
- **Backend**: Spring Boot 3, Spring Data JPA (Hibernate 6)
- **Frontend**: Thymeleaf, Bootstrap 5, Inter Font
- **Database**: H2 (In-memory/File-based)
- **Language**: Java 23 (compatible with 17+)

## 🚀 How to Run
1. **Open the project** in IntelliJ IDEA, Eclipse, or VS Code.
2. Ensure you have the **Java extension** or **Spring Boot extension** installed.
3. Run the `com.ems.EMSApplication` class.
4. Open your browser and go to: `http://localhost:8080`
5. To view the raw database tables, visit: `http://localhost:8080/h2-console`
   - **JDBC URL**: `jdbc:h2:file:./ems_db`
   - **User**: `sa`, **Password**: (leave blank)

## 📁 File Structure
- `src/main/java/com/ems/controller/EmployeeController.java`: Manages web routing.
- `src/main/java/com/ems/service/EmployeeService.java`: Shared business logic.
- `src/main/java/com/ems/repository/EmployeeRepository.java`: Database access layer (managed by Spring Data).
- `src/main/java/com/ems/model/Employee.java`: Data model with JPA annotations.
- `src/main/resources/templates/`: UI pages (`index`, `new_employee`, `update_employee`).
- `src/main/resources/application.properties`: System performance and DB settings.
