# Bài tập 1 - Nguyên tắc cơ bản của REST

## 1. URL trong REST

Đúng. REST thường dùng danh từ số nhiều cho URL, không dùng động từ.

- Đúng:
    - GET /students
    - POST /students

- Sai:
    - GET /getStudents
    - POST /addStudent

---

## 2. HTTP Methods

| Method | Mục đích | Body |
|---|---|---|
| GET | Lấy dữ liệu | Không |
| POST | Tạo mới dữ liệu | Có |
| PUT | Cập nhật toàn bộ | Có |
| PATCH | Cập nhật một phần | Có |
| DELETE | Xóa dữ liệu | Thường không |

---

## 3. PUT và PATCH

Dữ liệu ban đầu:

```json
{
  "id": 1,
  "name": "Bút bi",
  "price": 5000
}
```
PUT:
```
PUT /products/1
```
Body:
```
{
"name": "Bút mực"
}
```


Kết quả:
```
{
"id": 1,
"name": "Bút mực"
}
```

PATCH
```
PATCH /products/1
```

Body:
```
{
"name": "Bút mực"
}
```


Kết quả:
```
{
"id": 1,
"name": "Bút mực",
"price": 5000
}
```

PUT: cập nhật toàn bộ.

PATCH: cập nhật một phần.
## 4. HTTP Status Codes
| Mã  | Ý nghĩa               | Ví dụ                   |
| --- | --------------------- | ----------------------- |
| 200 | OK                    | Lấy dữ liệu thành công  |
| 201 | Created               | Thêm dữ liệu thành công |
| 204 | No Content            | Xóa thành công          |
| 400 | Bad Request           | Thiếu dữ liệu           |
| 404 | Not Found             | Không tìm thấy dữ liệu  |
| 500 | Internal Server Error | Lỗi server              |
