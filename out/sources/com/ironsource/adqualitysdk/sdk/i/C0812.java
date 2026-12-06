package com.ironsource.adqualitysdk.sdk.i;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᐴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0812 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ AbstractRunnableC1109 f2189;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f2190;

    public C0812(AtomicBoolean atomicBoolean, AbstractRunnableC1109 abstractRunnableC1109) {
        this.f2190 = atomicBoolean;
        this.f2189 = abstractRunnableC1109;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        if (this.f2190.compareAndSet(false, true)) {
            this.f2189.run();
        }
    }
}
