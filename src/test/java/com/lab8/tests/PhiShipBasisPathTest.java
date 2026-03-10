package com.lab8.tests;

import com.lab8.logic.PhiShip;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PhiShipBasisPathTest {
    @Test(description = "Path 1: Trong luong khong hop le")
    public void testPath1_InvalidWeight() {
        Assert.assertThrows(IllegalArgumentException.class,
                () -> PhiShip.tinhPhiShip(-1, "noi_thanh", false));
    }

    @Test(description = "Path 2: Noi thanh, <= 5kg, khong member")
    public void testPath2_NoiThanhNheKhongMember() {
        Assert.assertEquals(PhiShip.tinhPhiShip(3, "noi_thanh", false), 15000.0, 0.01, "Phi noi thanh <=5kg sai!");
    }

    @Test(description = "Path 3: Noi thanh, > 5kg, member")
    public void testPath3_NoiThanhNangMember() {
        Assert.assertEquals(PhiShip.tinhPhiShip(7, "noi_thanh", true), 17100.0, 0.01, "Phi noi thanh >5kg member sai!");
    }

    @Test(description = "Path 4: Ngoai thanh, <= 3kg, khong member")
    public void testPath4_NgoaiThanhNheKhongMember() {
        Assert.assertEquals(PhiShip.tinhPhiShip(3, "ngoai_thanh", false), 25000.0, 0.01, "Phi ngoai thanh <=3kg sai!");
    }

    @Test(description = "Path 5: Ngoai thanh, > 3kg, member")
    public void testPath5_NgoaiThanhNangMember() {
        Assert.assertEquals(PhiShip.tinhPhiShip(5, "ngoai_thanh", true), 27900.0, 0.01, "Phi ngoai thanh >3kg member sai!");
    }

    @Test(description = "Path 6: Tinh khac, <= 2kg, khong member")
    public void testPath6_TinhKhacNheKhongMember() {
        Assert.assertEquals(PhiShip.tinhPhiShip(2, "mien_nui", false), 50000.0, 0.01, "Phi tinh khac <=2kg sai!");
    }

    @Test(description = "Path 7: Tinh khac, > 2kg, member")
    public void testPath7_TinhKhacNangMember() {
        Assert.assertEquals(PhiShip.tinhPhiShip(4, "mien_nui", true), 54000.0, 0.01, "Phi tinh khac >2kg member sai!");
    }
}
