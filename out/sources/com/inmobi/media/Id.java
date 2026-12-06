package com.inmobi.media;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4987y f5939a;
    public final Lazy b;

    public Id(C4987y adComponent) {
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        this.f5939a = adComponent;
        this.b = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.Id$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Id.a(this.f$0);
            }
        });
    }

    public static final Dd a(Id id) {
        C4987y c4987y = id.f5939a;
        return new Dd(c4987y.b, c4987y.f6827a.d);
    }
}
