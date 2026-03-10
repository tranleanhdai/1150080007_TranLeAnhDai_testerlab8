package com.lab8.tests;

import com.lab8.logic.TriangleClassifier;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TriangleTest {
    @Test(description = "Statement/Branch - tam giac khong hop le")
    public void testInvalidTriangle() {
        Assert.assertEquals(TriangleClassifier.classifyTriangle(0, 3, 4), "Khong hop le", "Phan loai tam giac khong hop le sai!");
    }

    @Test(description = "Statement/Branch - khong phai tam giac")
    public void testNotTriangle() {
        Assert.assertEquals(TriangleClassifier.classifyTriangle(1, 2, 10), "Khong tam giac", "Phan loai khong tam giac sai!");
    }

    @Test(description = "Statement/Branch - tam giac deu")
    public void testEquilateral() {
        Assert.assertEquals(TriangleClassifier.classifyTriangle(3, 3, 3), "Deu", "Phan loai tam giac deu sai!");
    }

    @Test(description = "Statement/Branch - tam giac can")
    public void testIsosceles() {
        Assert.assertEquals(TriangleClassifier.classifyTriangle(3, 3, 4), "Can", "Phan loai tam giac can sai!");
    }

    @Test(description = "Statement/Branch - tam giac thuong")
    public void testScalene() {
        Assert.assertEquals(TriangleClassifier.classifyTriangle(3, 4, 5), "Thuong", "Phan loai tam giac thuong sai!");
    }
}
