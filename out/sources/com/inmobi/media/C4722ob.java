package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.videoPlayer.model.HtmlVideoFile;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4722ob extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4890ub f6615a;
    public final /* synthetic */ HtmlVideoPlayerRequest b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4722ob(C4890ub c4890ub, HtmlVideoPlayerRequest htmlVideoPlayerRequest, Continuation continuation) {
        super(2, continuation);
        this.f6615a = c4890ub;
        this.b = htmlVideoPlayerRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4722ob(this.f6615a, this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4722ob(this.f6615a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x018f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws JSONException {
        Y9 y9;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Ej ej = this.f6615a.f6748a;
        HtmlVideoPlayerRequest obj2 = this.b;
        ej.getClass();
        Intrinsics.checkNotNullParameter(obj2, "requestConfig");
        Y9 y92 = ej.i;
        if (y92 != null) {
            ((Z9) y92).b("HtmlVideoPlayer", "loadVideoPlayer");
        }
        if (ej.getAdConfig().getHybridNative().getIsEnabled()) {
            String maxSupportedPlayerVersion = ej.getAdConfig().getHybridNative().getMaxSupportedPlayerVersion();
            Oj oj = ej.f0;
            try {
                AbstractC4508gp.a(maxSupportedPlayerVersion);
                boolean z = true;
                ej.b1 = true;
                if (ej.a1 == null) {
                    AdConfig.HybridNativeConfig hybridNative = ej.getAdConfig().getHybridNative();
                    Cj cj = ej.c1;
                    Oj oj2 = ej.f0;
                    Y9 y93 = ej.i;
                    C4351b9 c4351b9 = new C4351b9(ej, hybridNative, obj2, cj, oj2, y93);
                    ej.a1 = c4351b9;
                    C4953wj videoLoadListener = new C4953wj(ej);
                    Intrinsics.checkNotNullParameter(videoLoadListener, "videoLoadListener");
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                    String strValueOf = String.valueOf(AbstractC4635lb.a(obj2, HtmlVideoPlayerRequest.class));
                    Y8[] y8Arr = {Y8.f6288a};
                    G8[] g8Arr = G8.f5889a;
                    if (c4351b9.a(y8Arr, "createVideoPlayer", strValueOf, Y8.b)) {
                        if (y93 != null) {
                            ((Z9) y93).b("HybridVideoPlayerHandler", "load called with video files");
                        }
                        c4351b9.l = videoLoadListener;
                        if (c4351b9.f == null) {
                            c4351b9.f = FlowKt.launchIn(FlowKt.onEach(c4351b9.j.C, new Z8(c4351b9, null)), c4351b9.e);
                        }
                        C4803r8 c4803r8 = c4351b9.j;
                        if (!c4803r8.h.get()) {
                            c4803r8.a(new J8(c4803r8.f6678a));
                            if (c4803r8.c() == Kh.f5987a) {
                                c4803r8.j.set(Kh.b);
                                c4803r8.q.clear();
                                c4803r8.q.addAll(c4803r8.f6678a.getVideoFiles());
                                List list = c4803r8.q;
                                ArrayList arrayList = new ArrayList();
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((HtmlVideoFile) it.next()).getUrl());
                                }
                                if (arrayList.isEmpty()) {
                                    c4803r8.a(new I8(Oo.e));
                                } else {
                                    c4803r8.t = BuildersKt__Builders_commonKt.launch$default(c4803r8.c, null, null, new C4491g8(c4803r8, arrayList, null), 3, null);
                                }
                            } else {
                                c4803r8.a(new I8(Oo.f));
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE)) {
                        V8 v8 = V8.i;
                        Intrinsics.checkNotNullParameter(obj2, "obj");
                        ej.a(v8, AbstractC4635lb.a(obj2, HtmlVideoPlayerRequest.class));
                    }
                    ej.getViewableAd();
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errorMsg", "Hybrid video player is already created.");
                    G8[] g8Arr2 = G8.f5889a;
                    jSONObject.put("command", "createVideoPlayer");
                    V8 v82 = V8.b;
                    ej.a("VideoCommandError", jSONObject);
                }
            } catch (Jh e) {
                if (oj != null) {
                    oj.a(e.f5966a);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("errorMsg", "Hybrid video is not supported on this device.");
                G8[] g8Arr3 = G8.f5889a;
                jSONObject2.put("command", "createVideoPlayer");
                V8 v83 = V8.b;
                ej.a("VideoCommandError", jSONObject2);
                y9 = ej.i;
                if (y9 != null) {
                }
            }
        } else {
            JSONObject jSONObject22 = new JSONObject();
            jSONObject22.put("errorMsg", "Hybrid video is not supported on this device.");
            G8[] g8Arr32 = G8.f5889a;
            jSONObject22.put("command", "createVideoPlayer");
            V8 v832 = V8.b;
            ej.a("VideoCommandError", jSONObject22);
            y9 = ej.i;
            if (y9 != null) {
                ((Z9) y9).b("HtmlVideoPlayer", "Cannot play hybrid video");
            }
        }
        return Unit.INSTANCE;
    }
}
