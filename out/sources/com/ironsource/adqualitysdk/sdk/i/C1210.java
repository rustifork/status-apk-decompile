package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.כֿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1210 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1134 f3694;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f3695;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f3696;

    public C1210(C1134 c1134, String str, JSONObject jSONObject) {
        this.f3694 = c1134;
        this.f3696 = str;
        this.f3695 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1134 c1134 = this.f3694;
        String str = this.f3696;
        JSONObject jSONObject = this.f3695;
        c1134.getClass();
        Iterator it = new HashSet(c1134.f3349).iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectMo10997 = ((InterfaceC0851) it.next()).mo10997(str, jSONObject);
            if (jSONObjectMo10997 != null) {
                AbstractC1138.m11248(jSONObject, jSONObjectMo10997, false);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            String str2 = AbstractC1232.f3806;
            jSONObject2.put(str2, jSONObject.remove(str2));
            String str3 = AbstractC1232.f3760;
            jSONObject2.put(str3, jSONObject.remove(str3));
        } catch (JSONException unused) {
        }
        c1134.f3350.m11142(str, jSONObject, jSONObject2, new C1179(c1134, str));
    }
}
