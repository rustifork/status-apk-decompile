package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4987y implements InterfaceC4380c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4768q1 f6827a;
    public final H b;

    public C4987y(C4768q1 adManagerComponent, H adContext) {
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(adContext, "adContext");
        this.f6827a = adManagerComponent;
        this.b = adContext;
    }

    @Override // com.inmobi.media.InterfaceC4380c9
    public final CoroutineScope a() {
        return this.f6827a.e;
    }

    @Override // com.inmobi.media.InterfaceC4380c9
    public final C4682n0 b() {
        return this.f6827a.f;
    }

    @Override // com.inmobi.media.InterfaceC4380c9
    public final Y9 c() {
        return this.f6827a.c;
    }
}
