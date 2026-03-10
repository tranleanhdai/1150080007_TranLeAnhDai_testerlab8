package com.lab8.tests;

import com.lab8.logic.OrderProcessor;
import com.lab8.model.Item;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class OrderProcessorTest {
    private final OrderProcessor orderProcessor = new OrderProcessor();

    private List<Item> items(double... prices) {
        Item[] result = new Item[prices.length];
        for (int i = 0; i < prices.length; i++) {
            result[i] = new Item("SP-" + (i + 1), prices[i]);
        }
        return Arrays.asList(result);
    }

    @Test(description = "Basis path 1: Gio hang trong")
    public void testPath1_EmptyCart() {
        Assert.assertThrows(IllegalArgumentException.class,
                () -> orderProcessor.calculateTotal(Collections.emptyList(), null, "SILVER", "COD"));
    }

    @Test(description = "Basis path 2: Khong coupon, khong member, ship COD")
    public void testPath2_NoCouponNoMemberShipCod() {
        double actual = orderProcessor.calculateTotal(items(100_000, 200_000), null, "SILVER", "COD");
        Assert.assertEquals(actual, 320_000.0, 0.01, "Tong tien khong coupon, COD tinh sai!");
    }

    @Test(description = "Basis path 3: Khong coupon, GOLD, ship online")
    public void testPath3_NoCouponGoldOnline() {
        double actual = orderProcessor.calculateTotal(items(100_000, 200_000), null, "GOLD", "BANKING");
        Assert.assertEquals(actual, 315_000.0, 0.01, "Tong tien GOLD online tinh sai!");
    }

    @Test(description = "Basis path 4: SALE10, PLATINUM, duoc free ship")
    public void testPath4_Sale10PlatinumFreeShip() {
        double actual = orderProcessor.calculateTotal(items(400_000, 200_000), "SALE10", "PLATINUM", "BANKING");
        Assert.assertEquals(actual, 486_000.0, 0.01, "Tong tien SALE10 + PLATINUM tinh sai!");
    }

    @Test(description = "Basis path 5: SALE20, khong member, COD")
    public void testPath5_Sale20NoMemberCod() {
        double actual = orderProcessor.calculateTotal(items(200_000, 200_000), "SALE20", "SILVER", "COD");
        Assert.assertEquals(actual, 340_000.0, 0.01, "Tong tien SALE20 COD tinh sai!");
    }

    @Test(description = "Basis path 6: Coupon khong hop le")
    public void testPath6_InvalidCoupon() {
        Assert.assertThrows(IllegalArgumentException.class,
                () -> orderProcessor.calculateTotal(items(100_000), "BAD", "SILVER", "COD"));
    }

    @Test(description = "MC/DC D2 true, D3 true")
    public void testCouponMcdc_D2T_D3T() {
        double actual = orderProcessor.calculateTotal(items(100_000), "SALE10", "SILVER", "COD");
        Assert.assertEquals(actual, 110_000.0, 0.01, "MC/DC case SALE10 tinh sai!");
    }

    @Test(description = "MC/DC D2 true, D3 false, D4 true")
    public void testCouponMcdc_D2T_D3F_D4T() {
        double actual = orderProcessor.calculateTotal(items(100_000), "SALE20", "SILVER", "COD");
        Assert.assertEquals(actual, 100_000.0, 0.01, "MC/DC case SALE20 tinh sai!");
    }

    @Test(description = "MC/DC D2 false do coupon null")
    public void testCouponMcdc_D2False_NullCoupon() {
        double actual = orderProcessor.calculateTotal(items(100_000), null, "SILVER", "COD");
        Assert.assertEquals(actual, 120_000.0, 0.01, "MC/DC case coupon null tinh sai!");
    }
}
