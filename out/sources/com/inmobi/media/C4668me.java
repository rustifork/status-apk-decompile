package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: renamed from: com.inmobi.media.me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class C4668me extends FunctionReferenceImpl implements Function1 {
    public C4668me(C4696ne c4696ne) {
        super(1, c4696ne, C4696ne.class, "transitionToFetchFailedState", "transitionToFetchFailedState(S)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        C4696ne c4696ne = (C4696ne) this.receiver;
        c4696ne.getClass();
        c4696ne.a(MapsKt.mutableMapOf(TuplesKt.to("errorCode", Short.valueOf(sShortValue))), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        return Unit.INSTANCE;
    }
}
