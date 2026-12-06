package io.bidmachine.analytics.internal.G;

import com.mbridge.msdk.MBridgeConstans;
import io.bidmachine.analytics.internal.g.C6103e;
import io.bidmachine.analytics.internal.g.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static final e a(C6103e c6103e) {
        byte[] bytes;
        JSONObject jSONObjectA;
        String string;
        String strC = c6103e.c();
        String strD = c6103e.d();
        long jF = c6103e.f();
        String strA = c6103e.a();
        String string2 = a(c6103e.e()).toString();
        h hVarB = c6103e.b();
        if (hVarB == null || (jSONObjectA = g.a(hVarB)) == null || (string = jSONObjectA.toString()) == null || (bytes = string.getBytes(Charsets.UTF_8)) == null) {
            bytes = new byte[0];
        }
        return new e(strC, strD, jF, strA, string2, bytes, c6103e.g());
    }

    public static final C6103e a(e eVar) {
        return new C6103e(eVar.c(), eVar.d(), eVar.f(), eVar.a(), a(new JSONObject(eVar.e())), eVar.b().length == 0 ? null : g.a(new JSONObject(new String(eVar.b(), Charsets.UTF_8))), eVar.g());
    }

    public static final JSONObject a(C6103e.a aVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (aVar instanceof C6103e.a.C1760a) {
            jSONObject.put("type", "gen");
            C6103e.a.C1760a c1760a = (C6103e.a.C1760a) aVar;
            jSONObject.put("tag", c1760a.b());
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, c1760a.a());
            return jSONObject;
        }
        if (aVar instanceof C6103e.a.b) {
            jSONObject.put("type", "pur");
            C6103e.a.b bVar = (C6103e.a.b) aVar;
            jSONObject.put("tag", bVar.d());
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, bVar.a());
            jSONObject.putOpt("query", bVar.b());
            jSONObject.put("shouldRep", bVar.c());
        }
        return jSONObject;
    }

    public static final C6103e.a a(JSONObject jSONObject) {
        if (Intrinsics.areEqual(jSONObject.optString("type", "gen"), "pur")) {
            return new C6103e.a.b(jSONObject.optString("tag"), jSONObject.optString(MBridgeConstans.DYNAMIC_VIEW_WX_PATH), jSONObject.has("query") ? jSONObject.optString("query") : null, jSONObject.optBoolean("shouldRep", true));
        }
        return new C6103e.a.C1760a(jSONObject.optString("tag"), jSONObject.optString(MBridgeConstans.DYNAMIC_VIEW_WX_PATH));
    }
}
