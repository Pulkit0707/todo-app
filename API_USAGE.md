# Todo App API Usage Guide

## Overview
This is a Spring Boot todo application with authentication and user-specific todo items. Each user can only see and manage their own todo items.

## Setup
1. Build the project: `./mvnw clean install`
2. Run the application: `./mvnw spring-boot:run`
3. The application will create a SQLite database file `todo.db` in the project root

## Database
- Uses SQLite with Spring Data JPA
- Database file: `todo.db` (auto-created)
- Tables: `users` and `items`

## Security Features
- All `/item/**` endpoints require authentication
- Users can only access their own todo items
- Passwords are hashed using BCrypt

## API Endpoints

### 1. Register a New User
**POST** `/user`
```json
{
  "username": "john",
  "password": "password123"
}
```
**Note:** User must be created before logging in and creating todo items.

### 2. Login
**POST** `/login`
- Form parameters:
  - `username`: your username
  - `password`: your password
- Use form-based authentication
- After successful login, the session is maintained via cookies

### 3. Logout
**POST** `/logout`
- Ends the current session

### 4. Create Todo Item
**POST** `/item`
```json
{
  "title": "Buy groceries",
  "completed": false
}
```
**Requires:** Authentication

### 5. Get All Todo Items (for logged-in user)
**GET** `/item`

**Returns:** List of todo items belonging to the authenticated user
**Requires:** Authentication

### 6. Get Todo Item by ID
**GET** `/item/id/{id}`

**Returns:** Todo item if it belongs to the authenticated user
**Requires:** Authentication

### 7. Update Todo Item
**PUT** `/item`
```json
{
  "id": 1,
  "title": "Buy groceries - Updated",
  "completed": true
}
```
**Requires:** Authentication (can only update own items)

### 8. Delete Todo Item
**DELETE** `/item`
```json
{
  "id": 1
}
```
**Requires:** Authentication (can only delete own items)

## Testing with cURL

### 1. Register a user
```bash
curl -X POST http://localhost:8080/user \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"password123"}'
```

### 2. Login and save session cookie
```bash
curl -c cookies.txt -X POST http://localhost:8080/login \
  -d "username=john&password=password123"
```

### 3. Create a todo item (using saved cookie)
```bash
curl -b cookies.txt -X POST http://localhost:8080/item \
  -H "Content-Type: application/json" \
  -d '{"title":"Buy groceries","completed":false}'
```

### 4. Get all todo items
```bash
curl -b cookies.txt http://localhost:8080/item
```

### 5. Update a todo item
```bash
curl -b cookies.txt -X PUT http://localhost:8080/item \
  -H "Content-Type: application/json" \
  -d '{"id":1,"title":"Buy groceries - Updated","completed":true}'
```

### 6. Delete a todo item
```bash
curl -b cookies.txt -X DELETE http://localhost:8080/item \
  -H "Content-Type: application/json" \
  -d '{"id":1}'
```

### 7. Logout
```bash
curl -b cookies.txt -X POST http://localhost:8080/logout
```

## Notes
- Each user can only see and manage their own todo items
- User must be created first before creating todo items
- All item operations require authentication
- CSRF is disabled for easier REST API testing
