package com.inmobi.media;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class M4 extends AbstractC4550ia {
    public final String b;
    public final List c;
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M4(String url, String accountId, List configRequestContexts, boolean z) {
        super(url);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(configRequestContexts, "configRequestContexts");
        this.b = accountId;
        this.c = configRequestContexts;
        this.d = z;
    }

    public final Mf a() throws JSONException {
        List<N4> list = this.c;
        JSONArray jSONArray = new JSONArray();
        for (N4 n4 : list) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("n", n4.b.getType());
            jSONObject.put("t", n4.b.getLastUpdateTimeStamp());
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("im-accid", this.b);
        linkedHashMap.put("p", string);
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        JSONObject jSONObjectB = AbstractC5023z7.b();
        if (jSONObjectB != null) {
            String string2 = jSONObjectB.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            linkedHashMap.put("consentObject", string2);
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        linkedHashMap.putAll(U1.d);
        linkedHashMap.putAll(Y5.f6284a.a(false));
        linkedHashMap.putAll(AbstractC4464f9.a());
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        linkedHashMap.put("u-appsecure", String.valueOf((int) U1.e));
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        Li.a((HashMap) linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (this.d) {
            linkedHashMap2.put("rip", "true");
        }
        return new Mf(this.f6488a, linkedHashMap2, null, new B7(linkedHashMap), null, 52);
    }
}
