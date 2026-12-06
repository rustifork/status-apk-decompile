package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ṯ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1072 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1070 f3170;

    public C1072(C1070 c1070) {
        this.f3170 = c1070;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0962 c0962 = this.f3170.f3167;
        String str = C0962.f2643;
        c0962.m11144(false);
        C1179 c1179 = this.f3170.f3168;
        if (c1179 != null) {
            try {
                c1179.mo10758();
            } catch (Exception e) {
                AbstractC1303.m11319(StringFog.decrypt("YzMam7TR7wJR\n", "Il17982lhmE=\n"), StringFog.decrypt("rEcVBwby1MjJRgIGEJfLw4dBXUgbvP7JhEULDQC70sg=\n", "6TVnaHTSvaY=\n"), e, false, false, true);
            }
        }
    }
}
