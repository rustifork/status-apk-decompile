package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC5014z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4987y f6852a;

    public AbstractC5014z(C4987y adComponent) {
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        this.f6852a = adComponent;
    }

    public final CoroutineScope k() {
        return this.f6852a.f6827a.e;
    }

    public final Y9 l() {
        return this.f6852a.f6827a.c;
    }
}
