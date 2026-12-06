package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Jo {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Bn bn, double d, Qf qf, int i, AdConfig.VastVideoConfig vastVideoConfig, ContinuationImpl continuationImpl) {
        Do r0;
        if (continuationImpl instanceof Do) {
            r0 = (Do) continuationImpl;
            int i2 = r0.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r0.e = i2 - Integer.MIN_VALUE;
            } else {
                r0 = new Do(continuationImpl);
            }
        }
        Object objA = r0.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = r0.e;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            r0.f5830a = bn;
            r0.b = qf;
            r0.c = i;
            r0.e = 1;
            objA = a(bn, d, vastVideoConfig, r0);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = r0.c;
            qf = r0.b;
            bn = r0.f5830a;
            ResultKt.throwOnFailure(objA);
        }
        double dDoubleValue = ((Number) objA).doubleValue();
        if (dDoubleValue == Double.MAX_VALUE) {
            return Boxing.boxDouble(Double.MAX_VALUE);
        }
        double dAbs = Math.abs((bn.f5793a * bn.b) - i);
        int iOrdinal = qf.ordinal();
        return Boxing.boxDouble((dAbs * (iOrdinal != 2 ? iOrdinal != 3 ? 0.5d : 1.5d : 1.0d)) / Math.exp(dDoubleValue / 3.145728E7d));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Bn bn, double d, AdConfig.VastVideoConfig vastVideoConfig, ContinuationImpl continuationImpl) {
        Eo eo;
        double dDoubleValue;
        if (continuationImpl instanceof Eo) {
            eo = (Eo) continuationImpl;
            int i = eo.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eo.c = i - Integer.MIN_VALUE;
            } else {
                eo = new Eo(continuationImpl);
            }
        }
        Object objA = eo.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eo.c;
        double d2 = Double.MAX_VALUE;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            dDoubleValue = ((double) bn.d) * d;
            if (dDoubleValue <= 0.0d && !vastVideoConfig.getBitRate().getFetchFromHead()) {
                return Boxing.boxDouble(Double.MAX_VALUE);
            }
            if (dDoubleValue <= 0.0d) {
                eo.f5852a = vastVideoConfig;
                eo.c = 1;
                objA = a(bn, vastVideoConfig, eo);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (dDoubleValue > 0.0d && dDoubleValue <= vastVideoConfig.getVastMaxAssetSize()) {
                d2 = dDoubleValue;
            }
            return Boxing.boxDouble(d2);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AdConfig.VastVideoConfig vastVideoConfig2 = eo.f5852a;
        ResultKt.throwOnFailure(objA);
        vastVideoConfig = vastVideoConfig2;
        dDoubleValue = ((Number) objA).doubleValue();
        if (dDoubleValue > 0.0d) {
            d2 = dDoubleValue;
        }
        return Boxing.boxDouble(d2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Bn bn, AdConfig.VastVideoConfig vastVideoConfig, ContinuationImpl continuationImpl) {
        Fo fo;
        Of of;
        if (continuationImpl instanceof Fo) {
            fo = (Fo) continuationImpl;
            int i = fo.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fo.b = i - Integer.MIN_VALUE;
            } else {
                fo = new Fo(continuationImpl);
            }
        }
        Object objA = fo.f5878a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fo.b;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                Lf lf = new Lf(bn.c, new Cm(vastVideoConfig.getBitRate().getHeaderTimeout(), vastVideoConfig.getBitRate().getHeaderTimeout(), vastVideoConfig.getBitRate().getHeaderTimeout()));
                C4493ga c4493ga = (C4493ga) If.c.getValue();
                fo.b = 1;
                objA = c4493ga.f6446a.a(lf, fo);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            of = (Of) objA;
        } catch (Exception unused) {
            of = null;
        }
        if (of != null && of.c() == 200) {
            return Boxing.boxDouble(of.b().c);
        }
        return Boxing.boxDouble(Double.MAX_VALUE);
    }
}
