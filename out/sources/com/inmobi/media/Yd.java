package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Yd extends AbstractC4746p7 {
    public final C4987y f;
    public final InMobiJsonResponse g;
    public final AbstractC4880u1 h;
    public final Hd i;
    public final Ad j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Yd(C4987y adComponent, InMobiJsonResponse inMobiJsonResponse, AbstractC4880u1 adUnitTimeout, Hd nativeCallback, Ad stateMachine) {
        super(adComponent, adUnitTimeout, nativeCallback, stateMachine);
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        Intrinsics.checkNotNullParameter(inMobiJsonResponse, "inMobiJsonResponse");
        Intrinsics.checkNotNullParameter(adUnitTimeout, "adUnitTimeout");
        Intrinsics.checkNotNullParameter(nativeCallback, "nativeCallback");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.f = adComponent;
        this.g = inMobiJsonResponse;
        this.h = adUnitTimeout;
        this.i = nativeCallback;
        this.j = stateMachine;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeFetchedState", "Initialize Called - ad fetched successfully");
        }
        Y9 y9L2 = l();
        if (y9L2 != null) {
            ((Z9) y9L2).a("AUM-FetchedState", "Initialize Called");
        }
        this.c.getClass();
        C4987y c4987y = this.f6852a;
        C4682n0 c4682n0 = c4987y.f6827a.f;
        H adContext = c4987y.b;
        c4682n0.getClass();
        Intrinsics.checkNotNullParameter(adContext, "adContext");
        BuildersKt__Builders_commonKt.launch$default(c4682n0.f6585a, null, null, new C4567j0(adContext, c4682n0, null), 3, null);
        AbstractC4772q5.a(k(), new C4718o7(this, null));
    }
}
