package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｕ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1326 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1300 f4012;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ int f4013;

    public C1326(C1300 c1300, int i) {
        this.f4012 = c1300;
        this.f4013 = i;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        int iOptInt;
        JSONObject jSONObject;
        C0963 c0963 = this.f4012.f3973;
        if (this.f4013 >= c0963.f2661.m11138().m11111()) {
            iOptInt = 0;
        } else {
            C0962 c0962 = c0963.f2661;
            if (c0962.m11138() == null || ((C1095) AbstractC1094.m11178()).f3211) {
                iOptInt = 100;
            } else {
                C0941 c0941M11138 = c0962.m11138();
                synchronized (c0941M11138) {
                    jSONObject = c0941M11138.f2635;
                }
                iOptInt = jSONObject.optInt(StringFog.decrypt("KgpA\n", "T3k06N0Sseo=\n"), c0941M11138.f2598);
            }
        }
        C0962 c09622 = c0963.f2661;
        c09622.f2655.removeCallbacksAndMessages(null);
        c09622.f2655.postDelayed(new C1161(c09622), iOptInt);
    }
}
