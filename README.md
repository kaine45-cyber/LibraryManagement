# Hệ Thống Quản Lý Thư Viện - Spring Boot

Ứng dụng quản lý thư viện được xây dựng bằng Spring Boot, Spring Data JPA và H2 Database.

## Cấu Trúc Project

```
src/main/java/com/example/library/
├── model/
│   ├── Book.java              # Entity Sách
│   └── Category.java          # Entity Thể loại
├── repository/
│   ├── BookRepository.java    # Repository cho Book
│   └── CategoryRepository.java # Repository cho Category
├── service/
│   ├── BookService.java       # Interface service cho Book
│   └── CategoryService.java   # Interface service cho Category
├── service/impl/
│   ├── BookServiceImpl.java  # Implementation service cho Book
│   └── CategoryServiceImpl.java # Implementation service cho Category
├── controller/
│   └── LibraryController.java # REST Controller
├── utils/
│   └── ValidateUtil.java      # Utility class cho validation
└── LibraryApplication.java    # Main Spring Boot Application
```

## Công Nghệ Sử Dụng

- **Spring Boot 3.2.0**: Framework chính
- **Spring Data JPA**: ORM và quản lý database
- **H2 Database**: In-memory database
- **Lombok**: Giảm boilerplate code
- **Java 21**: Ngôn ngữ lập trình
- **Maven**: Build tool

## Yêu Cầu Hệ Thống

- JDK 21 hoặc cao hơn
- Apache Maven 3.6+ hoặc cao hơn
- IDE hỗ trợ Java (IntelliJ IDEA, Eclipse, VS Code, NetBeans)

## Cách Build và Chạy Project

### 1. Build Project

```bash
mvn clean install
```

### 2. Chạy Project

#### Cách 1: Sử dụng Maven
```bash
mvn spring-boot:run
```

#### Cách 2: Sử dụng JAR file
```bash
mvn clean package
java -jar target/library-1.0.0.jar
```

#### Cách 3: Chạy từ IDE
- Mở project trong IDE của bạn
- Tìm file `LibraryApplication.java`
- Chạy method `main()`

### 3. Truy Cập Ứng Dụng

- **API Base URL**: `http://localhost:8083/api`
- **H2 Console**: `http://localhost:8083/h2-console`
  - JDBC URL: `jdbc:h2:mem:librarydb`
  - Username: `sa`
  - Password: (để trống)

## API Endpoints

### Quản Lý Thể Loại (Category)

#### 1. Thêm mới thể loại
```http
POST /api/categories
Content-Type: application/json

{
  "id": "CAT001",
  "name": "Văn học"
}
```

#### 2. Lấy tất cả thể loại
```http
GET /api/categories
```

#### 3. Tìm thể loại theo mã
```http
GET /api/categories/{id}
```

### Quản Lý Sách (Book)

#### 1. Thêm mới sách
```http
POST /api/books
Content-Type: application/json

{
  "id": "BOOK001",
  "title": "Đắc Nhân Tâm",
  "author": "Dale Carnegie",
  "year": 1936,
  "publisher": "Simon & Schuster",
  "category": {
    "id": "CAT001"
  }
}
```

#### 2. Lấy tất cả sách
```http
GET /api/books
```

#### 3. Tìm sách theo mã
```http
GET /api/books/{id}
```

#### 4. Tìm kiếm sách
```http
GET /api/books/search?keyword={keyword}
```
Tìm kiếm theo: tên sách, tác giả, hoặc mã thể loại

#### 5. Cập nhật sách
```http
PUT /api/books/{id}
Content-Type: application/json

{
  "id": "BOOK001",
  "title": "Đắc Nhân Tâm (Bản mới)",
  "author": "Dale Carnegie",
  "year": 1936,
  "publisher": "Simon & Schuster",
  "category": {
    "id": "CAT001"
  }
}
```

#### 6. Xóa sách
```http
DELETE /api/books/{id}
```

## Validation Rules

### Thể Loại (Category)
- ✅ Mã thể loại không được trùng
- ✅ Tên thể loại không được để trống

### Sách (Book)
- ✅ Mã sách không được trùng
- ✅ Không được để trống: mã sách, tên sách, tác giả, năm xuất bản, nhà xuất bản
- ✅ Năm xuất bản phải là số nguyên, > 0, ≤ năm hiện tại
- ✅ Mã thể loại phải tồn tại khi thêm/cập nhật sách

## Quan Hệ Giữa Các Model

- **Category**: Mã thể loại (id), Tên thể loại (name)
- **Book**: Mã sách (id), Tên sách (title), Tác giả (author), Năm xuất bản (year), Nhà xuất bản (publisher), Thể loại (category)
- **Quan hệ**: Một sách thuộc về một thể loại (ManyToOne)

## Ví Dụ Sử Dụng với cURL

### Thêm thể loại
```bash
curl -X POST http://localhost:8083/api/categories \
  -H "Content-Type: application/json" \
  -d '{"id":"CAT001","name":"Văn học"}'
```

### Thêm sách
```bash
curl -X POST http://localhost:8083/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "id":"BOOK001",
    "title":"Đắc Nhân Tâm",
    "author":"Dale Carnegie",
    "year":1936,
    "publisher":"Simon & Schuster",
    "category":{"id":"CAT001"}
  }'
```

### Lấy tất cả sách
```bash
curl http://localhost:8083/api/books
```

### Tìm kiếm sách
```bash
curl "http://localhost:8083/api/books/search?keyword=Đắc"
```

## Testing

### Chạy Unit Tests
```bash
mvn test
```

## Cấu Hình Database

Database được cấu hình trong `src/main/resources/application.properties`:
- Database: H2 (in-memory)
- DDL Auto: update (tự động tạo/update schema)
- Show SQL: true (hiển thị SQL queries trong console)

## Lưu Ý

- H2 Database là in-memory, dữ liệu sẽ mất khi ứng dụng dừng
- Để lưu dữ liệu vĩnh viễn, có thể thay đổi cấu hình H2 sang file-based database
- API hỗ trợ CORS với `@CrossOrigin(origins = "*")`

## Tác Giả

Project được tạo cho bài tập quản lý thư viện sử dụng Spring Boot.
