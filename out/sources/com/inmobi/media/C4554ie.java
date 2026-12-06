package com.inmobi.media;

import android.os.SystemClock;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ie, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4554ie implements Ji {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4581je f6490a;

    public C4554ie(C4581je c4581je) {
        this.f6490a = c4581je;
    }

    @Override // com.inmobi.media.Ji
    public final boolean a() {
        long userTouchResetTime = this.f6490a.f6510a.b.f5902a.b.getRendering().getUserTouchResetTime();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f6490a.b;
        return j != 0 && jElapsedRealtime - j < userTouchResetTime;
    }

    @Override // com.inmobi.media.Ji
    public final boolean c() {
        return !this.f6490a.f6510a.b.f5902a.b.getRendering().getAutoRedirectionEnforcement() || a();
    }

    @Override // com.inmobi.media.Ji
    public final long getViewTouchTimestamp() {
        return this.f6490a.b;
    }

    @Override // com.inmobi.media.Ji
    public final void a(String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        Map mapA = AbstractC4929vm.a(this.f6490a.f6510a.e.f5823a);
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("BlockAutoRedirection", mapA, EnumC4704nm.f6602a);
    }
}
