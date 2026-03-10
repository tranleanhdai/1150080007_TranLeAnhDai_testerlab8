package com.lab8.tests;

import com.lab8.logic.PhoneValidator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PhoneValidatorTest {
    @Test(description = "Basis path: null")
    public void testNullPhone() {
        Assert.assertFalse(PhoneValidator.isValid(null), "So dien thoai null phai khong hop le!");
    }

    @Test(description = "Basis path: rong")
    public void testEmptyPhone() {
        Assert.assertFalse(PhoneValidator.isValid("   "), "So dien thoai rong phai khong hop le!");
    }

    @Test(description = "Basis path: ky tu khong hop le")
    public void testInvalidCharacters() {
        Assert.assertFalse(PhoneValidator.isValid("03A1234567"), "So dien thoai co ky tu chu phai khong hop le!");
    }

    @Test(description = "Basis path: khong bat dau bang 0 hoac +84")
    public void testWrongPrefix() {
        Assert.assertFalse(PhoneValidator.isValid("1234567890"), "So dien thoai sai dau so phai khong hop le!");
    }

    @Test(description = "Basis path: do dai khong du")
    public void testWrongLength() {
        Assert.assertFalse(PhoneValidator.isValid("091234567"), "So dien thoai sai do dai phai khong hop le!");
    }

    @Test(description = "Basis path: dau so khong nam trong danh sach hop le")
    public void testInvalidCarrierPrefix() {
        Assert.assertFalse(PhoneValidator.isValid("0212345678"), "So dien thoai dau so 02 khong hop le!");
    }

    @Test(description = "Valid: bat dau bang 03")
    public void testValid03Phone() {
        Assert.assertTrue(PhoneValidator.isValid("0391234567"), "So dien thoai 03 hop le nhung bi reject!");
    }

    @Test(description = "Valid: bat dau bang +84 va co space")
    public void testValid84PhoneWithSpaces() {
        Assert.assertTrue(PhoneValidator.isValid("+84 912 345 678"), "So dien thoai +84 hop le nhung bi reject!");
    }
}
