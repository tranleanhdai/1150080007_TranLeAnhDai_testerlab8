package com.lab8.logic;

public final class TriangleClassifier {
    private TriangleClassifier() {
    }

    public static String classifyTriangle(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return "Khong hop le";
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Khong tam giac";
        }
        if (a == b && b == c) {
            return "Deu";
        }
        if (a == b || b == c || a == c) {
            return "Can";
        }
        return "Thuong";
    }
}
