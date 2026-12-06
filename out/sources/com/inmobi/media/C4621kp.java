package com.inmobi.media;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.kp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4621kp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6538a;
    public final I5 b;
    public final Wp c;
    public final Lazy d;

    public C4621kp(CoroutineScope coroutineScope, I5 trackingView, Wp config) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(trackingView, "trackingView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f6538a = coroutineScope;
        this.b = trackingView;
        this.c = config;
        this.d = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.kp$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4621kp.a(this.f$0);
            }
        });
    }

    public static final Oh a(C4621kp c4621kp) {
        Wp wp = c4621kp.c;
        return new Oh(c4621kp.f6538a, new Qh(c4621kp.c.b), new Yp(new Xp(wp.f6256a, wp.c), new Mk(c4621kp.b, CollectionsKt.emptyList())));
    }
}
