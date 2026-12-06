package com.inmobi.media;

import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Z8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6307a;
    public final /* synthetic */ C4351b9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z8(C4351b9 c4351b9, Continuation continuation) {
        super(2, continuation);
        this.b = c4351b9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Z8 z8 = new Z8(this.b, continuation);
        z8.f6307a = obj;
        return z8;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Z8 z8 = new Z8(this.b, (Continuation) obj2);
        z8.f6307a = (AbstractC4451eo) obj;
        return z8.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        AbstractC4451eo mediaEvent = (AbstractC4451eo) this.f6307a;
        this.b.a(mediaEvent);
        Oj oj = this.b.b;
        if (oj != null) {
            Intrinsics.checkNotNullParameter(mediaEvent, "mediaEvent");
            if (mediaEvent instanceof J8) {
                HtmlVideoPlayerRequest htmlVideoPlayerRequest = ((J8) mediaEvent).f5958a;
                Map mapA = oj.a();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("videoUrls", htmlVideoPlayerRequest.getVideoFiles());
                jSONObject.put("autoplay", htmlVideoPlayerRequest.getConfig().getAutoplay());
                jSONObject.put("muted", htmlVideoPlayerRequest.getConfig().getMuted());
                mapA.put("payload", jSONObject.toString());
                C4589jm c4589jm = C4589jm.f6516a;
                C4589jm.b("VideoLoadStarted", mapA, EnumC4704nm.f6602a);
            } else if (mediaEvent instanceof M8) {
                M8 m8 = (M8) mediaEvent;
                Map mapA2 = oj.a();
                Long latency = m8.f6024a.getLatency();
                mapA2.put("latency", Long.valueOf(latency != null ? latency.longValue() : -1L));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(UnifiedMediationParams.KEY_VIDEO_URL, m8.f6024a.getVideoUrl());
                jSONObject2.put("cacheProgress", m8.b);
                mapA2.put("payload", jSONObject2.toString());
                C4589jm c4589jm2 = C4589jm.f6516a;
                C4589jm.b("VideoLoadSuccess", mapA2, EnumC4704nm.f6602a);
            } else if (mediaEvent instanceof C5013yp) {
                Map mapA3 = oj.a();
                C4589jm c4589jm3 = C4589jm.f6516a;
                C4589jm.b("VideoStart", mapA3, EnumC4704nm.f6602a);
            } else if (mediaEvent instanceof Ko) {
                Map mapA4 = oj.a();
                C4589jm c4589jm4 = C4589jm.f6516a;
                C4589jm.b("VideoFirstQuartile", mapA4, EnumC4704nm.f6602a);
            } else if (mediaEvent instanceof C4959wp) {
                Map mapA5 = oj.a();
                C4589jm c4589jm5 = C4589jm.f6516a;
                C4589jm.b("VideoSecondQuartile", mapA5, EnumC4704nm.f6602a);
            } else if (mediaEvent instanceof Fp) {
                Map mapA6 = oj.a();
                C4589jm c4589jm6 = C4589jm.f6516a;
                C4589jm.b("VideoThirdQuartile", mapA6, EnumC4704nm.f6602a);
            } else if (mediaEvent instanceof C4367bo) {
                Map mapA7 = oj.a();
                C4589jm c4589jm7 = C4589jm.f6516a;
                C4589jm.b("VideoComplete", mapA7, EnumC4704nm.f6602a);
            } else if (mediaEvent instanceof H8) {
                H8 h8 = (H8) mediaEvent;
                Map mapA8 = oj.a();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("videoUrls", h8.f5912a.getVideoFiles());
                mapA8.put("payload", jSONObject3.toString());
                mapA8.put("errorCode", Short.valueOf(h8.b));
                C4589jm c4589jm8 = C4589jm.f6516a;
                C4589jm.b("VideoLoadFailure", mapA8, EnumC4704nm.f6602a);
            }
        }
        return Unit.INSTANCE;
    }
}
