# Lab 1 — Kiểm thử phần mềm (Statement Coverage & Path Coverage)

Dự án mẫu bằng **Java (Maven + JUnit 5 + JaCoCo)** minh họa quy trình viết chương trình có cấu trúc vòng lặp và rẽ nhánh, quản lý công việc bằng **GitHub Issues**, và thiết kế ca kiểm thử đạt **100% Statement Coverage** và **100% Path Coverage**.

---

## 🎯 Nội dung chương trình

Class chính [`StudentGradeClassifier.java`](src/main/java/com/lab1/StudentGradeClassifier.java) gồm 3 phương thức:

| Phương thức | Cấu trúc điều khiển | Mô tả |
|---|---|---|
| `calculateAverage(double[] scores)` | Vòng lặp `for` + rẽ nhánh `if` | Kiểm tra hợp lệ (`null`, rỗng, điểm ngoài `[0, 10]`) và tính điểm trung bình |
| `classify(double average)` | Chuỗi `if - else if - else` (5 nhánh) | Xếp loại học lực (`Invalid`, `Gioi`, `Kha`, `Trung binh`, `Yeu`) |
| `evaluate(double[] scores)` | Gọi hàm + rẽ nhánh `if` | Tổng hợp điểm trung bình và xếp loại học lực |

---

## 📁 Cấu trúc thư mục

```text
lab1/
├── pom.xml                                                     # Cấu hình Maven, JUnit 5 & JaCoCo
├── .gitignore
├── README.md
└── src/
    ├── main/java/com/lab1/
    │   └── StudentGradeClassifier.java                         # Chương trình chính
    └── test/java/com/lab1/
        ├── StudentGradeClassifierStatementTest.java            # Issue #1: Statement Coverage (10 tests)
        └── StudentGradeClassifierPathTest.java                 # Issue #2: Path Coverage (18 tests)
```

---

## 🛠️ Công nghệ sử dụng

- **Java**: JDK 17
- **Build tool**: Apache Maven 3.9+
- **Testing framework**: JUnit 5 (`junit-jupiter` 5.10.2)
- **Code coverage**: JaCoCo (`jacoco-maven-plugin` 0.8.12)

---

## 🚀 Hướng dẫn chạy kiểm thử & xem báo cáo Coverage

1. Di chuyển vào thư mục dự án:
   ```powershell
   cd "02_Labs_Assignments/lab1"
   ```
2. Chạy toàn bộ JUnit tests và sinh báo cáo JaCoCo:
   ```powershell
   mvn test
   ```
3. Mở báo cáo độ bao phủ trực quan bằng trình duyệt:
   ```text
   target/site/jacoco/index.html
   ```

---

## 📊 Kết quả kiểm thử (JaCoCo Report)

| Bộ test | Số test cases | Trạng thái | Line Coverage | Branch Coverage |
|---|---|---|---|---|
| `StudentGradeClassifierStatementTest` (Issue #1) | 10 | ✅ 10/10 Pass | 23 / 23 (100%) | 20 / 22 |
| `StudentGradeClassifierPathTest` (Issue #2) | 18 | ✅ 18/18 Pass | — | — |
| **Tổng cộng (`mvn test`)** | **28** | **✅ 28/28 Pass** | **23 / 23 (100%)** | **22 / 22 (100%)** |

---

## 🔄 Lộ trình Git & Issues

1. **Initial commit**: Tạo chương trình `StudentGradeClassifier` có vòng lặp và rẽ nhánh.
2. **Issue #1 — Statement Coverage**: Thêm `StudentGradeClassifierStatementTest.java` (`Closes #1`).
3. **Issue #2 — Path Coverage**: Thêm `StudentGradeClassifierPathTest.java` (`Closes #2`).
