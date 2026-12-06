package com.inmobi.media;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4588jl extends Z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6515a;
    public final C4760pl b;

    public C4588jl(List imageAssets, C4760pl staticTelemetryHelper) {
        Intrinsics.checkNotNullParameter(imageAssets, "imageAssets");
        Intrinsics.checkNotNullParameter(staticTelemetryHelper, "staticTelemetryHelper");
        this.f6515a = imageAssets;
        this.b = staticTelemetryHelper;
    }
}
