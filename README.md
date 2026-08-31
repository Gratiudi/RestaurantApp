# Restaurant System

A Spring Boot web application for managing restaurant operations including menu management, staff roles, order handling, and table management.

## Features

- **Menu Management**: Add, edit, and delete menu items with categories, meal types, and prices.
- **Order Management**: Place orders for dining-in or delivery with preference-based filtering.
- **Staff Management**: Role-based access for managers, servers, and kitchen staff.
- **Table Management**: Manage restaurant table availability and assignments.
- **Role-Based Dashboards**: Different UI/access levels for manager, server, and kitchen staff roles.

## Tech Stack

- **Backend**: Spring Boot 3.4.1, Spring MVC, Spring Data JPA
- **Frontend**: Thymeleaf, HTML5, Bootstrap CSS
- **Database**: MySQL 8.0
- **Build Tool**: Maven 3.9.9
- **Java**: 22 (compatible with JDK 21+)

## Prerequisites

- **Java**: JDK 21 or later (currently running on Java 22)
- **Maven**: 3.9.x (included via Maven Wrapper `mvnw`)
- **MySQL**: 8.0 installed and running
- **Git**: For version control

## Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/Gratiudi/RestaurantApp.git
cd RestaurantApp
```

### 2. Start MySQL Service

Ensure MySQL is running on your machine. On Windows:

```powershell
Start-Service MySQL80
```

On Linux/Mac:

```bash
mysql.server start
```

### 3. Create the Database

Open MySQL client and create the database:

```sql
CREATE DATABASE restaurantsystem;
```

The application will automatically create tables and seed initial data on first startup.

### 4. Build and Run the Application

Using the Maven Wrapper (recommended):

```bash
./mvnw spring-boot:run
```

Or if you have Maven installed globally:

```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080`

## Default Staff Credentials

The application seeds default staff accounts on startup:

| Staff ID | Password | Role         |
| -------- | -------- | ------------ |
| MGR001   | MGR1234  | Manager      |
| SRV001   | SVR1234  | Server       |
| KST001   | KST1234  | KitchenStaff |

## How to Access and Manage the Database

### View Database via MySQL Command Line

```bash
mysql -u root -p
# Password: db123

USE restaurantsystem;
SHOW TABLES;
```

### View Tables

**Staff Table:**

```sql
SELECT * FROM staff;
```

**Menu Table:**

```sql
SELECT * FROM menu;
```

**Orders Table:**

```sql
SELECT * FROM orders;
```

**Restaurant Tables:**

```sql
SELECT * FROM restaurant_tables;
```

### Add Data via SQL

**Add a new menu item:**

```sql
INSERT INTO menu (item_name, category, meal_type, price)
VALUES ('Grilled Salmon', 'Non-Fasting', 'Dinner', 24.99);
```

**Add a new staff member:**

```sql
INSERT INTO staff (staff_id, role_password, staff_role)
VALUES ('MGR002', 'PASSWORD123', 'Manager');
```

**Create a new restaurant table:**

```sql
INSERT INTO restaurant_tables (table_no, is_available)
VALUES (26, 1);
```

**Place an order:**

```sql
INSERT INTO orders (ordered_items, delivery_address, o_status, table_no)
VALUES ('Grilled Salmon, Caesar Salad', NULL, 'Pending', 5);
```

### Add Data via the Web Application

1. **Login**: Go to http://localhost:8080 → Click "Staff Login"
2. **Use Manager Credentials**: ID: `MGR001`, Password: `MGR1234`
3. **Add Menu Items**: Navigate to menu management page to add new items
4. **Place Orders**: From the homepage, click "Today's Menu" → filter by preferences → place order
5. **View Orders**: Different dashboards show order status for servers and kitchen staff

## Project Structure

```
src/main/java/com/restaurant/system/restaurant_system/
├── HomePageController.java              # Homepage routing
├── RestaurantSystemApplication.java     # App entry point & data seeding
├── Menu/
│   ├── Menu.java                       # Entity
│   ├── MenuRepository.java             # DB access
│   ├── MenuService.java                # Business logic
│   └── MenuController.java             # Web endpoints
├── Orders/
│   ├── Order.java                      # Entity
│   ├── Preference.java                 # Filter preferences
│   ├── OrdersRepository.java           # DB access
│   ├── OrderService.java               # Business logic
│   └── OrderController.java            # Web endpoints
├── RestaurantTables/
│   ├── RestaurantTable.java            # Entity
│   ├── RestaurantTableRepository.java  # DB access
│   ├── RestaurantTableService.java     # Business logic
│   └── RestaurantTableController.java  # REST API endpoints
├── Staff/
│   ├── Staff.java                      # Entity
│   ├── StaffLoginRequest.java          # Login DTO
│   ├── LoginResponse.java              # Response DTO
│   ├── StaffRepository.java            # DB access
│   ├── StaffService.java               # Business logic
│   └── StaffController.java            # Web endpoints
└── Security/
    └── SecurityConfig.java             # Spring Security (currently disabled)

src/main/resources/
├── application.properties               # DB & app config
└── templates/
    ├── homepage.html                   # Landing page
    ├── login.html                      # Staff login
    ├── menu.html                       # Menu list (manager)
    ├── menu-form.html                  # Add/edit menu items
    ├── OrderForm.html                  # Order preferences filter
    ├── FilteredMenu.html               # Filtered menu results
    ├── OrderOption.html                # Dining-in vs Delivery choice
    ├── server-dashboard.html           # Server dashboard
    ├── kitchen-dashboard.html          # Kitchen staff dashboard
    └── manager-dashboard.html          # Manager dashboard
```

## Database Configuration

The application connects to MySQL using these settings (in `application.properties`):

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/restaurantsystem
spring.datasource.username=root
spring.datasource.password=db123
spring.jpa.hibernate.ddl-auto=update
```

- **Database Name**: `restaurantsystem`
- **Host**: localhost
- **Port**: 3306
- **Username**: root
- **Password**: db123
- **Auto Schema Update**: Enabled (tables created automatically on startup)

## API Endpoints

### Staff

- `GET /api/v1/Staff` — Server dashboard page
- `POST /api/v1/Staff/login` — Authenticate staff
- `GET /api/v1/Staff/login` — Login page

### Menu

- `GET /menu` — List all menu items (manager)
- `GET /menu/add` — Add menu item form
- `GET /menu/edit/{ItemID}` — Edit menu item form
- `POST /menu/add` — Save new/edited menu item
- `POST /menu/delete/{ItemID}` — Delete menu item

### Orders

- `GET /orders/order` — Order preferences form
- `POST /orders/order` — Filter menu by preferences
- `POST /orders/select-option` — Choose dining-in or delivery
- `POST /orders/place-dining` — Place dining-in order
- `POST /orders/place-delivery` — Place delivery order
- `GET /orders` — List all orders (API)
- `GET /orders/{orderID}` — Get order details (API)

### Tables

- `GET /api/v1/tables` — List all tables (API)
- `GET /api/v1/tables/{tableNO}` — Get table details (API)
- `POST /api/v1/tables` — Create table (API)
- `PUT /api/v1/tables/{tableNO}` — Update table (API)
- `DELETE /api/v1/tables/{tableNO}` — Delete table (API)

## Troubleshooting

### MySQL Connection Error

**Error**: `Communications link failure`  
**Solution**: Ensure MySQL service is running:

```powershell
Start-Service MySQL80
```

### Port 8080 Already in Use

**Error**: `Address already in use`  
**Solution**: Change port in `application.properties`:

```properties
server.port=8081
```

### Database Does Not Exist

**Error**: `Unknown database 'restaurantsystem'`  
**Solution**: Create the database:

```sql
CREATE DATABASE restaurantsystem;
```

### Thymeleaf Template Not Found

**Error**: `Could not resolve template`  
**Solution**: Ensure templates are in `src/main/resources/templates/` and file names match exactly (case-sensitive on Linux).

## Known Limitations

1. **No Active Authentication**: Spring Security is implemented but disabled. Credentials are validated but not enforced with @Secured or @PreAuthorize annotations.
2. **Plaintext Passwords**: Staff passwords are stored without hashing. In production, use bcrypt or similar.
3. **No Multi-User Session Management**: Multiple concurrent logins not fully tested.
4. **Limited Error Handling**: Some edge cases may return generic error pages instead of user-friendly messages.

## Future Enhancements

- Enable Spring Security and implement proper role-based access control
- Add password hashing (bcrypt)
- Implement comprehensive error handling and validation
- Add order status updates and notifications
- Implement kitchen ticket printing system
- Add payment processing integration
- Create mobile-responsive UI
- Add comprehensive unit and integration tests

## Development

### Run Tests

```bash
./mvnw test
```

### Build JAR

```bash
./mvnw clean package
```

### Run Built JAR

```bash
java -jar target/restaurant-system-0.0.1-SNAPSHOT.jar
```

### View SQL Queries (for debugging)

SQL queries are logged to console. Set in `application.properties`:

```properties
spring.jpa.show-sql=true
```

## Contributing

1. Create a feature branch: `git checkout -b feature/your-feature`
2. Commit changes: `git commit -m "feat: your feature"`
3. Push to GitHub: `git push origin feature/your-feature`
4. Open a Pull Request

## License

This project is provided as-is for educational and development purposes.

## Contact

For questions or issues, please open a GitHub issue on the [RestaurantApp repository](https://github.com/Gratiudi/RestaurantApp).

---

**Last Updated**: August 13, 2026  
**Version**: 0.0.1-SNAPSHOT
