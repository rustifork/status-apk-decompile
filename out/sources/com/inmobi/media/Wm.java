package com.inmobi.media;

import com.inmobi.media.core.config.models.SignalsConfig;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.LinkedHashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes13.dex */
public final class Wm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Wm f6254a = new Wm();
    public static final Oi b = new Oi();
    public static final LinkedHashSet c = new LinkedHashSet();
    public static Deferred d;
    public static Zm e;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (a((kotlin.coroutines.Continuation) r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        Sm sm;
        if (continuationImpl instanceof Sm) {
            sm = (Sm) continuationImpl;
            int i = sm.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                sm.c = i - Integer.MIN_VALUE;
            } else {
                sm = new Sm(this, continuationImpl);
            }
        }
        Object obj = sm.f6171a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sm.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Oi oi = b;
            Tm tm = new Tm(null);
            sm.c = 1;
            if (AbstractC4487g4.a(oi, tm, sm) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        sm.c = 2;
    }

    public static Object a(Continuation continuation) {
        Oi oi = Kk.f5990a;
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        SignalsConfig.UnifiedIdServiceConfig unifiedIdServiceConfig = ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getUnifiedIdServiceConfig();
        String str = "processRequest - " + unifiedIdServiceConfig.getUrl();
        Object objA = AbstractC4487g4.a(b, new Um(unifiedIdServiceConfig, null), continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    public static Object a(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, Continuation continuation) {
        if (inMobiUnifiedIdInterface != null) {
            Boxing.boxBoolean(c.add(inMobiUnifiedIdInterface));
        }
        if (b.b.get() != null) {
            String str = "Fetch is optimised and does not make a 2nd api call " + inMobiUnifiedIdInterface;
            return Unit.INSTANCE;
        }
        Object objA = a(continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
