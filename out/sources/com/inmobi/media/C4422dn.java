package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUserDataModel;
import com.inmobi.unifiedId.InMobiUserDataTypes;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4422dn extends AbstractC4550ia {
    public final Nm b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4422dn(String url, Nm uidMap, String str, int i, int i2, int i3) {
        super(url);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uidMap, "uidMap");
        this.b = uidMap;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    public final Mf a() {
        String string;
        InMobiUserDataTypes obj;
        InMobiUserDataTypes obj2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "prepare " + D7.f5818a;
        String str2 = (String) AbstractC4700ni.a().get("u-age");
        if (str2 != null) {
        }
        String string2 = AbstractC4366bn.b().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        linkedHashMap.put("ufids", string2);
        C4989y1 c4989y1 = Mm.f6037a;
        Boolean bool = c4989y1 != null ? c4989y1.c : null;
        if (bool == null || (string = bool.toString()) == null) {
            string = "true";
        }
        linkedHashMap.put("lat", string);
        linkedHashMap.put("mk-version", AbstractC4702nk.a());
        String str3 = U1.f6197a;
        if (str3 != null) {
        }
        linkedHashMap.put("ua", AbstractC4674mk.b());
        linkedHashMap.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(System.currentTimeMillis()));
        String str4 = this.c;
        if (str4 != null) {
        }
        InMobiUserDataModel inMobiUserDataModel = D7.b;
        if (inMobiUserDataModel == null || (obj = inMobiUserDataModel.getEmailId()) == null || (obj.getMd5() == null && obj.getSha1() == null && obj.getSha256() == null)) {
            obj = null;
        }
        if (obj != null) {
            Intrinsics.checkNotNullParameter(obj, "obj");
        }
        InMobiUserDataModel inMobiUserDataModel2 = D7.b;
        if (inMobiUserDataModel2 == null || (obj2 = inMobiUserDataModel2.getPhoneNumber()) == null || (obj2.getMd5() == null && obj2.getSha1() == null && obj2.getSha256() == null)) {
            obj2 = null;
        }
        if (obj2 != null) {
            Intrinsics.checkNotNullParameter(obj2, "obj");
        }
        InMobiUserDataModel inMobiUserDataModel3 = D7.b;
        HashMap<String, String> extras = inMobiUserDataModel3 != null ? inMobiUserDataModel3.getExtras() : null;
        if (extras != null) {
            linkedHashMap.putAll(extras);
        }
        Nm nm = this.b;
        nm.getClass();
        HashMap map = new HashMap();
        String string3 = new JSONObject(nm.a()).toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        map.put("u-id-map", string3);
        linkedHashMap.putAll(map);
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        linkedHashMap.putAll(U1.d);
        linkedHashMap.putAll(Y5.f6284a.a(false));
        linkedHashMap.putAll(AbstractC4464f9.a());
        Li.a((HashMap) linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        JSONObject jSONObjectB = AbstractC5023z7.b();
        if (jSONObjectB != null) {
            String string4 = jSONObjectB.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            linkedHashMap.put("consentObject", string4);
        }
        String str5 = this.f6488a;
        B7 b7 = new B7(linkedHashMap);
        int i = this.d;
        int i2 = this.e;
        IntRange intRange = Tf.f6187a;
        C4391ck c4391ck = new C4391ck(i, i2 * 1000, 0);
        long j = this.f * 1000;
        return new Mf(str5, null, new Cm(j, j, j), b7, c4391ck, 32);
    }
}
