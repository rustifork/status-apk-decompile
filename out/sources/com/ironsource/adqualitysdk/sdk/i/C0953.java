package com.ironsource.adqualitysdk.sdk.i;

import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᘂ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0953 implements InterfaceC0851 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f2626;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f2627;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f2628;

    public C0953(C1143 c1143, C0903 c0903, C1212 c1212) {
        this.f2628 = c1143;
        this.f2627 = c0903;
        this.f2626 = c1212;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0851
    /* JADX INFO: renamed from: ﾒ */
    public final JSONObject mo10997(String str, JSONObject jSONObject) {
        List listAsList = Arrays.asList(str, jSONObject);
        C1143 c1143 = this.f2628;
        C0903 c0903 = this.f2627;
        C1212 c1212 = this.f2626;
        c1143.getClass();
        return (JSONObject) c1143.m11251(c0903, c0903.f2477, c1212, listAsList).f3103;
    }
}
