# Lab 3 — Kiểm thử hộp đen (Black-Box Testing)

Bài thực hành gồm 2 phần:
1. **Bài 1**: Liệt kê các kịch bản kiểm thử (*Test Scenarios*) cho màn hình **Đăng nhập**.
2. **Bài 2**: Áp dụng **Phân hoạch tương đương (*Equivalence Partitioning*)** và **Phân tích giá trị biên (*Boundary Value Analysis*)** cho bài toán **Vé xe điện theo khung giờ**, kèm mã nguồn Java & bộ test **JUnit 5**.

---

## Bài 1: Kịch bản kiểm thử chức năng Đăng nhập

### Thông số yêu cầu
- **Tên đăng nhập**: độ dài `[6–20]` ký tự.
- **Mật khẩu**: độ dài `[6–25]` ký tự.
- **Nút Đăng nhập**.
- **Quy tắc bảo mật**: Nếu đăng nhập thất bại **quá 5 lần** (tức lần thứ 6), hệ thống khóa tài khoản và thông báo:
  > *"Tài khoản đã bị khóa do đăng nhập thất bại quá 5 lần. Bạn vui lòng đăng nhập lại sau 15 phút"*.

### Danh sách Kịch bản kiểm thử (Test Scenarios)

| Nhóm | Mã TS | Kịch bản kiểm thử (Test Scenario) | Kết quả mong đợi (Expected Result) |
|---|---|---|---|
| **1. Giao diện (UI)** | `TS_01` | Kiểm tra hiển thị đầy đủ các thành phần trên màn hình | Hiển thị ô **Tên đăng nhập**, ô **Mật khẩu** (ẩn ký tự `***`/`•••`) và nút **Đăng nhập** |
| **2. Tên đăng nhập** `[6–20]` | `TS_02` | Để trống Tên đăng nhập (`0` ký tự) | Báo lỗi yêu cầu nhập Tên đăng nhập |
| | `TS_03` | Nhập Tên đăng nhập ngắn hơn biên dưới (`5` ký tự) | Báo lỗi độ dài không hợp lệ (tối thiểu 6 ký tự) |
| | `TS_04` | Nhập Tên đăng nhập đúng biên dưới (`6` ký tự) và biên trên (`20` ký tự) | Hệ thống chấp nhận độ dài hợp lệ |
| | `TS_05` | Nhập Tên đăng nhập vượt biên trên (`21` ký tự) | Báo lỗi vượt quá 20 ký tự (hoặc không cho nhập thêm) |
| | `TS_06` | Nhập Tên đăng nhập có khoảng trắng hoặc ký tự đặc biệt | Xử lý đúng theo quy định (cắt khoảng trắng hoặc báo lỗi) |
| **3. Mật khẩu** `[6–25]` | `TS_07` | Để trống Mật khẩu (`0` ký tự) | Báo lỗi yêu cầu nhập Mật khẩu |
| | `TS_08` | Nhập Mật khẩu ngắn hơn biên dưới (`5` ký tự) | Báo lỗi độ dài không hợp lệ (tối thiểu 6 ký tự) |
| | `TS_09` | Nhập Mật khẩu đúng biên dưới (`6` ký tự) và biên trên (`25` ký tự) | Hệ thống chấp nhận độ dài hợp lệ |
| | `TS_10` | Nhập Mật khẩu vượt biên trên (`26` ký tự) | Báo lỗi vượt quá 25 ký tự |
| **4. Nghiệp vụ Đăng nhập** | `TS_11` | Nhập **đúng** Tên đăng nhập và **đúng** Mật khẩu, nhấn nút Đăng nhập | Đăng nhập thành công, chuyển vào hệ thống |
| | `TS_12` | Nhập Tên đăng nhập **không tồn tại** + Mật khẩu bất kỳ | Đăng nhập thất bại, báo lỗi sai thông tin |
| | `TS_13` | Nhập **đúng** Tên đăng nhập + **sai** Mật khẩu (lần `1` đến `5`) | Đăng nhập thất bại, báo sai thông tin, tăng bộ đếm lỗi |
| **5. Khóa tài khoản** *(> 5 lần / 15 phút)* | `TS_14` | Đăng nhập sai **quá 5 lần** (lần thứ `6` liên tiếp) | Khóa tài khoản và hiện đúng thông báo khóa 15 phút |
| | `TS_15` | Tài khoản đang bị khóa (trong vòng `15 phút`, vd: `14 phút 59 giây`), nhập **đúng** thông tin | Hệ thống vẫn từ chối đăng nhập và giữ nguyên thông báo khóa |
| | `TS_16` | Sau khi hết `15 phút` (`≥ 15 phút`), nhập **đúng** thông tin | Mở khóa tự động, đăng nhập thành công và reset bộ đếm lỗi về `0` |
| | `TS_17` | Đăng nhập sai `3` lần, sau đó nhập **đúng** ở lần thứ `4` | Đăng nhập thành công và reset bộ đếm lỗi về `0` |

---

## Bài 2: Vé xe điện theo khung giờ

### 1. Trục thời gian (bước nhảy nhỏ nhất: `1 phút`)

```text
00:00 ─────── 09:29 | 09:30 ─────── 16:00 | 16:01 ─────── 19:30 | 19:31 ─────── 24:00
   [  Vé thường  ]  |  [  Vé tiết kiệm  ] |   [  Vé thường  ]  |  [  Vé tiết kiệm  ]
     (trước 9:30)   |  (9:30 -> 4:00 PM)  |  (sau 4:00 -> 7:30) |  (sau 7:30 -> 12:00 đêm)
```

### 2. Bảng các Vùng tương đương & Giá trị biên

| Mã Vùng | Loại vùng | Khoảng thời gian | Loại vé / Kết quả | Giá trị biên (Boundary Values) |
|---|---|---|---|---|
| **EP1** | Không hợp lệ | `< 00:00` | `Invalid` | `-00:01` (`hour = -1`) |
| **EP2** | Hợp lệ | `00:00 – 09:29` | **Vé thường** | Biên dưới: `00:00` <br> Biên trên: `09:29` |
| **EP3** | Hợp lệ | `09:30 – 16:00` | **Vé tiết kiệm** | Biên dưới: `09:30` <br> Biên trên: `16:00` |
| **EP4** | Hợp lệ | `16:01 – 19:30` | **Vé thường** | Biên dưới: `16:01` <br> Biên trên: `19:30` |
| **EP5** | Hợp lệ | `19:31 – 24:00` | **Vé tiết kiệm** | Biên dưới: `19:31` <br> Biên trên: `24:00` |
| **EP6** | Không hợp lệ | `> 24:00` hoặc phút $\ge 60$ | `Invalid` | `24:01`, `09:60` |

### 3. Bảng Test Cases ([`TrainTicketTest.java`](src/test/java/com/lab3/TrainTicketTest.java))

| Mã TC | Mô tả kiểm thử | Vùng | Input `(Giờ:Phút)` | Expected Output |
|---|---|---|---|---|
| **TC01** | Ngoài biên dưới (`< 00:00`) | EP1 | `-01:59` (`-1, 59`) | `Invalid` |
| **TC02** | Biên dưới vùng Vé thường sáng | EP2 | `00:00` | `Vé thường` |
| **TC03** | Đại diện vùng Vé thường sáng | EP2 | `08:00` | `Vé thường` |
| **TC04** | Biên trên vùng Vé thường sáng | EP2 | `09:29` | `Vé thường` |
| **TC05** | Biên dưới vùng Vé tiết kiệm trưa-chiều | EP3 | `09:30` | `Vé tiết kiệm` |
| **TC06** | Đại diện vùng Vé tiết kiệm trưa-chiều | EP3 | `12:30` | `Vé tiết kiệm` |
| **TC07** | Biên trên vùng Vé tiết kiệm trưa-chiều | EP3 | `16:00` | `Vé tiết kiệm` |
| **TC08** | Biên dưới vùng Vé thường chiều-tối | EP4 | `16:01` | `Vé thường` |
| **TC09** | Đại diện vùng Vé thường chiều-tối | EP4 | `18:00` | `Vé thường` |
| **TC10** | Biên trên vùng Vé thường chiều-tối | EP4 | `19:30` | `Vé thường` |
| **TC11** | Biên dưới vùng Vé tiết kiệm tối | EP5 | `19:31` | `Vé tiết kiệm` |
| **TC12** | Đại diện vùng Vé tiết kiệm tối | EP5 | `21:30` | `Vé tiết kiệm` |
| **TC13** | Biên trên vùng Vé tiết kiệm tối | EP5 | `24:00` | `Vé tiết kiệm` |
| **TC14** | Vượt biên trên (`> 24:00`) | EP6 | `24:01` | `Invalid` |
| **TC15** | Phút không hợp lệ (`>= 60`) | EP6 | `09:60` | `Invalid` |

---

## Chạy kiểm thử tự động (JUnit 5)

```powershell
cd lab3
mvn test
```

- **Kết quả**: `15 / 15` test cases **Pass**.
