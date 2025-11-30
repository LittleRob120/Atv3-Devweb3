# Automanager Project

## Overview
The Automanager project is a Spring Boot application designed to manage various entities such as companies, goods, services, users, vehicles, and sales. It provides a RESTful API for interacting with these entities and includes features for security, validation, and HATEOAS support.

## Project Structure
The project follows a standard Maven structure with the following key directories and files:

- **pom.xml**: Maven configuration file for managing dependencies and build settings.
- **src/main/java**: Contains the main application code, including controllers, services, entities, and configuration classes.
- **src/main/resources**: Contains application properties and configuration files.
- **src/test/java**: Contains unit tests for the application.

## Setup Instructions
1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd automanager-1-1
   ```

2. **Build the Project**
   Use the following command to build the project:
   ```bash
   ./mvnw clean install
   ```

3. **Run the Application**
   To run the application, use:
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the API**
   The API will be available at `http://localhost:8080`. You can use tools like Postman or curl to interact with the endpoints.

## Usage
The application provides various endpoints for managing entities. Below are some examples:

- **Companies**
  - `GET /api/empresas`: Retrieve all companies.
  - `POST /api/empresas`: Create a new company.

- **Goods**
  - `GET /api/mercadorias`: Retrieve all goods.
  - `POST /api/mercadorias`: Create a new good.

- **Services**
  - `GET /api/servicos`: Retrieve all services.
  - `POST /api/servicos`: Create a new service.

- **Users**
  - `GET /api/usuarios`: Retrieve all users.
  - `POST /api/usuarios`: Create a new user.

- **Vehicles**
  - `GET /api/veiculos`: Retrieve all vehicles.
  - `POST /api/veiculos`: Create a new vehicle.

- **Sales**
  - `GET /api/vendas`: Retrieve all sales.
  - `POST /api/vendas`: Create a new sale.

## Testing
Unit tests are provided for the main application and services. To run the tests, use:
```bash
./mvnw test
```

## Contributing
Contributions are welcome! Please submit a pull request or open an issue for any enhancements or bug fixes.

## License
This project is licensed under the MIT License. See the LICENSE file for details.