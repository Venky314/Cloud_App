# Simple MVC Architecture - CRUD Operations

This project demonstrates a simple Model-View-Controller (MVC) architecture with basic CRUD operations without using a database.

## Project Structure

```
src/main/java/com/example/mvc/
├── MainApplication.java          # Main entry point of the application
├── model/
│   ├── User.java                 # User entity/model class
│   └── UserRepository.java       # Data access layer (in-memory storage)
├── controller/
│   └── UserController.java       # Controller handling CRUD operations
└── view/
    └── UserView.java             # View layer for user interface
```

## Architecture Overview

### Model Layer
- **User.java**: Represents the User entity with properties (id, name, email, timestamps)
- **UserRepository.java**: Singleton repository that manages user data in memory using ArrayList

### Controller Layer
- **UserController.java**: Handles business logic and coordinates between Model and View
- Implements all CRUD operations:
  - Create User
  - Read User (by ID and all users)
  - Update User
  - Delete User

### View Layer
- **UserView.java**: Handles all user interface display and input prompts
- Provides console-based interface for the application

## Features

### CRUD Operations
1. **Create User**: Add new users with name and email
2. **Read User**: 
   - View a specific user by ID
   - View all users in tabular format
3. **Update User**: Modify existing user details
4. **Delete User**: Remove users by ID
5. **Additional Features**:
   - Get total user count
   - Pre-populated sample data

### Key Characteristics
- **No Database**: Uses in-memory storage with ArrayList
- **Singleton Pattern**: UserRepository ensures single instance
- **Thread Safety**: Uses AtomicInteger for ID generation
- **Error Handling**: Comprehensive input validation and error messages
- **Console Interface**: Simple command-line interface

## How to Run

1. Compile the project:
```bash
javac src/main/java/com/example/mvc/*.java src/main/java/com/example/mvc/model/*.java src/main/java/com/example/mvc/controller/*.java src/main/java/com/example/mvc/view/*.java
```

2. Run the application:
```bash
java -cp src/main/java com.example.mvc.MainApplication
```

## Usage Instructions

When you run the application, you'll see a menu with the following options:

1. **Create User**: Enter name and email to add a new user
2. **View User by ID**: Enter a user ID to see specific user details
3. **View All Users**: Display all users in a formatted table
4. **Update User**: Modify existing user information
5. **Delete User**: Remove a user by ID
6. **Get User Count**: Show total number of users
7. **Exit**: Close the application

## Sample Data

The application starts with 3 sample users:
- John Doe (john.doe@example.com)
- Jane Smith (jane.smith@example.com)  
- Bob Johnson (bob.johnson@example.com)

## Technical Details

### Dependencies
- Java 8+ (uses LocalDateTime and AtomicInteger)
- No external libraries required

### Design Patterns Used
- **MVC Pattern**: Separation of concerns
- **Singleton Pattern**: For UserRepository
- **Repository Pattern**: For data access abstraction

### Data Flow
1. User input → View → Controller → Model → Repository
2. Data retrieval → Repository → Model → Controller → View → User display

## Benefits of This Architecture

1. **Separation of Concerns**: Each layer has specific responsibilities
2. **Maintainability**: Easy to modify individual components
3. **Testability**: Components can be tested independently
4. **Scalability**: Easy to extend with new features
5. **No Database Dependencies**: Simple setup and deployment

## Future Enhancements

- Add file-based persistence
- Implement validation framework
- Add logging functionality
- Create unit tests
- Add more complex entities and relationships
- Implement REST API endpoints
