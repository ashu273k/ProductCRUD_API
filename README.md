#  🛒 Product CRUD API – Spring Boot

## 📌 Overview
This project is a simple **Spring Boot REST API** that implements full **CRUD (Create, Read, Update, Delete)** operations for managing products using an **in-memory data store**.

It is designed to help understand:
- REST API fundamentals
- Spring Boot controller annotations
- HTTP methods and status codes
- JSON ↔ Java object mapping

---

## 🧱 Project Structure

```text
productcrud_api/
├── controllers/
│ └── ProductController.java
├── models/
│ └── Product.java
└── application.properties
```


---

## 🧠 Learning Outcomes
- Understood REST architecture and CRUD operations
- Learned how `@RestController` works
- Used `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`
- Learned `@RequestBody` and `@PathVariable`
- Handled HTTP responses using `ResponseEntity`
- Used `Map<Long, Object>` as an in-memory database
- Generated unique IDs using `AtomicLong`

---

## 🚀 API Endpoints

### Get all products
```json
  {
        "id": 1,
        "name": "Laptop",
        "price": 55000.0,
        "category": "Electronics"
    },
    {
        "id": 3,
        "name": "Top",
        "price": 5000.0,
        "category": "Clothing"
    },
    {
        "id": 4,
        "name": "Table",
        "price": 5000.0,
        "category": "Furniture"
    }
```

### GET /api/products/{id}

### Create product

**POST /api/products**
```json
{
  "name": "Chair",
  "price": 2000,
  "category": "Furniture"
}
```

### Update product
**PUT /api/products/{id}**

### Delete product
**DELETE /api/products/{id}**

### Count products (Bonus)
**GET /api/products/count**

## 🧪 Testing

APIs were tested using Postman and browser.

## 📌 Notes

- No database is used (in-memory store only)

- Data resets when the application restarts

- Designed for learning and practice

## ✅ Status

- ✔ Assignment Completed
- ✔ All CRUD operations working
- ✔ Proper HTTP status codes used