package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4851t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4851t0 f6719a = new C4851t0();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Mf mf, ContinuationImpl continuationImpl) {
        C4795r0 c4795r0;
        if (continuationImpl instanceof C4795r0) {
            c4795r0 = (C4795r0) continuationImpl;
            int i = c4795r0.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4795r0.c = i - Integer.MIN_VALUE;
            } else {
                c4795r0 = new C4795r0(this, continuationImpl);
            }
        }
        Object objB = c4795r0.f6671a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4795r0.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            c4795r0.c = 1;
            objB = b(mf, c4795r0);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        Of of = (Of) objB;
        if (of.c() == 204) {
            throw new Z(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL), new C5008yk((short) 2286));
        }
        int iC = of.c();
        C5022z6 c5022z6 = B6.b;
        if (iC == 176) {
            throw new Z(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), new C4602k7((short) 2369));
        }
        if (of.c() == 200) {
            return of;
        }
        int iC2 = of.c();
        throw new Z(new InMobiAdRequestStatus(iC2 != 192 ? iC2 != 0 ? (iC2 == 504 || iC2 == 176) ? InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT : (400 > iC2 || iC2 >= 500) ? (500 > iC2 || iC2 > 599) ? InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR : InMobiAdRequestStatus.StatusCode.SERVER_ERROR : InMobiAdRequestStatus.StatusCode.REQUEST_INVALID : InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE : InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), new C4631l7(of.c()));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Mf mf, ContinuationImpl continuationImpl) {
        C4823s0 c4823s0;
        if (continuationImpl instanceof C4823s0) {
            c4823s0 = (C4823s0) continuationImpl;
            int i = c4823s0.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4823s0.c = i - Integer.MIN_VALUE;
            } else {
                c4823s0 = new C4823s0(this, continuationImpl);
            }
        }
        Object obj = c4823s0.f6697a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4823s0.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C4493ga c4493ga = (C4493ga) If.f5941a.getValue();
            c4823s0.c = 1;
            Object objA = c4493ga.f6446a.a(mf, c4823s0);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        } catch (CancellationException unused) {
            throw new Z(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C4602k7((short) 2206));
        }
    }
}
