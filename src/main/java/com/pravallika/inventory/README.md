Product Category & Inventory Management System
A complete enterprise grade backend built using Spring Boot, designed to manage Products, Categories, Warehouses, and Inventory Stock with real world features like image uploads, caching, batch processing, schedulers, and advanced exception handling.


Overview

This application provides APIs to:

- Manage product catalog (CRUD + images)
- Organize products under categories
- Track multi warehouse inventory using composite keys
- Process bulk CSV imports using Spring Batch
- Improve performance using in memory caching
- Run scheduled jobs (automatic cache cleanup)
- Support async background tasks
- Provide API documentation through Swagger
- Implement global exception handling for consistent error responses
- Log all operations to both console & file

The project is built as a production-ready REST API backend, suitable for e commerce systems, inventory management software, ERP modules, and microservices.

---

Why This Project Exists:

This backend solves real-world needs:

Product Catalog  
Companies need a central place to list their products, attach pictures, update prices, descriptions, etc.

Category Management  
Products must be organized by categories for filtering, grouping, online store menus, etc.

Inventory Tracking  
Products are stocked in multiple warehouses, requiring:

- Composite keys
- Pessimistic locking (avoiding stock oversell)
- N+1 issue handling
- Real time stock update system

Search & Pagination  
Large product catalogs need:

- Paginated results
- Sorting by attributes
- Keyword search
- Filtering by price range

Image Uploads  
Real systems store images separately and keep file paths in DB.

Caching  
To reduce database load for heavy operations like:

- Get all products
- Get product by id
- Get all categories

Batch Processing  
Import thousands of products at once using CSV.

This system implements ALL of the above patterns — making it perfect as a portfolio project.

---

Features Breakdown

Product Module
- Create, update, delete products
- Upload and serve product images
- Pagination + sorting + searching
- Soft delete (products never deleted permanently)
- Validation for all fields
- Logging for every operation

Category Module
- CRUD operations
- Pagination and sorting
- Filter categories by number of products
- Prevent N+1 problem using JOIN FETCH / EntityGraph

Inventory Module (Advanced)
- Composite key: productId + warehouseId
- Update and fetch stock per warehouse
- Pessimistic locking to avoid concurrent stock modification
- Optimistic locking using @Version
- Safeguards against N+1 queries

File Upload
- Supports multipart image upload
- Images stored in `/uploads` folder
- Unique filename generation
- Updated product image path in DB

Caching System
- `@Cacheable` for frequently-read data
- `@CacheEvict` to clear cache when updates happen
- Scheduler to auto-clear cache every night

Spring Batch
- Bulk import of products from CSV
- Reader → Processor → Writer pipeline
- Daily scheduled imports
- Manual API trigger for batch execution

Logging
- Console & file logging using Spring Boot’s default logback
- Log file auto-created in `/logs/application.log`
- Useful for debugging & auditing

Global Exception Handling  
Handles all types of errors centrally:

- 404 – Resource Not Found
- 400 – Validation failures
- 409 – Optimistic Locking conflicts
- 500 – Server errors

Returns a standard structured JSON error response.

API Documentation (Swagger / OpenAPI)  
