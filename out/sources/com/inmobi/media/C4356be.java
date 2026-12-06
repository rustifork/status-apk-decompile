package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdResponse;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4356be extends AbstractC4830s7 {
    public final C4768q1 o;
    public final AbstractC4880u1 p;
    public final Hd q;
    public final Ad r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4356be(C4768q1 adManagerComponent, AbstractC4880u1 adUnitTimeout, Ad stateMachine, Hd nativeCallback) {
        super(adManagerComponent, adUnitTimeout, stateMachine, nativeCallback);
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(adUnitTimeout, "adUnitTimeout");
        Intrinsics.checkNotNullParameter(nativeCallback, "nativeCallback");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.o = adManagerComponent;
        this.p = adUnitTimeout;
        this.q = nativeCallback;
        this.r = stateMachine;
    }

    @Override // com.inmobi.media.AbstractC4830s7
    public final void a(AdResponse obj) {
        Intrinsics.checkNotNullParameter(obj, "adResponse");
        Z9 z9 = this.e;
        if (z9 != null) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            z9.a("AUM-NativeFetchingState", "onAdResponseParseSuccess " + AbstractC4635lb.a(obj, AdResponse.class));
        }
        U0.a(this.o, obj, new Zd(this), new C4328ae(this));
    }
}
