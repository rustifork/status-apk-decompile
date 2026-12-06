package io.bidmachine.analytics.internal.G;

import io.bidmachine.analytics.internal.g.C6102d;
import io.bidmachine.analytics.internal.g.h;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final c a(C6102d c6102d) {
        byte[] bytes;
        JSONObject jSONObjectA;
        String string;
        byte[] bytes2 = c6102d.a().isEmpty() ? new byte[0] : io.bidmachine.analytics.internal.I.g.a(c6102d.a()).toString().getBytes(Charsets.UTF_8);
        String strC = c6102d.c();
        String strD = c6102d.d();
        String strE = c6102d.e();
        long jF = c6102d.f();
        h hVarB = c6102d.b();
        if (hVarB == null || (jSONObjectA = g.a(hVarB)) == null || (string = jSONObjectA.toString()) == null || (bytes = string.getBytes(Charsets.UTF_8)) == null) {
            bytes = new byte[0];
        }
        return new c(strC, strD, strE, jF, bytes2, bytes);
    }

    public static final C6102d a(c cVar) {
        Map mapA;
        if (cVar.a().length == 0) {
            mapA = MapsKt.emptyMap();
        } else {
            mapA = io.bidmachine.analytics.internal.I.g.a(new JSONObject(new String(cVar.a(), Charsets.UTF_8)));
        }
        return new C6102d(cVar.c(), cVar.d(), cVar.e(), cVar.f(), mapA, cVar.b().length == 0 ? null : g.a(new JSONObject(new String(cVar.b(), Charsets.UTF_8))));
    }
}
