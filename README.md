# Recipe Project

A Spring Boot application for managing recipes and ingredients with user authentication and JWT-based security.

## Features

- **User Authentication**: Secure login and registration with JWT token management
- **Recipe Management**: Create, read, update, and delete recipes
- **Ingredient Management**: Manage ingredients and their associations with recipes
- **Category Management**: Organize recipes by categories
- **User Profiles**: Manage user information and preferences
- **Response System**: Handle user responses and feedback
- **Security**: JWT authentication and role-based access control

## Technologies Used

- **Framework**: Spring Boot
- **Language**: Java
- **Database**: (configured in application.properties)
- **Security**: JWT (JSON Web Tokens)
- **Build Tool**: Maven
- **Mapping**: MapStruct for DTO conversion

## Project Structure

```
src/
├── main/
│   ├── java/com/example/recipetproject/
│   │   ├── config/              # Security and JWT configuration
│   │   ├── Controller/          # REST API endpoints
│   │   ├── Dto/                 # Data Transfer Objects
│   │   ├── model/               # Entity models
│   │   ├── Repository/          # Data access layer
│   │   └── Service/             # Business logic
│   └── resources/
│       └── application.properties  # Application configuration
└── test/                        # Unit tests
```

## Getting Started

### Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd recipetproject
```

2. Build the project:
```bash
mvn clean build
```

3. Configure your database in `src/main/resources/application.properties`

### Running the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080` by default.

## API Endpoints

### Authentication
- `POST /auth/register` - Register a new user
- `POST /auth/login` - Login and get JWT token

### Recipes
- `GET /api/recipes` - Get all recipes
- `POST /api/recipes` - Create a new recipe
- `GET /api/recipes/{id}` - Get recipe by ID
- `PUT /api/recipes/{id}` - Update a recipe
- `DELETE /api/recipes/{id}` - Delete a recipe

### Ingredients
- `GET /api/ingredients` - Get all ingredients
- `POST /api/ingredients` - Create a new ingredient
- `PUT /api/ingredients/{id}` - Update an ingredient
- `DELETE /api/ingredients/{id}` - Delete an ingredient

### Categories
- `GET /api/categories` - Get all categories
- `POST /api/categories` - Create a new category

### Users
- `GET /api/users/{id}` - Get user profile
- `PUT /api/users/{id}` - Update user profile

## Configuration

Edit `src/main/resources/application.properties` to configure:
- Database connection
- Server port
- JWT secret and expiration
- Other Spring Boot settings

## Security

The application uses JWT (JSON Web Tokens) for authentication. Include the token in the `Authorization` header:

```
Authorization: Bearer <your-jwt-token>
```

## Testing

Run tests with:
```bash
mvn test
```

## License

This project is licensed under the MIT License.

## Support

For issues and questions, please contact the development team.
