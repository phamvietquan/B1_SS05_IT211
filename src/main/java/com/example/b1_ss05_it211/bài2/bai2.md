# Bài tập 2 - Thiết kế REST API hệ thống mượn sách

| Chức năng | Method | URL | Query params | Status thành công | Status lỗi |
|---|---|---|---|---|---|
| Lấy danh sách sách | GET | /books | ?page=1&limit=10&author=... | 200 OK | 400 Bad Request |
| Lấy chi tiết sách | GET | /books/{id} | Không | 200 OK | 404 Not Found |
| Thêm sách mới | POST | /books | Không | 201 Created | 400 Bad Request |
| Cập nhật toàn bộ sách | PUT | /books/{id} | Không | 200 OK | 404 Not Found |
| Cập nhật số lượng sách | PATCH | /books/{id} | Không | 200 OK | 400 Bad Request |
| Xóa sách | DELETE | /books/{id} | Không | 204 No Content | 404 Not Found |
| Lấy danh sách thẻ mượn của sách | GET | /books/{id}/loans | Không | 200 OK | 404 Not Found |
| Tạo thẻ mượn mới | POST | /loans | Không | 201 Created | 400 Bad Request |
| Lấy chi tiết thẻ mượn | GET | /loans/{id} | Không | 200 OK | 404 Not Found |
| Trả sách (cập nhật ngày trả) | PATCH | /loans/{id} | Không | 200 OK | 400 Bad Request |

---

## Ví dụ

### Lấy sách theo tác giả

```http
GET /books?author=Nguyễn Nhật Ánh
```
## Tạo thẻ mượn
```http
POST /loans
```
Body
```json
{
  "bookId": 1,
  "borrowerName": "Nguyễn Văn A"
}
```