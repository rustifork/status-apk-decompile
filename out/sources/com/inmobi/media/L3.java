package com.inmobi.media;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class L3 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C4826s3 c4826s3, ContinuationImpl continuationImpl) {
        K3 k3;
        String str;
        Exception e;
        C4826s3 c4826s32 = c4826s3;
        if (continuationImpl instanceof K3) {
            k3 = (K3) continuationImpl;
            int i = k3.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                k3.d = i - Integer.MIN_VALUE;
            } else {
                k3 = new K3(this, continuationImpl);
            }
        }
        Object objA = k3.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = k3.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            X3 x3 = X3.f6258a;
            Intrinsics.checkNotNullExpressionValue("X3", "access$getTAG$p(...)");
            String str2 = "ping - " + c4826s32.f6700a;
            X3 x32 = X3.f6258a;
            str = "access$getTAG$p(...)";
            Kf kf = new Kf(c4826s32.b, X3.a(c4826s32), new Cm(X3.c().getPingTimeout() * 1000, X3.c().getPingTimeout() * 1000, X3.c().getPingTimeout() * 1000), c4826s32.c, null, c4826s32.d, 16);
            try {
                C4493ga c4493ga = (C4493ga) If.f.getValue();
                k3.f5975a = c4826s32;
                k3.d = 1;
                objA = c4493ga.f6446a.a(kf, k3);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (CancellationException unused) {
                X3 x33 = X3.f6258a;
                Intrinsics.checkNotNullExpressionValue("X3", str);
                return B6.f5780n;
            } catch (Exception e2) {
                e = e2;
                X3 x34 = X3.f6258a;
                Intrinsics.checkNotNullExpressionValue("X3", str);
                String str3 = "SDK encountered unexpected error in executing ping over HTTP; " + e.getMessage();
                return B6.d;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4826s32 = k3.f5975a;
            try {
                ResultKt.throwOnFailure(objA);
                str = "access$getTAG$p(...)";
            } catch (CancellationException unused2) {
                str = "access$getTAG$p(...)";
                X3 x332 = X3.f6258a;
                Intrinsics.checkNotNullExpressionValue("X3", str);
                return B6.f5780n;
            } catch (Exception e3) {
                e = e3;
                str = "access$getTAG$p(...)";
                X3 x342 = X3.f6258a;
                Intrinsics.checkNotNullExpressionValue("X3", str);
                String str32 = "SDK encountered unexpected error in executing ping over HTTP; " + e.getMessage();
                return B6.d;
            }
        }
        Of of = (Of) objA;
        X3 x35 = X3.f6258a;
        if (AbstractC4846sn.a(of)) {
            return null;
        }
        int iC = of.c();
        if (200 <= iC && iC < 300) {
            return null;
        }
        if (!c4826s32.d) {
            C5022z6 c5022z6 = B6.b;
            if (303 == iC || 302 == iC) {
                return null;
            }
        }
        B6.b.getClass();
        return C5022z6.a(iC);
    }
}
