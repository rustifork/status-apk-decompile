package com.bytedance.sdk.component.utils;

/* JADX INFO: loaded from: classes9.dex */
public class ea {
    private static String EO = "";
    private static boolean IlO = false;
    private static int MY = 4;

    public static void IlO(String str) {
        EO = str;
    }

    public static void IlO(int i) {
        MY = i;
    }

    public static boolean IlO() {
        return MY <= 3;
    }

    public static void MY() {
        IlO = true;
        IlO(3);
    }

    public static void EO() {
        IlO = false;
        IlO(7);
    }

    public static boolean tV() {
        return IlO;
    }
}
