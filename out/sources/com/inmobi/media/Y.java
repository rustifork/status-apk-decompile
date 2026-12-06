package com.inmobi.media;

import android.os.SystemClock;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4399d0 f6279a;
    public final C4682n0 b;

    public Y(C4399d0 adLifecycleData, C4682n0 adManagerTelemetryHelper) {
        Intrinsics.checkNotNullParameter(adLifecycleData, "adLifecycleData");
        Intrinsics.checkNotNullParameter(adManagerTelemetryHelper, "adManagerTelemetryHelper");
        this.f6279a = adLifecycleData;
        this.b = adManagerTelemetryHelper;
    }

    public final void a(X adFetchEvent) {
        Intrinsics.checkNotNullParameter(adFetchEvent, "adFetchEvent");
        if (adFetchEvent instanceof C4495gc) {
            C4399d0 c4399d0 = this.f6279a;
            c4399d0.getClass();
            c4399d0.b = SystemClock.elapsedRealtime();
        } else if (adFetchEvent instanceof Mg) {
            C4399d0 c4399d02 = this.f6279a;
            c4399d02.getClass();
            c4399d02.f = SystemClock.elapsedRealtime();
        } else {
            if (!(adFetchEvent instanceof C4981xk)) {
                throw new NoWhenBranchMatchedException();
            }
            C4682n0 c4682n0 = this.b;
            Map payload = ((C4981xk) adFetchEvent).f6820a;
            c4682n0.getClass();
            Intrinsics.checkNotNullParameter(payload, "payload");
            BuildersKt__Builders_commonKt.launch$default(c4682n0.f6585a, null, null, new C4624l0(c4682n0, payload, null), 3, null);
        }
    }
}
