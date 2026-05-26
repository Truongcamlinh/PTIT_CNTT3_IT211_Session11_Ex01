1. Lỗi cân nặng số lẻ

Quy tắc nói:

Mỗi kg tiếp theo hoặc phân số của kg tính thêm 10.000 VND.

Nghĩa là:

1.5kg = 1kg đầu + 1kg phát sinh
2.3kg = 1kg đầu + 2kg phát sinh

Nhưng code hiện tại dùng:

Math.floor(weightKg - 1)

Math.floor() làm tròn xuống, nên:

1.5 - 1 = 0.5
floor(0.5) = 0

Vì vậy 1.5kg chỉ bị tính 50.000 VND, thiếu 10.000 VND.

Đúng ra phải dùng:

Math.ceil(weightKg - 1)
2. Khoảng cách ngưỡng biên

Code hiện tại:

if (distanceKm < 10) {
    distanceFee = 0;
} else if (distanceKm < 50) {
    distanceFee = distanceKm * 5000;
} else {
    distanceFee = distanceKm * 4000;
}

Theo nghiệp vụ:

Dưới 10km: không phí
Từ 10km đến dưới 50km: 5.000/km
Từ 50km trở lên: 4.000/km

Logic này cơ bản đúng ở ngưỡng:

9.9km  → 0
10km   → 10 * 5000
49km   → 49 * 5000
50km   → 50 * 4000

Điểm cần test kỹ là 10km, 49km, 50km vì đây là điểm dễ viết sai điều kiện.