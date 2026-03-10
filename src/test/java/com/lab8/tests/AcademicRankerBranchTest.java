package com.lab8.tests;

import com.lab8.logic.AcademicRanker;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AcademicRankerBranchTest {
    @Test(description = "N1 true - diem khong hop le")
    public void testInvalidScore() {
        Assert.assertEquals(AcademicRanker.xepLoai(-1, false), "Diem khong hop le", "Xep loai diem khong hop le sai!");
    }

    @Test(description = "N2 true - gioi")
    public void testGioi() {
        Assert.assertEquals(AcademicRanker.xepLoai(9.0, false), "Gioi", "Xep loai gioi sai!");
    }

    @Test(description = "N3 true - kha")
    public void testKha() {
        Assert.assertEquals(AcademicRanker.xepLoai(7.5, false), "Kha", "Xep loai kha sai!");
    }

    @Test(description = "N4 true - trung binh")
    public void testTrungBinh() {
        Assert.assertEquals(AcademicRanker.xepLoai(6.0, false), "Trung Binh", "Xep loai trung binh sai!");
    }

    @Test(description = "N5 true - thi lai")
    public void testThiLai() {
        Assert.assertEquals(AcademicRanker.xepLoai(4.0, true), "Thi lai", "Xep loai thi lai sai!");
    }

    @Test(description = "N5 false - hoc lai")
    public void testHocLai() {
        Assert.assertEquals(AcademicRanker.xepLoai(4.0, false), "Yeu - Hoc lai", "Xep loai hoc lai sai!");
    }
}
