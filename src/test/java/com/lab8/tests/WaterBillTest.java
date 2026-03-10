package com.lab8.tests;

import com.lab8.logic.WaterBill;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WaterBillTest {
    @Test(description = "N1 true - so m3 <= 0")
    public void testZeroUsage() {
        Assert.assertEquals(WaterBill.tinhTienNuoc(0, "dan_cu"), 0.0, 0.01, "Tien nuoc khi so m3 <= 0 phai bang 0!");
    }

    @Test(description = "N2 true - ho ngheo")
    public void testHoNgheo() {
        Assert.assertEquals(WaterBill.tinhTienNuoc(5, "ho_ngheo"), 25000.0, 0.01, "Tien nuoc ho ngheo tinh sai!");
    }

    @Test(description = "N4 true - dan cu <= 10")
    public void testDanCuTier1() {
        Assert.assertEquals(WaterBill.tinhTienNuoc(10, "dan_cu"), 75000.0, 0.01, "Tien nuoc dan cu bac 1 tinh sai!");
    }

    @Test(description = "N5 true - dan cu <= 20")
    public void testDanCuTier2() {
        Assert.assertEquals(WaterBill.tinhTienNuoc(15, "dan_cu"), 148500.0, 0.01, "Tien nuoc dan cu bac 2 tinh sai!");
    }

    @Test(description = "N5 false - dan cu > 20")
    public void testDanCuTier3() {
        Assert.assertEquals(WaterBill.tinhTienNuoc(25, "dan_cu"), 285000.0, 0.01, "Tien nuoc dan cu bac 3 tinh sai!");
    }

    @Test(description = "Else - kinh doanh")
    public void testKinhDoanh() {
        Assert.assertEquals(WaterBill.tinhTienNuoc(4, "kinh_doanh"), 88000.0, 0.01, "Tien nuoc kinh doanh tinh sai!");
    }
}
