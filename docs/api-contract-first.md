# Task Manager API v1

## Base URL

http://localhost:8080/api/v1

---

# USER API

## 1. Create user

POST /users

### Request

```json
{
  "name": "Andrii",
  "email": "andrii@gmail.com"
}
```

### Response (201)

```json
{
  "id": 1,
  "name": "Andrii",
  "email": "andrii@gmail.com",
  "createdAt": "2026-06-23T20:00:00Z"
}
```

---

## 2. Get user

GET /users/{userId}

### Example

```
GET /users/1
```

### Response (200)

```json
{
  "id": 1,
  "name": "Andrii",
  "email": "andrii@gmail.com",
  "createdAt": "2026-06-23T20:00:00Z"
}
```

---

## 3. Get user details with tasks

GET /users/{userId}/details

### Example

```
GET /users/1/details
```

### Response (200)

```json
{
  "id": 1,
  "name": "Andrii",
  "email": "andrii@gmail.com",
  "tasks": [
    {
      "id": 1,
      "taskName": "Learn Security",
      "status": "OPEN"
    },
    {
      "id": 2,
      "taskName": "Write tests",
      "status": "IN_PROGRESS"
    }
  ],
  "createdAt": "2026-06-23T20:00:00Z"
}
```

---

## 4. Update user

PUT /users/{userId}

### Example

```
PUT /users/1
```

### Request

```json
{
  "name": "Andrii Updated",
  "email": "andrii.updated@gmail.com"
}
```

### Response (200)

```json
{
  "id": 1,
  "name": "Andrii Updated",
  "email": "andrii.updated@gmail.com",
  "createdAt": "2026-06-23T20:00:00Z"
}
```

---

## 5. Delete user

DELETE /users/{userId}

### Example

```
DELETE /users/1
```

### Response

```
204 No Content
```

---

# TASK API

## 6. Create task

POST /tasks

### Request

```json
{
  "taskName": "Learn Spring Security",
  "taskDescription": "Add authentication",
  "userId": 1
}
```

### Response (201)

```json
{
  "id": 1,
  "taskName": "Learn Spring Security",
  "taskDescription": "Add authentication",
  "status": "OPEN",
  "userId": 1,
  "createdAt": "2026-06-23T20:00:00Z"
}
```

---

## 7. Get task

GET /tasks/{taskId}

### Example

```
GET /tasks/1
```

### Response (200)

```json
{
  "id": 1,
  "taskName": "Learn Spring Security",
  "taskDescription": "Add authentication",
  "status": "OPEN",
  "userId": 1,
  "createdAt": "2026-06-23T20:00:00Z"
}
```

---

## 8. Update task

PUT /tasks/{taskId}

### Example

```
PUT /tasks/1
```

### Request

```json
{
  "taskName": "Learn JWT",
  "taskDescription": "Implement JWT authentication"
}
```

### Response (200)

```json
{
  "id": 1,
  "taskName": "Learn JWT",
  "taskDescription": "Implement JWT authentication",
  "status": "OPEN",
  "userId": 1,
  "createdAt": "2026-06-23T20:00:00Z"
}
```

---

## 9. Delete task

DELETE /tasks/{taskId}

### Example

```
DELETE /tasks/1
```

### Response

```
204 No Content
```

---

## 10. Get tasks with filters

GET /tasks

### Examples

```
GET /tasks

GET /tasks?status=OPEN

GET /tasks?userId=1

GET /tasks?userId=1&status=OPEN

GET /tasks?page=0&size=10
```

### Response (200)

```json
{
  "content": [
    {
      "id": 1,
      "taskName": "Learn Security",
      "taskDescription": "Implement JWT",
      "status": "OPEN",
      "userId": 1,
      "createdAt": "2026-06-23T20:00:00Z"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 10,
  "number": 0
}
```

---

# Error Responses

## 404

```json
{
  "timestamp": "2026-06-23T20:00:00Z",
  "status": 404,
  "message": "Task not found"
}
```

## 400

```json
{
  "timestamp": "2026-06-23T20:00:00Z",
  "status": 400,
  "message": "Validation failed"
}
```

## 409

```json
{
  "timestamp": "2026-06-23T20:00:00Z",
  "status": 409,
  "message": "Email already exists"
}
```

## 401

```json
{
  "timestamp": "2026-06-23T20:00:00Z",
  "status": 401,
  "message": "Unauthorized"
}
```
