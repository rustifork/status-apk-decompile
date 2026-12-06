package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Ed {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4987y f5846a;
    public final InMobiJsonResponse b;
    public final Ad c;
    public final Id d;
    public C4984xn e;
    public final Lazy f;
    public final Lazy g;

    public Ed(C4987y adComponent, InMobiJsonResponse inMobiJsonResponse, Ad adUnitCallback) {
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        Intrinsics.checkNotNullParameter(inMobiJsonResponse, "inMobiJsonResponse");
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f5846a = adComponent;
        this.b = inMobiJsonResponse;
        this.c = adUnitCallback;
        this.d = new Id(adComponent);
        this.f = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.Ed$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Ed.b(this.f$0);
            }
        });
        this.g = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.Ed$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Ed.a(this.f$0);
            }
        });
    }

    public static final C4637ld a(Ed ed) {
        C4768q1 c4768q1 = ed.d.f5939a.f6827a;
        return new C4637ld(c4768q1.b, c4768q1.e, c4768q1.c);
    }

    public static final Dd b(Ed ed) {
        return (Dd) ed.d.b.getValue();
    }
}
