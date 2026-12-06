package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4953wj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ej f6799a;

    public C4953wj(Ej ej) {
        this.f6799a = ej;
    }

    public final void a(H8 obj) {
        Intrinsics.checkNotNullParameter(obj, "error");
        Y9 y9 = this.f6799a.i;
        if (y9 != null) {
            ((Z9) y9).b("HtmlVideoPlayer", "onVideoLoadFailed " + ((int) obj.b));
        }
        Ej ej = this.f6799a;
        Intrinsics.checkNotNullParameter(obj, "obj");
        JSONObject jSONObjectA = AbstractC4635lb.a(obj, obj.getClass());
        if (jSONObjectA == null) {
            jSONObjectA = new JSONObject();
        }
        V8 v8 = V8.b;
        ej.a("VideoPlaybackError", jSONObjectA);
    }
}
