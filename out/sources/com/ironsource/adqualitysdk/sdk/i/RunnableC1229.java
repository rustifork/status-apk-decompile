package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﮃ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC1229 implements Runnable {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1202 f3744;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ int f3745;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ long f3746;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ boolean f3747;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f3748;

    public RunnableC1229(C1202 c1202, JSONObject jSONObject, boolean z, long j, int i) {
        this.f3744 = c1202;
        this.f3748 = jSONObject;
        this.f3747 = z;
        this.f3746 = j;
        this.f3745 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C1202 c1202 = this.f3744;
        JSONObject jSONObject = this.f3748;
        boolean z2 = this.f3747;
        long j = this.f3746;
        int i = this.f3745;
        c1202.getClass();
        C1341 c1341M11361 = C1341.m11361();
        synchronized (c1341M11361) {
            z = c1341M11361.f4054;
        }
        if (z) {
            return;
        }
        try {
            if (c1202.f3669 > 0 && j > 0) {
                jSONObject.put(StringFog.decrypt("xnJP\n", "rxY7HKEQmfM=\n"), j - c1202.f3669);
            }
            if (c1202.f3668 > 0 && i > 0) {
                jSONObject.put(StringFog.decrypt("EXxYaw==\n", "eBE1Dx7P/4w=\n"), i - c1202.f3668);
            }
            jSONObject.put(StringFog.decrypt("0/4N0n4=\n", "tZF/sRuV4eQ=\n"), z2);
        } catch (Exception e) {
            String str = C1202.f3662;
            AbstractC0522.m10910(str, str, StringFog.decrypt("0Vn93MYjlQT9R+va2mTXBeR05t3dd6gS+0b/39F3klHkSvbf22KT\n", "lCuPs7QD93E=\n"), e, null, false);
        }
        c1202.f3675.f1370.f1253.f1455.f1233.f4045.m11141(StringFog.decrypt("HgAjXmxoa+EJHxFHbmRr2w==\n", "anB8NwIBH74=\n"), jSONObject);
    }
}
