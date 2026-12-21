# Lab 4 — Kiểm thử Performance & Responsive bằng Chrome Lighthouse

> **Họ và tên**: Phạm Văn Tuấn Kiệt
> **MSSV**: 23010881
> **Ngày thực hiện**: `21/12/2026`

> **Công cụ**: Google Chrome `159.0.0.0` — Lighthouse `13.6.0` & Device Toolbar

> **Tài liệu tham khảo**: https://developer.chrome.com/docs/lighthouse/overview

---

## 1. Mục tiêu bài Lab

- Sử dụng **Chrome Lighthouse** có sẵn trong Google Chrome để đo lường **Performance**, **Accessibility**, **Best Practices** và **SEO**.
- Phân tích các chỉ số hiệu năng cốt lõi: **FCP**, **LCP**, **TBT**, **CLS**, **Speed Index**.
- Kiểm thử khả năng đáp ứng giao diện (**Responsive**) trên màn hình di động bằng **Device Toolbar** (`Ctrl + Shift + M`).
- So sánh kết quả giữa 3 website thực tế và đề xuất hướng tối ưu cụ thể.

---

## 2. Danh sách website kiểm thử & Môi trường đo

| STT | Website | URL | Loại website | File báo cáo Lighthouse gốc |
|---|---|---|---|---|
| 1 | **Wikipedia** | `https://www.wikipedia.org/` | Bách khoa toàn thư (nhẹ) | [`www.wikipedia.org-20261221T161033.html`](screenshots/www.wikipedia.org-20261221T161033.html) |
| 2 | **VnExpress** | `https://vnexpress.net/` | Báo điện tử / Tin tức (nhiều ảnh, quảng cáo) | [`vnexpress.net-20261221T161241.html`](screenshots/vnexpress.net-20261221T161241.html) |
| 3 | **Tiki** | `https://tiki.vn/` | Thương mại điện tử (nhiều JS & media) | [`tiki.vn-20261221T161452.html`](screenshots/tiki.vn-20261221T161452.html) |

- **Chế độ Lighthouse**: `Navigation (Default)`
- **Thiết bị giả lập**: `Mobile`
- **Lưu ý môi trường**: Khi mở DevTools chụp Responsive trên `VnExpress` và `Tiki`, DevTools có cảnh báo dữ liệu lưu trữ (`IndexedDB`) có thể ảnh hưởng một phần đến điểm hiệu năng nếu không chạy trong cửa sổ ẩn danh.

---

## 3. Tổng hợp kết quả Lighthouse (Chế độ Mobile)

### 3.1. Điểm tổng quan (thang `0–100`)

| Website | Thiết bị | Performance | Accessibility | Best Practices | SEO | Đánh giá Performance |
|---|---|---|---|---|---|---|
| **Wikipedia** | Mobile | **100** | **95** | **100** | **100** | 🟢 Tốt |
| **Tiki** | Mobile | **79** | **48** | **96** | **100** | 🟠 Cần cải thiện |
| **VnExpress** | Mobile | **29** | **87** | **96** | **92** | 🔴 Kém |

### 3.2. Các chỉ số Performance chi tiết (Metrics)

| Website | FCP | LCP | TBT | CLS | Speed Index |
|---|---|---|---|---|---|
| **Wikipedia** | `1.4 s` | `1.4 s` | `0 ms` | `0.027` | `1.4 s` |
| **Tiki** | `1.1 s` | `2.0 s` | `820 ms` | `0.013` | `2.5 s` |
| **VnExpress** | `3.5 s` | `75.7 s` | `3,450 ms` | `0.027` | `22.3 s` |

> **Thang đánh giá chuẩn của Google Lighthouse:**
> - **90 – 100**: Tốt *(Xanh lá)*
> - **50 – 89**: Cần cải thiện *(Cam)*
> - **0 – 49**: Kém *(Đỏ)*

---

## 4. Kiểm thử Responsive (Device Toolbar)

| Website | Kích thước kiểm thử | Hiển thị bố cục | Lỗi phát hiện / Nhận xét trực quan |
|---|---|---|---|
| **Wikipedia** | Mobile (`440 x 956`) | **Đạt** | Giao diện rất gọn gàng, căn giữa chuẩn; lưới ngôn ngữ tự xếp thành 3 cột cân đối; ô tìm kiếm, chữ và nút tải ứng dụng rõ ràng; không có thanh cuộn ngang. |
| **VnExpress** | iPhone 16 (`393 x 852`) | **Đạt cơ bản (có lỗi nhỏ)** | Thanh menu thu gọn dạng hamburger (`☰`), danh mục và ảnh bài viết co vừa màn hình. **Lỗi nhỏ**: khối banner quảng cáo trên cùng để lại khoảng trắng lớn/lệch trái; popup *"Đăng nhập vào My..."* của Google bị thu hẹp và **đè lên tiêu đề bài viết chính**. |
| **Tiki** | iPhone 16 (`393 x 852`) | **Chưa đạt (lỗi nặng)** | Khi thu về kích thước điện thoại, trang vẫn giữ bố cục Desktop: thanh tìm kiếm bị cắt bên phải; cột *Danh mục* chiếm hơn nửa màn hình đẩy banner chính **tràn và bị cắt sang phải**; nút nổi *"Tải App nhận quà"* đè lên nội dung; link *"Xem thêm"* trong hộp thoại *Tiki và Cookies* hơi chồng lên dòng chữ bên cạnh. |

---

## 5. Minh chứng ảnh chụp Responsive

### Wikipedia (`440 x 956`)
![Wikipedia Responsive](screenshots/wikipedia.png)

### VnExpress (`393 x 852` — iPhone 16)
![VnExpress Responsive](screenshots/vnexpress.png)

### Tiki (`393 x 852` — iPhone 16)
![Tiki Responsive](screenshots/tiki.png)

---

## 6. Nhận xét, so sánh & Đề xuất tối ưu

### 6.1. So sánh hiệu năng giữa 3 website
- **Wikipedia dẫn đầu tuyệt đối** (`Performance = 100`, `TBT = 0 ms`, `LCP = 1.4 s`) nhờ giao diện tối giản, ít JavaScript và dung lượng ảnh nhỏ.
- **Tiki đạt mức khá** về tốc độ hiển thị (`Performance = 79`, `FCP = 1.1 s`, `LCP = 2.0 s`), nhưng bị kéo điểm do `TBT = 820 ms` và đặc biệt có **Accessibility rất thấp (`48`)** cùng lỗi hiển thị Responsive nghiêm trọng trên màn hình nhỏ.
- **VnExpress có điểm Performance thấp nhất (`29`)** do tải lượng lớn ảnh, CSS/JS và script bên thứ ba/quảng cáo: `LCP = 75.7 s`, `TBT = 3,450 ms`, `Speed Index = 22.3 s`.
- Cả 3 website đều giữ **`CLS` rất tốt** (`0.013 – 0.027`, dưới ngưỡng chuẩn `0.1`).

### 6.2. Các vấn đề chính phát hiện từ Lighthouse
- **Wikipedia**:
  - `Network dependency tree` (cần tối ưu chuỗi phụ thuộc tài nguyên).
  - Có thể tiết kiệm thêm khoảng `36 KiB` từ tối ưu ảnh và `27 KiB` từ cache.
- **Tiki**:
  - `Minimize main-thread work` (`4.1 s`), `Reduce JavaScript execution time` (`1.8 s`), `Forced reflow`.
  - `Reduce unused JavaScript` (ước tính tiết kiệm `458 KiB`) và `Improve image delivery` (`237 KiB`).
  - `Legacy JavaScript` (`32 KiB`) và `Page prevented back/forward cache restoration` (`3` lý do).
- **VnExpress**:
  - `Improve image delivery` (ước tính tiết kiệm **`3,571 KiB`** — nguyên nhân lớn nhất).
  - `Minimize main-thread work` (`47.3 s`), `Reduce JavaScript execution time` (`10.4 s`), `Forced reflow`.
  - `Reduce unused JavaScript` (`987 KiB`), `Reduce unused CSS` (`184 KiB`), `Use efficient cache lifetimes` (`269 KiB`), `Minify JavaScript` (`18 KiB`).

### 6.3. Đề xuất cải thiện
1. **Đối với VnExpress**:
   - Nén và chuyển ảnh sang định dạng thế hệ mới (**WebP / AVIF**), thêm `loading="lazy"` cho ảnh phía dưới màn hình đầu tiên.
   - Loại bỏ/chia nhỏ (**code-splitting**) JS và CSS không sử dụng, trì hoãn (`defer` / `async`) script quảng cáo để giảm `TBT` và `LCP`.
   - Cấu hình cache header dài hạn cho tài nguyên tĩnh và sửa vị trí popup đăng nhập + banner trên Mobile.
2. **Đối với Tiki**:
   - Khắc phục triệt để **Responsive layout** cho kích thước `< 768px` (ẩn/thu gọn cột *Danh mục*, dùng CSS Flexbox/Grid co giãn `max-width: 100%`, chỉnh lại z-index/vị trí nút nổi và hộp thoại cookie).
   - Cải thiện **Accessibility** (điểm hiện chỉ `48/100`): bổ sung `alt` cho ảnh, nhãn `aria-label` cho nút/ô nhập liệu và tăng độ tương phản màu chữ.
   - Giảm JS không sử dụng (`458 KiB`) và khắc phục nguyên nhân chặn `bfcache`.
3. **Đối với Wikipedia**:
   - Giữ vững kiến trúc nhẹ, có thể tinh chỉnh cache (`27 KiB`) và nén nhẹ tài nguyên ảnh (`36 KiB`) để duy trì hiệu năng tối đa.
