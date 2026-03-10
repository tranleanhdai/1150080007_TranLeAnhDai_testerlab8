package com.lab8.tests;

import com.lab8.logic.LoanValidator;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoanMCDCTest {
    @DataProvider(name = "mcdcLoanData")
    public Object[][] mcdcLoanData() {
        return new Object[][]{
                {22, 10_000_000d, true, 650, true, "Baseline: A=T, B=T, C=T, D=F => duoc vay"},
                {21, 10_000_000d, true, 650, false, "MC/DC tuoi doc lap: A=F lam ket qua doi"},
                {22, 9_000_000d, true, 650, false, "MC/DC thu nhap doc lap: B=F lam ket qua doi"},
                {22, 10_000_000d, false, 700, true, "MC/DC tai san doc lap: C=F nhung D=T van duoc vay"},
                {22, 10_000_000d, false, 650, false, "MC/DC diem tin dung doc lap: D=F lam ket qua doi"}
        };
    }

    @Test(dataProvider = "mcdcLoanData", description = "MC/DC cho bai vay von")
    public void testLoanMcdc(int tuoi, double thuNhap, boolean coTaiSanBaoLanh, int diemTinDung,
                             boolean expected, String message) {
        boolean actual = LoanValidator.duDieuKienVay(tuoi, thuNhap, coTaiSanBaoLanh, diemTinDung);
        Assert.assertEquals(actual, expected, message);
    }
}
