# 📱 UTH Todo - Ứng Dụng Quản Lý Công Việc Sinh Viên

**UTH Todo** là ứng dụng Android hiện đại hỗ trợ sinh viên UTH sắp xếp, quản lý công việc và thời gian hiệu quả theo 2 danh mục chính: **Học tập** và **Cuộc sống**. Dự án được xây dựng dựa trên kiến trúc MVVM, Jetpack Compose kết hợp đầy đủ các dịch vụ Firebase và REST API.

📌 **Thông tin sinh viên:**
- **Họ và tên:** Lê Nguyễn Hải Nam
- **MSSV:** 094205003174
- **Mã nguồn trên GitHub:** [https://github.com/HaiNam625/Lap_trinh_thiet_bi_di_dong/tree/UTH-Todo](https://github.com/HaiNam625/Lap_trinh_thiet_bi_di_dong/tree/UTH-Todo)

---

## 🖼️ Giao Diện Ứng Dụng (Screenshots)

| Giới thiệu | Đăng nhập | Trang chủ | Danh sách |
|---|---|---|---|
| ![](screenshots/01_onboarding.png) | ![](screenshots/02_login.png) | ![](screenshots/08_home.png) | ![](screenshots/09_list.png) |

| Chi tiết | Thêm việc | Thông báo | Cài đặt |
|---|---|---|---|
| ![](screenshots/10_detail.png) | ![](screenshots/11_add_task.png) | ![](screenshots/12_notifications.png) | ![](screenshots/13_settings.png) |

| Quên mật khẩu (1/4) | Mã OTP (2/4) | Xác nhận (4/4) | Chế độ tối (Dark Mode) |
|---|---|---|---|
| ![](screenshots/04_forgot_email.png) | ![](screenshots/05_forgot_otp.png) | ![](screenshots/06_forgot_confirm.png) | ![](screenshots/15_home_dark.png) |

*(Toàn bộ hình ảnh demo được lưu trữ tại thư mục [`screenshots/`](screenshots))*

---

## 🚀 Tính Năng Nổi Bật

### 1. Quản lý công việc & Giao diện (UI/UX)
- **Màn hình Welcome & Onboarding:** Hiển thị 3 trang giới thiệu tiện ích sinh động (chỉ xuất hiện lần đầu cài đặt).
- **Hệ thống Đăng nhập / Đăng ký:** Hỗ trợ đăng nhập với Google Credential Manager, Email/Password hoặc trải nghiệm nhanh với chế độ Khách (Guest mode).
- **Quy trình Quên mật khẩu (Data Flow 4 bước):** Truyền dữ liệu tuần tự qua Route: *Nhập Email ➔ Nhập OTP ➔ Nhập mật khẩu mới ➔ Xác nhận tổng hợp*.
- **Màn hình Trang chủ (Dashboard):** Thống kê tiến độ theo ngày (thanh % trực quan), tổng hợp số việc theo danh mục Học tập / Cuộc sống, hỗ trợ đánh dấu hoàn thành nhanh.
- **Danh sách công việc & Bộ lọc:** Tìm kiếm công việc không phân biệt dấu tiếng Việt, lọc theo danh mục, phân nhóm "Cần làm" và "Đã xong", hiển thị nhãn ưu tiên "Gấp".
- **Chi tiết & Chỉnh sửa công việc:** Thêm/sửa/xóa subtasks (việc nhỏ), cài đặt ngày giờ hạn chót, mức độ ưu tiên (Low / Medium / High), bật/tắt nhắc nhở.
- **Trung tâm Thông báo:** Tự động tổng hợp nhắc việc sắp tới, việc quá hạn, lời khen khi hoàn thành nhiều bài tập. Có màn hình trống (Empty View) khi chưa có thông báo.
- **Cài đặt & Cá nhân hóa:** Hỗ trợ Theme Sáng/Tối/Hệ thống, chọn 4 màu chủ đạo (Accent Color), điều chỉnh cỡ chữ (Font Scale), cài đặt âm thanh & báo cáo daily summary.

### 2. Xử lý tác vụ nền & Đồng bộ dữ liệu
- **Tác vụ nền (WorkManager):** Tự động lên lịch nhắc việc trước 15 phút. Nhấp vào thông báo sẽ mở trực tiếp màn hình chi tiết công việc.
- **Thông báo đẩy (Firebase Cloud Messaging):** Nhận tin nhắn thông báo đẩy từ hệ thống (Topic: `uth_todo_all`).
- **Chế độ Offline First:** Ứng dụng tự động lưu trữ dữ liệu nội bộ (Local Task Store) nếu không có kết nối Firebase hoặc Internet.

---

## 🛠️ Công Nghệ Sử Dụng

- **Ngôn ngữ:** Kotlin 100%
- **Giao diện:** Jetpack Compose, Material Design 3
- **Kiến trúc:** MVVM (Model - View - ViewModel) + Clean StateFlow Navigation
- **Điều hướng:** Type-Safe Navigation Compose (`@Serializable` Routes)
- **Lưu trữ & Mạng:** 
  - Retrofit 2 + Kotlinx Serialization + OkHttp (REST API)
  - Jetpack DataStore Preferences (Cài đặt ứng dụng)
  - WorkManager (Lên lịch nhắc nhở nền)
  - Coil (Tải và nén ảnh đại diện)
- **Hệ sinh thái Firebase:** 
  - Authentication (Google Sign-In, Email/Password, Anonymous)
  - Cloud Firestore & Cloud Storage
  - Cloud Messaging (FCM), Remote Config, Analytics & Crashlytics
- **Unit Testing:** JUnit & Kotlinx Coroutines Test

---

## 📁 Cấu Trúc Mã Nguồn

```text
app/src/main/java/com/example/uthtodo/
├── domain/model/     # Các Data Class và logic nghiệp vụ thuần (Task, SubTask, TaskStats, UserProfile...)
├── data/             # Tầng xử lý dữ liệu:
│   ├── remote/       # Call REST API (Retrofit, TaskApi, TaskDto)
│   ├── task/         # Repository quản lý Task (DefaultTaskRepository, LocalTaskStore)
│   ├── auth/         # Xác thực tài khoản (Firebase Auth, Local Auth, OTP)
│   ├── firebase/     # Firestore, Analytics, Crashlytics, Remote Config
│   ├── notification/ # Lên lịch WorkManager & xử lý thông báo FCM
│   └── local/        # Quản lý cấu hình bằng DataStore (SettingsStore)
├── di/               # Quản lý phụ thuộc thủ công (AppContainer Dependency Injection)
├── ui/               # Tầng giao diện người dùng:
│   ├── navigation/   # Định nghĩa Route, NavHost và Bottom Navigation Bar
│   ├── screens/      # Các màn hình theo MVVM (Screen + ViewModel)
│   ├── components/   # Thành phần UI tái sử dụng (Buttons, TextFields, Cards...)
│   └── theme/        # Định nghĩa màu sắc, phông chữ và chủ đề Theme
└── util/             # Tiện ích định dạng ngày giờ, xử lý ảnh và tìm kiếm tiếng Việt
```

---

## 🧩 4 Tính Chất Hướng Đối Tượng (OOP) Trong Dự Án

1. **Tính Đóng gói (Encapsulation):** Các thuộc tính trong `Task` đều là `val` chỉ đọc. Việc thay đổi dữ liệu phải thông qua các hàm nghiệp vụ như `toggleDone()`, `addSubtask()`. Lớp `TaskStats` tự đóng gói toàn bộ logic tính toán % tiến độ và biểu đồ tuần.
2. **Tính Kế thừa (Inheritance):** `Task` và `SubTask` kế thừa từ lớp cha `BaseItem`. Các loại thông báo như `DueSoon`, `Overdue`, `Congrats`, `Reminder` kế thừa từ lớp trừu tượng `AppNotification`.
3. **Tính Đa hình (Polymorphism):** Các lớp con của `AppNotification` đè (`override`) các thuộc tính tiêu đề và nội dung riêng biệt. `AuthRepository` linh hoạt sử dụng `FirebaseAuthRepository` hoặc `LocalAuthRepository` tùy thuộc môi trường.
4. **Tính Trừu tượng (Abstraction):** Sử dụng các `interface` như `TaskRepository`, `AuthRepository`, `AppAnalytics`. Tầng UI và ViewModel chỉ giao tiếp thông qua các Interface trừu tượng mà không phụ thuộc vào chi tiết cài đặt bên dưới.

---

## 💻 Hướng Dẫn Biên Dịch & Chạy Ứng Dụng

### 1. Mở dự án
- Clone Repository về máy và mở bằng **Android Studio** (Phiên bản mới nhất, JDK 17+).
- Đợi Gradle đồng bộ (Sync) hoàn tất.

### 2. Cấu hình Mock API Token (Tùy chọn)
Tạo hoặc mở file `local.properties` tại thư mục gốc và bổ sung token (nếu có):
```properties
mock.api.token=YOUR_API_TOKEN_HERE
```
*(Nếu không có token, ứng dụng vẫn hoạt động bình thường với dữ liệu mẫu được tích hợp sẵn).*

### 3. Cấu hình Firebase (Tùy chọn)
1. Thêm ứng dụng Android trên Firebase Console với Package Name: `com.example.uthtodo`.
2. Tải file `google-services.json` và chép vào thư mục `app/`.
3. Bật các dịch vụ **Authentication**, **Cloud Firestore**, và **Firebase Storage**.

### 4. Chạy Unit Test
Chạy lệnh sau trên cửa sổ Terminal để kiểm tra các bài test:
```bash
./gradlew testDebugUnitTest
```
