package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes13.dex */
public abstract class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z9 f6176a;

    public T0(Z9 z9) {
        this.f6176a = z9;
    }

    public abstract Object a(Continuation continuation);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Function1 function1, ContinuationImpl continuationImpl) {
        R0 r0;
        if (continuationImpl instanceof R0) {
            r0 = (R0) continuationImpl;
            int i = r0.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.d = i - Integer.MIN_VALUE;
            } else {
                r0 = new R0(this, continuationImpl);
            }
        }
        Object objA = r0.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = r0.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            function1.invoke(C4495gc.f6447a);
            r0.f6127a = function1;
            r0.d = 1;
            objA = a(r0);
            if (objA != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        function1 = r0.f6127a;
        ResultKt.throwOnFailure(objA);
        r0.f6127a = null;
        r0.d = 2;
        Object objA2 = a((String) objA, function1, r0);
        return objA2 == coroutine_suspended ? coroutine_suspended : objA2;
    }

    public abstract Unit a(AdResponse adResponse, Function1 function1);

    /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
    
        if (a(r0, r14) != r5) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00d6 -> B:33:0x00a9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00d8 -> B:33:0x00a9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00eb -> B:33:0x00a9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00ed -> B:33:0x00a9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Function1 function1, ContinuationImpl continuationImpl) {
        S0 s0;
        Function1 function12;
        Function1 function13;
        AdResponse adResponse;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        int i;
        Iterator it;
        AdResponse adResponse2;
        int i2;
        Yh pubContent;
        long jLongValue;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads2;
        long jLongValue2;
        if (continuationImpl instanceof S0) {
            s0 = (S0) continuationImpl;
            int i3 = s0.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                s0.h = i3 - Integer.MIN_VALUE;
            } else {
                s0 = new S0(this, continuationImpl);
            }
        }
        Object objA = s0.f;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = s0.h;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            String str2 = "parseAdResponseAndValidate: " + str;
            function1.invoke(Mg.f6032a);
            W0 w0 = W0.f6236a;
            s0.f6152a = function1;
            s0.h = 1;
            objA = w0.a(str, s0);
            if (objA != coroutine_suspended) {
                function12 = function1;
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                adResponse = (AdResponse) s0.f6152a;
                ResultKt.throwOnFailure(objA);
                AdSet adSet = (AdSet) CollectionsKt.firstOrNull((List) adResponse.getAdSets());
                if (adSet != null) {
                    long expiry = adSet.getExpiry();
                    Long lValueOf = Long.valueOf(expiry);
                    if (expiry <= 0) {
                        lValueOf = null;
                    }
                    jLongValue = lValueOf != null ? lValueOf.longValue() : -1L;
                }
                if (adSet != null && (ads2 = adSet.getAds()) != null) {
                    for (com.inmobi.media.ads.network.common.model.Ad ad : ads2) {
                        Long expiry2 = ad.getExpiry();
                        if (expiry2 == null) {
                            jLongValue2 = jLongValue;
                        } else {
                            if (expiry2.longValue() <= 0) {
                                expiry2 = null;
                            }
                            if (expiry2 != null) {
                                jLongValue2 = expiry2.longValue();
                            }
                        }
                        ad.setExpiryTimestampInMillis(jLongValue2 == -1 ? -1L : TimeUnit.SECONDS.toMillis(jLongValue2) + ad.getInsertionTimestampInMillis());
                    }
                }
                return adResponse;
            }
            i2 = s0.e;
            i = s0.d;
            it = s0.c;
            adResponse2 = s0.b;
            function13 = (Function1) s0.f6152a;
            try {
                ResultKt.throwOnFailure(objA);
            } catch (ClassCastException e) {
                Z9 z9 = this.f6176a;
                if (z9 != null) {
                    z9.a("AdResponseManager", "Error parsing pub content: " + i2, e);
                }
            } catch (IllegalArgumentException e2) {
                Z9 z92 = this.f6176a;
                if (z92 != null) {
                    z92.a("AdResponseManager", "Error parsing pub content: " + i2, e2);
                }
            }
            do {
                i2 = i;
                if (!it.hasNext()) {
                    Object next = it.next();
                    i = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    pubContent = ((com.inmobi.media.ads.network.common.model.Ad) next).getPubContent();
                    s0.f6152a = function13;
                    s0.b = adResponse2;
                    s0.c = it;
                    s0.d = i;
                    s0.e = i2;
                    s0.h = 2;
                } else {
                    adResponse = adResponse2;
                    s0.f6152a = adResponse;
                    s0.b = null;
                    s0.c = null;
                    s0.h = 3;
                }
            } while (pubContent.a(s0) != coroutine_suspended);
            return coroutine_suspended;
        }
        function12 = (Function1) s0.f6152a;
        ResultKt.throwOnFailure(objA);
        AdResponse adResponse3 = (AdResponse) objA;
        AdSet adSet2 = (AdSet) CollectionsKt.firstOrNull((List) adResponse3.getAdSets());
        if (adSet2 != null && (ads = adSet2.getAds()) != null) {
            i = 0;
            function13 = function12;
            it = ads.iterator();
            adResponse2 = adResponse3;
            do {
                i2 = i;
                if (!it.hasNext()) {
                }
            } while (pubContent.a(s0) != coroutine_suspended);
            return coroutine_suspended;
        }
        function13 = function12;
        adResponse = adResponse3;
        s0.f6152a = adResponse;
        s0.b = null;
        s0.c = null;
        s0.h = 3;
    }
}
