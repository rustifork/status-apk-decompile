package com.inmobi.media;

import com.inmobi.media.core.config.models.CrashConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4587jk f5820a;
    public final C4587jk b;
    public final C4587jk c;
    public final C4587jk d;

    public Da(CrashConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f5820a = new C4587jk(config.getCrashConfig().getSamplingPercent());
        this.b = new C4587jk(config.getCatchConfig().getSamplingPercent());
        this.c = new C4587jk(config.getAnr().getWatchdog().getSamplingPercent());
        this.d = new C4587jk(config.getAnr().getAppExitReason().getSamplingPercent());
    }
}
