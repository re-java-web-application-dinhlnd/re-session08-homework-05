# Bài 5: Hệ thống Quản lý Tour Du lịch (Travel Booking)

## Phần 1: Thiết kế Kiến trúc & Logic

### 1.1 Danh sách Annotation cho từng quy tắc

| # | Quy tắc nghiệp vụ | Loại | Annotation / Công cụ |
|---|---|---|---|
| 1 | `tourCode` phải theo format `VN_XXXXX` hoặc `INT_XXXXX` | Custom Field-Level | `@ValidTourCode` + `ValidTourCodeValidator` |
| 2 | `adultPrice` > 0 | Annotation chuẩn | `@NotNull` + `@Positive` |
| 3 | `childPrice` > 0 | Annotation chuẩn | `@NotNull` + `@Positive` |
| 4 | `childPrice` ≤ `adultPrice` | Custom Class-Level | `@ValidPrice` + `ValidPriceValidator` |
| 5 | `startDate` >= hôm nay | Annotation chuẩn | `@NotNull` + `@FutureOrPresent` |
| 6 | `endDate` > `startDate` | Custom Class-Level | `@ValidSchedule` + `ValidScheduleValidator` |

**Giải thích lựa chọn:**
- **Custom Field-Level** (`@ValidTourCode`): Dùng cho quy tắc chỉ liên quan đến 1 trường, nhưng logic phức tạp hơn annotation chuẩn (regex đặc thù).
- **Custom Class-Level** (`@ValidPrice`, `@ValidSchedule`): Dùng khi cần so sánh 2 trường với nhau (cross-field validation). Annotation chuẩn như `@Min`/`@Max` chỉ nhận hằng số, không so sánh được giữa 2 field.
- **Annotation chuẩn** (`@NotNull`, `@Positive`, `@FutureOrPresent`): Dùng cho các ràng buộc đơn giản trên 1 trường.

### 1.2 Luồng dữ liệu (Data Flow)

```
User ấn "Submit Form" trên trình duyệt
        │
        ▼
Browser gửi HTTP POST /tour/add (form data)
        │
        ▼
DispatcherServlet nhận request
        │
        ▼
Spring tự động bind dữ liệu form → TourDto (Data Binding)
        │
        ▼
@Valid kích hoạt Validation Framework
        │
        ├── Chạy annotation chuẩn: @NotBlank, @NotNull, @Positive, @FutureOrPresent
        ├── Chạy custom field-level: ValidTourCodeValidator
        ├── Chạy custom class-level: ValidPriceValidator
        └── Chạy custom class-level: ValidScheduleValidator
        │
        ▼
Ghi tất cả lỗi vào BindingResult
        │
        ▼
Controller nhận BindingResult, kiểm tra hasErrors()
        │
        ├── CÓ LỖI → return "create-tour" (giữ dữ liệu cũ + hiện lỗi đỏ qua th:errors)
        └── KHÔNG LỖI → xử lý logic → redirect trang thành công
```

---

## Phần 2: Sản phẩm hoàn chỉnh

*(Source code nằm trong project đính kèm)*

**Danh sách file:**
- `validator/ValidTourCode.java` — Custom annotation field-level cho mã tour
- `validator/ValidTourCodeValidator.java` — Validator kiểm tra regex `^(VN|INT)_\d{5}$`
- `validator/ValidPrice.java` — Custom annotation class-level cho giá tiền
- `validator/ValidPriceValidator.java` — Validator so sánh childPrice ≤ adultPrice
- `validator/ValidSchedule.java` — Custom annotation class-level cho lịch trình
- `validator/ValidScheduleValidator.java` — Validator so sánh startDate < endDate
- `dto/TourDto.java` — DTO chứa tất cả annotation ràng buộc
- `controller/TourController.java` — Controller với GET (hiển thị form) và POST (validate + bắt lỗi)
- `create-tour.html` — Form Thymeleaf với th:field (giữ dữ liệu cũ) và th:errors (hiện lỗi đỏ)

---

## Phần 3: Kịch bản Test rủi ro

### Test Case 1: Gửi form hoàn toàn trống

| Trường | Giá trị gửi lên |
|---|---|
| tourCode | *(trống)* |
| adultPrice | *(trống)* |
| childPrice | *(trống)* |
| startDate | *(trống)* |
| endDate | *(trống)* |

**Hệ thống chặn:** `@NotBlank` bắt tourCode trống, `@NotNull` bắt 4 trường còn lại. Các custom validator (ValidPrice, ValidSchedule) nhận thấy giá trị null → return true (bỏ qua, để `@NotNull` lo) → không bị crash NullPointerException. Form trả về với 5 dòng lỗi đỏ.

### Test Case 2: Giá trẻ em đắt hơn người lớn

| Trường | Giá trị gửi lên |
|---|---|
| tourCode | VN_12345 |
| adultPrice | 500000 |
| childPrice | 999999 |
| startDate | 2026-06-01 |
| endDate | 2026-06-05 |

**Hệ thống chặn:** Tất cả annotation chuẩn đều pass. `ValidPriceValidator` phát hiện `childPrice (999999) > adultPrice (500000)` → return false → gắn lỗi vào field `childPrice` qua `addPropertyNode("childPrice")` → hiển thị dòng đỏ "Giá tiền không hợp lệ vé trẻ em phải rẻ hơn giá người lớn" ngay dưới ô giá trẻ em. Server không crash, không lưu dữ liệu sai.

### Test Case 3: Ngày kết thúc trước ngày khởi hành + mã tour sai format

| Trường | Giá trị gửi lên |
|---|---|
| tourCode | ABC_999 |
| adultPrice | 1000000 |
| childPrice | 500000 |
| startDate | 2026-06-10 |
| endDate | 2026-06-05 |

**Hệ thống chặn:** `ValidTourCodeValidator` kiểm tra regex `^(VN|INT)_\d{5}$` → "ABC_999" không khớp → lỗi mã tour. `ValidScheduleValidator` phát hiện `startDate (06-10) KHÔNG trước endDate (06-05)` → return false → gắn lỗi vào field `endDate` → hiển thị dòng đỏ. Cả 2 lỗi hiện đồng thời, form giữ nguyên dữ liệu đã nhập, server trả về HTTP 200 (không phải 500).
