package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.צּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1206 extends ThreadPoolExecutor implements InterfaceC0685 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1181 f3687;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0765 f3688;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1206(C1181 c1181, ThreadPoolExecutor threadPoolExecutor, C0765 c0765) {
        this.f3687 = c1181;
        int corePoolSize = threadPoolExecutor.getCorePoolSize();
        int maximumPoolSize = threadPoolExecutor.getMaximumPoolSize();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        super(corePoolSize, maximumPoolSize, threadPoolExecutor.getKeepAliveTime(timeUnit), timeUnit, threadPoolExecutor.getQueue());
        this.f3688 = c0765;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f3687.m10932(this, this.f3688, StringFog.decrypt("wJ0TkzSBilD7rQWOI5SWR/HxM5M0gYpQ8Q==\n", "lN9W61Hi/yQ=\n"), runnable);
        super.execute(runnable);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0685
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10773() {
        return this;
    }
}
