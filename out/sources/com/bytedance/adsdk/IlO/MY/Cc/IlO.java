package com.bytedance.adsdk.IlO.MY.Cc;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public static boolean EO(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean IlO(char c) {
        return c == ' ';
    }

    public static boolean MY(char c) {
        if (c < 'A' || c > 'Z') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    public static boolean tV(char c) {
        return '+' == c || '-' == c || '*' == c || '/' == c || '%' == c || '=' == c || '>' == c || '<' == c || '!' == c || '&' == c || '|' == c || '?' == c || ':' == c;
    }
}
