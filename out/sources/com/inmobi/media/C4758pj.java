package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.pj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4758pj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ej f6640a;

    public C4758pj(Ej ej) {
        this.f6640a = ej;
    }

    public final void a(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Y9 y9 = this.f6640a.i;
        if (y9 != null) {
            String str = Ej.j1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((Z9) y9).a(str, "onCCTLifeCycleEvent");
        }
        this.f6640a.c(jsonObject);
    }
}
