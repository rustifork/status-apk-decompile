package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Aj implements InterfaceC4613kh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ej f5768a;

    public Aj(Ej ej) {
        this.f5768a = ej;
    }

    public final void a(String id, int i, String str, long j, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullExpressionValue(Ej.j1, "access$getTAG$cp(...)");
        String str2 = "Ping Ack received for id: " + id + ", statusCode: " + i + ", message: " + str + ", timestamp: " + j;
        JSONObject jSONObjectA = AbstractC5035zj.a("code", i);
        if (str != null) {
            jSONObjectA.put("msg", str);
        }
        jSONObjectA.put("retryCount", i2);
        String string = jSONObjectA.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f5768a.h("window.imraidview.broadcastEvent('onPingComplete', '" + id + "', " + j + ", '" + string + "');");
    }
}
