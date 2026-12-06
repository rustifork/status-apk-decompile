package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5075o implements InterfaceC1278 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C5077p f511;

    public C5075o(C5077p c5077p) {
        this.f511 = c5077p;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1278
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10832() {
        JSONObject jSONObject;
        C0941 c0941 = ((C1095) AbstractC1094.m11178()).f3220;
        synchronized (c0941) {
            jSONObject = c0941.f2635;
        }
        long jOptLong = jSONObject.optLong(C0941.f2595, 0L);
        if (jOptLong == 0) {
            this.f511.f520 = Boolean.FALSE;
            jOptLong = c0941.m11109();
            AbstractC1303.m11318(StringFog.decrypt("G7+K/vhnQkw/hZ716HtRTiG/nf75\n", "T9bnm4sTIyE=\n"), StringFog.decrypt("k0syG81wfo32XiUAyzl5hPZKJQbJNWXDolAtEcwkdo6m\n", "1jlAdL9QF+M=\n"), (Throwable) null, false);
        } else {
            this.f511.f520 = Boolean.TRUE;
        }
        this.f511.f519 = c0941.m11108();
        this.f511.f518 = c0941.m11109();
        C5077p c5077p = this.f511;
        c5077p.f517 = jOptLong - c5077p.f519;
        c5077p.f516 = jOptLong - c5077p.f518;
    }
}
