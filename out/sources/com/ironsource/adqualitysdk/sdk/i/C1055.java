package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ḯ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1055 implements InvocationHandler {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f3114 = StringFog.decrypt("6ENFUFnpbi/uUlRwf+ttMe1HUn8=\n", "jyYxFDyKAV0=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0471 f3115;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object f3116;

    public C1055(Object obj, C0471 c0471) {
        this.f3116 = obj;
        this.f3115 = c0471;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name.hashCode() == 1622498214) {
            String str = f3114;
            if (name.equals(str)) {
                try {
                    String name2 = method.getName();
                    if (name2.hashCode() == 1622498214 && name2.equals(str)) {
                        return this.f3116;
                    }
                    return null;
                } catch (Throwable th) {
                    AbstractC1303.m11318(StringFog.decrypt("wlbjZhfu1Xn+Vw==\n", "kiSMHm67oRA=\n"), StringFog.decrypt("WDtlG8+nJC5rJnwRneYpEWgoex3J/m0teD1/G9mn\n", "HUkXdL2HTUA=\n") + method.getName(), th, true);
                    return null;
                }
            }
        }
        try {
            this.f3115.m10892(obj, method, objArr);
        } catch (Throwable th2) {
            String strDecrypt = StringFog.decrypt("LL4Bjn32Lq4Qvw==\n", "fMxu9gSjWsc=\n");
            StringBuilder sbAppend = new StringBuilder().append(StringFog.decrypt("J+OlgE6AT0cU/ryKHMxPWhb0uYpOmgY=\n", "YpHX7zygJik=\n"));
            Object obj2 = this.f3116;
            AbstractC1303.m11318(strDecrypt, sbAppend.append(obj2 != null ? obj2.toString() : StringFog.decrypt("rVc6cg==\n", "wyJWHtSY1vA=\n")).append(StringFog.decrypt("fZmoXrrum8g=\n", "XfTNKtKB//I=\n")).append(method.getName()).toString(), th2, true);
        }
        Object obj3 = this.f3116;
        if (obj3 != null) {
            return method.invoke(obj3, objArr);
        }
        if (!Object.class.equals(method.getDeclaringClass())) {
            return null;
        }
        if (objArr != null) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : objArr) {
                    if (Proxy.isProxyClass(obj4.getClass())) {
                        arrayList.add(Proxy.getInvocationHandler(obj4));
                    } else {
                        arrayList.add(obj4);
                    }
                }
                objArr = arrayList.toArray();
            } catch (Throwable th3) {
                AbstractC1303.m11318(StringFog.decrypt("dOZ4jGFkV+1I5w==\n", "JJQX9BgxI4Q=\n"), StringFog.decrypt("kLKmSWqLdUChtL1If4t7S6Ovt0dswn1L9aGmQWs=\n", "1cDUJhirEiU=\n"), th3, true);
            }
        }
        return method.invoke(this, objArr);
    }
}
