package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.לּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1202 {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f3662 = StringFog.decrypt("vrQTdRukoD6bvw5kDLmsLZy/CA==\n", "99p6AVjLzU4=\n");

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public boolean f3663;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public int f3664;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public boolean f3665;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public int f3666;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public long f3667;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public volatile int f3668;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public volatile long f3669;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public boolean f3670;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public boolean f3671;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public boolean f3672;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public Handler f3673 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0532 f3674;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0543 f3675;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0562 f3676;

    public C1202(C0562 c0562, C0543 c0543, C0532 c0532) {
        this.f3676 = c0562;
        this.f3675 = c0543;
        this.f3674 = c0532;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11284(boolean z) {
        boolean z2;
        if (this.f3671 || this.f3673 == null) {
            return;
        }
        C1341 c1341M11361 = C1341.m11361();
        synchronized (c1341M11361) {
            z2 = c1341M11361.f4054;
        }
        if (z2) {
            return;
        }
        this.f3671 = true;
        Handler handler = this.f3673;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        C0530 c0530 = this.f3676.f1405;
        c0530.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(StringFog.decrypt("siA/Hw==\n", "xFNRbN7Jybg=\n"), c0530.m10926());
        } catch (Exception unused) {
        }
        AbstractC5073n.m10819(new C0534(new RunnableC1229(this, jSONObject, z, this.f3667, this.f3666)));
    }
}
