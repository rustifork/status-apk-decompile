package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class U5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V5 f6198a;

    public U5(V5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f6198a = listener;
    }

    public abstract void a();

    public abstract void b();
}
