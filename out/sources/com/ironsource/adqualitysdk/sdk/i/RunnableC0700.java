package com.ironsource.adqualitysdk.sdk.i;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ܐ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC0700 implements Runnable {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ CountDownLatch f1842;

    public RunnableC0700(CountDownLatch countDownLatch) {
        this.f1842 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1842.countDown();
    }
}
