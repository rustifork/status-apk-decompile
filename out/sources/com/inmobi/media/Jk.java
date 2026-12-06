package com.inmobi.media;

import android.location.LocationManager;
import com.google.android.gms.common.api.GoogleApiClient;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Jk extends SuspendLambda implements Function1 {
    public Jk(Continuation continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new Jk(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new Jk((Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Intrinsics.checkNotNullExpressionValue(Kk.b, "access$getTAG$p(...)");
        C5036zk.f6866a.getClass();
        C5036zk.e();
        C4666mc c4666mc = C4666mc.f6575a;
        if (C4666mc.d()) {
            LocationManager locationManager = C4666mc.b;
            if (locationManager != null) {
                locationManager.removeUpdates(c4666mc);
            }
            GoogleApiClient googleApiClient = C4666mc.d;
            if (googleApiClient != null) {
                googleApiClient.disconnect();
            }
        }
        C4666mc.d = null;
        return Unit.INSTANCE;
    }
}
