# B2B E-commerce Platform

A comprehensive B2B e-commerce platform where vendors (wholesalers) and shopkeepers (retailers) interact through a structured digital system. This project facilitates seamless business transactions, inventory management, and real-time communication.

## Features

### User Roles
- **Admin**: System-wide control to manage categories, subcategories, users (Vendors/Shopkeepers), and viewing all orders and platform statistics.
- **Vendor**: Wholesalers who can manage their product catalog, receive and process orders, and chat directly with shopkeepers.
- **Shopkeeper**: Retailers who can browse categories, search products, place orders (Direct or Chat-based), and track order history.

### Core Functionality
- **Authentication & Security**: Secure JWT-based authentication with Role-Based Access Control (RBAC).
- **Product Management**: Comprehensive catalog with Categories and Subcategories. Vendors can upload product images.
- **Order Processing**: 
  - **Direct Orders**: Standard e-commerce checkout flow.
  - **Chat-based Orders**: Negotiate and confirm orders via real-time chat.
- **Payment Integration**: Integrated **Razorpay** payment gateway for secure transactions.
- **Real-time Communication**: WebSocket-based chat system (using STOMP/SignalR) for instant messaging between Vendors and Shopkeepers.
- **Invoice Generation**: Automated PDF invoice generation for completed orders.
- **Responsive Design**: Modern, responsive UI built with React and Bootstrap.

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.5.8
- **Language**: Java 21
- **Database**: MySQL 8.0+
- **ORM**: Spring Data JPA (Hibernate)
- **Security**: Spring Security, JWT (0.11.5)
- **Real-time**: Spring WebSocket
- **Documentation**: SpringDoc OpenAPI (Swagger UI)
- **Payments**: Razorpay Java Client
- **Build Tool**: Maven (Wrapper included)

### Frontend
- **Framework**: React 19.2.0
- **Build Tool**: Vite 7.2.4
- **Styling**: Bootstrap 5.3 + Custom CSS
- **Routing**: React Router DOM 7.11.0
- **State/API**: Axios, Context API
- **Real-time**: @microsoft/signalr / @stomp/stompjs
- **Utilities**: Formik, Yup, jsPDF

## Prerequisites

Ensure you have the following installed on your system:
1. **Java 21** or higher
2. **Node.js 18** or higher
3. **MySQL 8.0** or higher

## Setup & installation

### 1. Database Setup
1. Open your MySQL Client (Workbench or Command Line).
2. Create the database:
   ```sql
   CREATE DATABASE B2BEcom;
   ```

### 2. Backend Configuration
1. Navigate to the backend resource directory:
   ```bash
   cd spring_boot_mvc_template/src/main/resources
   ```
2. Create a copy of `application.properties.example` and name it `application.properties`.
3. Open `application.properties` and update your secrets:
   ```properties
   # Database Credentials
   spring.datasource.password=YOUR_MYSQL_PASSWORD

   # JWT Secret (Must be 256-bit / 32+ chars)
   jwt.secret=YOUR_SECURE_JWT_SECRET

   # Razorpay Credentials (get from razorpay.com)
   razorpay.key.id=YOUR_KEY_ID
   razorpay.key.secret=YOUR_KEY_SECRET
   ```

### 3. Frontend Configuration
1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```
2. Create a copy of `.env.example` and name it `.env`.
3. The default configuration should work, but ensure the API URL matches your backend:
   ```env
   VITE_API_BASE_URL=http://localhost:8080/api
   ```

### 4. Running the Backend
Return to the project root and use the Maven Wrapper:
```bash
# Windows
cd spring_boot_mvc_template
.\mvnw spring-boot:run

# Linux/Mac
cd spring_boot_mvc_template
./mvnw spring-boot:run
```
*The backend will start on `http://localhost:8080`*

### 5. Running the Frontend
In a new terminal window:
```bash
cd frontend
npm install
npm run dev
```
*The frontend will start on `http://localhost:5173` (or similar)*

## Default Credentials

The system initializes with a default **Admin** user:
- **Email**: `admin@b2b.com`
- **Password**: `admin123`

*Note: You can register new Vendor and Shopkeeper accounts via the Registration page.*

## API Documentation

Once the backend is running, you can access the Swagger UI documentation to explore and test endpoints:
- **URL**: `http://localhost:8080/swagger-ui/index.html`

## Project Structure

```
├── spring_boot_mvc_template/      # Backend Root
│   ├── .mvn/                      # Maven Wrapper files
│   ├── src/main/java/             # Source Code (Controllers, Services, etc.)
│   ├── src/main/resources/        # Config & Static Resources
│   ├── uploads/                   # Directory for user-uploaded images
│   ├── mvnw / mvnw.cmd            # Maven Wrapper Scripts
│   └── pom.xml                    # Maven Dependencies
│
├── frontend/                      # Frontend Root
│   ├── src/                       # React Source Code
│   ├── public/                    # Static Assets
│   ├── .env.example               # Environment Variables Template
│   ├── package.json               # Node Dependencies
│   └── vite.config.js             # Vite Config
│
└── .gitignore                     # Git Exclusion Rules
```

## Contributing

1. Fork the repository.
2. Create your feature branch (`git checkout -b feature/AmazingFeature`).
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`).
4. Push to the branch (`git push origin feature/AmazingFeature`).
5. Open a Pull Request.

## License

This project is open-source and available for educational and commercial usage.