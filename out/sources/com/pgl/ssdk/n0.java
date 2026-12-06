package com.pgl.ssdk;

import android.content.Context;

/* JADX INFO: loaded from: classes14.dex */
public class n0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f9881a;
    private int b;
    private Object[] c;

    public n0(Context context, int i, Object[] objArr) {
        this.f9881a = context;
        this.b = i;
        this.c = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.b == 222) {
                j0.a(this.f9881a).a();
            }
            byte[] bArr = (byte[]) com.pgl.ssdk.ces.a.meta(this.b, this.f9881a, this.c);
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            new o0(this.f9881a, this.b).a(1, 2, bArr);
        } catch (Throwable unused) {
        }
    }
}
