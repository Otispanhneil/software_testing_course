# Lab 2 — Kiểm thử hộp trắng (White-Box Testing: CFG, CC, Statement & Branch Coverage)

Dự án thực hành kiểm thử hộp trắng cho phương thức phân loại tam giác [`Triangle.classify(int a, int b, int c)`](src/main/java/com/lab2/Triangle.java) bằng **Java (Maven + JUnit 5 + JaCoCo)**.

---

## 1. Control Flow Graph (CFG)

### Cách 1: Gộp mỗi câu lệnh `if` thành 1 node quyết định (`V(G) = 5`)

![Control Flow Graph - Standard CC=5](docs/cfg_standard_cc5.png)

### Cách 2: Tách điều kiện đơn theo Short-Circuit (`V(G) = 12`)

![Short-Circuit CFG - Atomic Conditions CC=12](docs/cfg_short_circuit_cc12.png)

---

## 2. Cyclomatic Complexity (CC)

Theo **Cách 1 (chuẩn giáo trình, gộp theo `if`)**:
- **Công thức 1 (Cạnh & Đỉnh)**: $V(G) = E - N + 2 = 14 - 11 + 2 = 5$ *(gồm `Start`, `1..9`, `End`)*
- **Công thức 2 (Số node quyết định)**: $V(G) = P + 1 = 4 + 1 = 5$
- **Công thức 3 (Số miền)**: $V(G) = 5$

Theo **Cách 2 (tách 11 điều kiện đơn `||`, `&&`)**:
- $V(G) = P + 1 = 11 + 1 = 12$ (tương ứng **22 nhánh** True/False trong báo cáo JaCoCo).

---

## 3. Các đường đi độc lập (Independent Paths)

| STT | Đường đi | Ý nghĩa |
|---|---|---|
| **Path 1** | `Start → 1 → 2 → End` | Đầu vào không hợp lệ (`Invalid`) |
| **Path 2** | `Start → 1 → 3 → 4 → End` | Không phải tam giác (`Not a triangle`) |
| **Path 3** | `Start → 1 → 3 → 5 → 6 → End` | Tam giác đều (`Equilateral`) |
| **Path 4** | `Start → 1 → 3 → 5 → 7 → 8 → End` | Tam giác cân (`Isosceles`) |
| **Path 5** | `Start → 1 → 3 → 5 → 7 → 9 → End` | Tam giác thường (`Scalene`) |

---

## 4. Thiết kế bộ Test Case

### A. 100% Statement Coverage ([`TriangleStatementTest.java`](src/test/java/com/lab2/TriangleStatementTest.java))

| ID | Input `(a, b, c)` | Expected Output | Đường đi |
|---|---|---|---|
| **ST1** | `(0, 3, 4)` | `"Invalid"` | `Start → 1 → 2 → End` |
| **ST2** | `(1, 2, 3)` | `"Not a triangle"` | `Start → 1 → 3 → 4 → End` |
| **ST3** | `(3, 3, 3)` | `"Equilateral"` | `Start → 1 → 3 → 5 → 6 → End` |
| **ST4** | `(3, 3, 4)` | `"Isosceles"` | `Start → 1 → 3 → 5 → 7 → 8 → End` |
| **ST5** | `(3, 4, 5)` | `"Scalene"` | `Start → 1 → 3 → 5 → 7 → 9 → End` |

### B. 100% Branch Coverage toàn diện — 22/22 nhánh đơn ([`TriangleBranchTest.java`](src/test/java/com/lab2/TriangleBranchTest.java))

| ID | Input `(a, b, c)` | Expected Output | Nhánh điều kiện đơn được kích hoạt |
|---|---|---|---|
| **BC1** | `(0, 3, 4)` | `"Invalid"` | `a <= 0` (`True`) |
| **BC2** | `(3, 0, 4)` | `"Invalid"` | `b <= 0` (`True`) |
| **BC3** | `(3, 4, -1)` | `"Invalid"` | `c <= 0` (`True`) |
| **BC4** | `(1, 2, 3)` | `"Not a triangle"` | `a + b <= c` (`True`) |
| **BC5** | `(1, 3, 2)` | `"Not a triangle"` | `a + c <= b` (`True`) |
| **BC6** | `(5, 2, 3)` | `"Not a triangle"` | `b + c <= a` (`True`) |
| **BC7** | `(3, 3, 3)` | `"Equilateral"` | `a == b` (`True`) && `b == c` (`True`) |
| **BC8** | `(3, 3, 4)` | `"Isosceles"` | `5b` (`False`) → `7a: a == b` (`True`) |
| **BC9** | `(4, 3, 3)` | `"Isosceles"` | `7b: b == c` (`True`) |
| **BC10** | `(3, 4, 3)` | `"Isosceles"` | `7c: a == c` (`True`) |
| **BC11** | `(3, 4, 5)` | `"Scalene"` | Tất cả điều kiện `False` |

---

## 5. Chạy kiểm thử & Kết quả JaCoCo

```powershell
cd lab2
mvn test
```

- **Tests run**: `16` (`5` Statement + `11` Branch) — **Pass 100%**
- **Branch Coverage (JaCoCo)**: `22 / 22` (**100%**, `BRANCH_MISSED = 0`)
- **Line Coverage trong `classify()`**: **100%**
