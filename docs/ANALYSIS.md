# Ghi chu phan tich ngan gon

## XepLoaiService
Decision nodes: 5
- D1: diemTB < 0 || diemTB > 10
- D2: diemTB >= 8.5
- D3: diemTB >= 7.0
- D4: diemTB >= 5.5
- D5: coThiLai

CC = 5 + 1 = 6

## WaterBillCalculator
Decision nodes: 5
- N1 soM3 <= 0
- N2 ho_ngheo
- N3 dan_cu
- N4 soM3 <= 10
- N5 soM3 <= 20

CC = 6

## PhiShip
Decision nodes: 7
CC = 8
Duoc dai dien bang 6 test path co y nghia theo de lab.

## LoanValidator
Atomic conditions:
- tuoi >= 22
- thuNhap >= 10_000_000
- coTaiSanBaoLanh
- diemTinDung >= 700
MC/DC duoc the hien trong LoanMCDCTest.

## OrderProcessor
Decision nodes: 8
CC = 9
Bao gom basis path chinh va 3 test bo sung cho MC/DC nhom coupon.
