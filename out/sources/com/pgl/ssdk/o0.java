package com.pgl.ssdk;

import android.content.Context;

/* JADX INFO: loaded from: classes14.dex */
public class o0 extends l0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Context f9883n;
    private final int o;

    public o0(Context context, int i) {
        super(context);
        this.f9883n = context;
        this.o = i;
    }

    @Override // com.pgl.ssdk.l0
    public String a() {
        int i = this.o;
        if (i == 222) {
            return "/ssdk/v2/r?os=0&ver=7.2.0.0.overseas-rc.6&mode=1&app_ver=" + b0.h(this.f9883n) + "&region=" + d0.a() + "&did=" + com.pgl.ssdk.ces.b.d() + "&aid=" + com.pgl.ssdk.ces.b.c();
        }
        if (i == 301) {
            return "/ssdk/sd/token?os=android&app_id=" + com.pgl.ssdk.ces.b.c() + "&did=" + com.pgl.ssdk.ces.b.d() + "&app_ver=" + b0.h(this.f9883n) + "&platform=android&ver=7.2.0.0.overseas-rc.6&mode=1";
        }
        return null;
    }

    @Override // com.pgl.ssdk.l0
    public void a(int i, byte[] bArr) {
        try {
            if (i == 200) {
                int i2 = this.o;
                if (i2 == 222) {
                    ((Integer) com.pgl.ssdk.ces.a.meta(223, null, bArr)).intValue();
                    return;
                }
                if (i2 == 301) {
                    Object objA = e1.a(bArr);
                    t0.b("write token result = ".concat(String.valueOf(objA)));
                    if ((objA instanceof Integer) && ((Integer) objA).intValue() == 0) {
                        t0.b("write token succ");
                        e1.f9870a = 200;
                        return;
                    } else {
                        if (objA instanceof String) {
                            e1.c = (String) objA;
                            e1.f9870a = 200;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            m0.b(this.f9883n);
        } catch (Throwable unused) {
        }
    }
}
