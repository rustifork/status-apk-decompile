package com.amazon.a.b;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: NotifyDeveloperOfDRMSuccessTask.java */
/* JADX INFO: loaded from: classes7.dex */
public class i implements com.amazon.a.a.n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f4393a = new com.amazon.a.a.o.c("DRMSuccessTask");
    private static final String b = "com.amazon.drm.AmazonLicenseVerificationCallback";
    private static final String c = "onDRMSuccess";

    @Override // com.amazon.a.a.n.a
    public void a() {
        Method methodA;
        Class<?> clsA = com.amazon.a.a.o.d.a(b);
        if (clsA == null || (methodA = a(clsA, c)) == null) {
            return;
        }
        if (com.amazon.a.a.o.c.f4370a) {
            f4393a.a("Invoking callback: " + methodA.getName());
        }
        try {
            methodA.invoke(null, new Object[0]);
            if (com.amazon.a.a.o.c.f4370a) {
                f4393a.a("Callback invoked.");
            }
        } catch (Exception unused) {
        }
    }

    private static Method a(Class<?> cls, String str) {
        com.amazon.a.a.o.a.a.a((Object) cls, "Class<?> target");
        com.amazon.a.a.o.a.a.a((Object) str, "String methodName");
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, new Class[0]);
            if (declaredMethod == null) {
                if (com.amazon.a.a.o.c.f4370a) {
                    f4393a.a("No exception thrown, but method '" + str + "' was not found, this should not happen. ");
                }
                return null;
            }
            declaredMethod.setAccessible(true);
            if (!com.amazon.a.a.o.d.c(declaredMethod)) {
                if (com.amazon.a.a.o.c.f4370a) {
                    f4393a.a("Callback " + str + " isn't static, ignoring...");
                }
                return null;
            }
            if (!com.amazon.a.a.o.d.b(declaredMethod)) {
                if (com.amazon.a.a.o.c.f4370a) {
                    f4393a.a("Callback " + str + " returns a value, ignoring...");
                }
                return null;
            }
            if (!com.amazon.a.a.o.d.a(declaredMethod)) {
                return declaredMethod;
            }
            if (com.amazon.a.a.o.c.f4370a) {
                f4393a.a("Callback " + str + " takes parameters, ignoring...");
            }
            return null;
        } catch (NoSuchMethodException unused) {
            if (com.amazon.a.a.o.c.f4370a) {
                f4393a.a("Did not find method " + str);
            }
            return null;
        }
    }
}
