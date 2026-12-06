package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4610ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6531a;
    public final H b;
    public final boolean c;
    public final Zb d;
    public final Dd e;
    public final InterfaceC4711o1 f;
    public final Y9 g;

    public C4610ke(Context context, H adContext, boolean z, Zb telemetryMetaData, Dd adTelemetryHelper, InterfaceC4711o1 adUnitCallback, Y9 y9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adContext, "adContext");
        Intrinsics.checkNotNullParameter(telemetryMetaData, "telemetryMetaData");
        Intrinsics.checkNotNullParameter(adTelemetryHelper, "adTelemetryHelper");
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f6531a = context;
        this.b = adContext;
        this.c = z;
        this.d = telemetryMetaData;
        this.e = adTelemetryHelper;
        this.f = adUnitCallback;
        this.g = y9;
    }
}
