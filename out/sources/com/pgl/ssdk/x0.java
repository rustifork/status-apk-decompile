package com.pgl.ssdk;

/* JADX INFO: loaded from: classes14.dex */
public class x0 {
    public static String a(String str) {
        try {
            return (String) Class.forName(com.amazon.a.a.o.b.at).getDeclaredMethod(com.amazon.a.a.o.b.au, String.class).invoke(null, str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
