package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʕ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0471 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f1020;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f1021;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ boolean f1022;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ String f1023;

    public C0471(C1336 c1336, String str, boolean z, C1212 c1212) {
        this.f1020 = c1336;
        this.f1023 = str;
        this.f1022 = z;
        this.f1021 = c1212;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10892(Object obj, Method method, Object[] objArr) {
        if (method != null) {
            try {
                String str = this.f1023 + StringFog.decrypt("oA==\n", "ji59rlQWbaA=\n") + method.getName();
                ArrayList arrayListM11344 = C1336.m11344(this.f1020, objArr != null ? Arrays.asList(objArr) : new ArrayList(), new Object[]{(InterfaceC0685) obj});
                ArrayList arrayList = new ArrayList();
                if (this.f1022) {
                    arrayList.add(arrayListM11344);
                    arrayListM11344 = arrayList;
                }
                C0765 c0765 = this.f1021.f3717;
                C1212.m11287(c0765.f2084, str, true, false, arrayListM11344);
                C1212 c1212 = c0765.f2084;
                C0803 c0803 = new C0803(c0765, str, false, arrayListM11344);
                c1212.getClass();
                try {
                    AbstractC5073n.m10819(c0803);
                } catch (Throwable unused) {
                }
                C1212 c12122 = c0765.f2084;
                C0803 c08032 = new C0803(c0765, str, true, arrayListM11344);
                c12122.getClass();
                try {
                    AbstractC5073n.m10817(new C0641(c08032));
                } catch (Throwable unused2) {
                }
            } catch (Throwable th) {
                AbstractC1303.m11318(this.f1021.m11290(), AbstractC1169.m11281("p4793UpIpbX1\n", "h+KUrj4ty9A=\n", new StringBuilder().append(StringFog.decrypt("Fax+Usqdv9QmsWdU1tr2\n", "UN4MPbi91ro=\n")).append(method.getName()).append(StringFog.decrypt("2JRiijeWuHiXlyc=\n", "+PkH/l/53Fg=\n")).append(this.f1023)), th, false);
            }
        }
    }
}
