package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class Zd extends FunctionReferenceImpl implements Function2 {
    public Zd(C4356be c4356be) {
        super(2, c4356be, C4356be.class, "transitionToFetchedState", "transitionToFetchedState(Lcom/inmobi/media/ads/context/AdComponent;Lcom/inmobi/media/ads/network/inmobiJson/model/InMobiJsonResponse;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C4987y p0 = (C4987y) obj;
        InMobiJsonResponse p1 = (InMobiJsonResponse) obj2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        C4356be c4356be = (C4356be) this.receiver;
        Z9 z9 = c4356be.e;
        if (z9 != null) {
            z9.a("AUM-NativeFetchingState", "transitionToFetchedState");
        }
        c4356be.r.a(new Yd(p0, p1, c4356be.p, c4356be.q, c4356be.r), c4356be);
        return Unit.INSTANCE;
    }
}
