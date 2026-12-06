package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ঌ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0717 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f1871;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1128 f1872;

    public C0717(C0617 c0617, C1128 c1128) {
        this.f1871 = c0617;
        this.f1872 = c1128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0617 c0617 = this.f1871;
        C1128 c1128 = this.f1872;
        synchronized (c0617) {
            if (c0617.f1578.get()) {
                AbstractC5073n.m10819(new C0714(c1128));
            } else {
                ((ArrayList) c0617.m10956()).add(c1128);
            }
        }
    }
}
