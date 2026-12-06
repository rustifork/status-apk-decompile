package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4682n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6585a;
    public final C4796r1 b;
    public final C4399d0 c;

    public C4682n0(CoroutineScope coroutineScope, C4796r1 adManagerContext, C4399d0 adLifecycleData) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(adManagerContext, "adManagerContext");
        Intrinsics.checkNotNullParameter(adLifecycleData, "adLifecycleData");
        this.f6585a = coroutineScope;
        this.b = adManagerContext;
        this.c = adLifecycleData;
    }
}
