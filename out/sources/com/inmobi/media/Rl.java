package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.SignalsConfig;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Rl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rl f6146a = new Rl();

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JSONObject signalsPayload, Continuation continuation) {
        Ql ql;
        String bundleId;
        if (continuation instanceof Ql) {
            ql = (Ql) continuation;
            int i = ql.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ql.c = i - Integer.MIN_VALUE;
            } else {
                ql = new Ql(this, continuation);
            }
        }
        Object objA = ql.f6122a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ql.c;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                Context context = AbstractC4674mk.f6581a;
                if (context == null || (bundleId = context.getPackageName()) == null) {
                    Intrinsics.checkNotNullExpressionValue("Rl", "TAG");
                    return new Sl(6001);
                }
                try {
                    J4 j4 = AbstractC5020z4.f6856a;
                    Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
                    SignalsConfig.SynapseConfig synapse = ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getSynapse();
                    Intrinsics.checkNotNullParameter(signalsPayload, "signalsPayload");
                    Intrinsics.checkNotNullParameter(bundleId, "bundleId");
                    JSONObject jSONObjectPut = new JSONObject().put("s", signalsPayload).put("hs", Pl.a(bundleId));
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    Intrinsics.checkNotNullExpressionValue("Rl", "TAG");
                    jSONObjectPut.toString();
                    String string = jSONObjectPut.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byte[] maskedEnvelopeBytes = Nl.a(bundleId, bytes);
                    String url = synapse.getPushUrl();
                    int maxRetryCount = synapse.getMaxRetryCount();
                    int retryInterval = synapse.getRetryInterval();
                    IntRange intRange = Tf.f6187a;
                    C4391ck c4391ck = new C4391ck(maxRetryCount, retryInterval * 1000, 0);
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(bundleId, "bundleId");
                    Intrinsics.checkNotNullParameter(maskedEnvelopeBytes, "maskedEnvelopeBytes");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Mf mf = new Mf(url, MapsKt.mapOf(TuplesKt.to("X-IM-Bundle-Id", bundleId)), null, new C4486g3(maskedEnvelopeBytes), c4391ck, 36);
                    C4493ga c4493ga = (C4493ga) If.c.getValue();
                    ql.c = 1;
                    objA = c4493ga.f6446a.a(mf, ql);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception unused) {
                    return new Sl(6002);
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            try {
                int iC = ((Of) objA).c();
                Intrinsics.checkNotNullExpressionValue("Rl", "TAG");
                String str = "Synapse signals push status code: " + iC;
                return (200 > iC || iC >= 300) ? new Sl(iC) : Tl.f6191a;
            } catch (Exception unused2) {
                return new Sl(6004);
            }
        } catch (Exception unused3) {
            return new Sl(6003);
        }
    }
}
