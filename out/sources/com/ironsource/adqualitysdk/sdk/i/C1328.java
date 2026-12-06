package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｚ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1328 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1271 f4017;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1151 f4018;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ int f4019;

    public C1328(C1271 c1271, int i, C1151 c1151) {
        this.f4017 = c1271;
        this.f4019 = i;
        this.f4018 = c1151;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        HashMap map;
        ArrayList arrayList = new ArrayList();
        C1271 c1271 = this.f4017;
        C0982 c0982 = c1271.f3898;
        String str = c1271.f3899 + StringFog.decrypt("lA==\n", "vlmVksWxVwg=\n");
        int i = this.f4019;
        C0584 c0584 = c0982.f2683;
        c0584.getClass();
        try {
            HashMap mapM10920 = c0584.f1492.m10920(str, i);
            map = new HashMap();
            for (String str2 : mapM10920.keySet()) {
                String str3 = (String) mapM10920.get(str2);
                if (str3 != null && !TextUtils.isEmpty(str3)) {
                    try {
                        map.put(str2, c0584.f1493.m10937(str3));
                    } catch (C0592 unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
            map = null;
        }
        for (String str4 : map.values()) {
            try {
                JSONObject jSONObject = new JSONObject(str4);
                arrayList.add(new C1340(jSONObject.optString(StringFog.decrypt("RPDDWA==\n", "MYWqPNdDw8I=\n")), jSONObject.getJSONObject(StringFog.decrypt("vhchYNVIPBQ=\n", "znhSFJEpSHU=\n"))));
            } catch (Exception unused3) {
                AbstractC0522.m10910(C1271.m11311(this.f4017), StringFog.decrypt("O2hRKH22C/0KaFUl\n", "eAkyQBjlf5I=\n"), AbstractC0542.m10928("BCFbSf+uIctnLVxA+rRjnyQvTU3+pCbaMStAUbXgdcs1J0BCu7Zn0zIrFAU=\n", "R04uJZvABr8=\n", new StringBuilder(), str4), null, null, true);
            }
        }
        AbstractC5073n.m10816(new C1337(this, arrayList));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo11000(Throwable th) {
        super.mo11000(th);
        AbstractC5073n.m10816(new C1334(this));
    }
}
