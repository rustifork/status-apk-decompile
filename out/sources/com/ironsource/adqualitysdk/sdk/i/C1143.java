package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.UByte$$ExternalSyntheticBackport0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ⅹ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1143 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public int f3373 = -1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final C1143 f3374;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final C0966 f3375;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String[] f3376;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0787 f3377;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f3378;

    static {
        StringFog.decrypt("Dhnx5Q==\n", "b2uWloh+asI=\n");
        StringFog.decrypt("iD27tg==\n", "6lLfz86xGMY=\n");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public C1143(C0787 c0787, String str, JSONObject jSONObject, C1143 c1143) {
        ArrayList arrayList;
        this.f3377 = c0787;
        this.f3378 = AbstractC0488.m10898(str);
        this.f3374 = c1143;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(StringFog.decrypt("vaJFIg==\n", "3NAiUfCD/ug=\n"));
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strM10898 = AbstractC0488.m10898(jSONArrayOptJSONArray.optString(i));
                if (strM10898 != null) {
                    arrayList.add(strM10898);
                }
            }
        } else {
            arrayList = null;
        }
        String[] strArr = new String[arrayList.size()];
        this.f3376 = strArr;
        arrayList.toArray(strArr);
        String str2 = c0787.f2139;
        String str3 = c0787.f2140;
        try {
            this.f3375 = AbstractC0976.m11150(str2, str, jSONObject.optString(StringFog.decrypt("SzFNVg==\n", "KV4pL5sB3QY=\n")));
        } catch (C0931 e) {
            new C1155(str2, str3, str, m11250(), StringFog.decrypt("QNmdDWwggFR32IYMeSCdUHHDgAY+Jw==\n", "BavvYh4A8DU=\n") + this.f3378 + StringFog.decrypt("upnwfeBjzun4mQ==\n", "nbmRCcAPp4c=\n") + (m11250() + e.f2518) + StringFog.decrypt("H+s=\n", "Jcur18uUvKU=\n") + e.getMessage(), e).m11027(str2);
        } catch (Throwable th) {
            String str4 = StringFog.decrypt("4QsdFqwse1/WCgYXuSxmW9ARAB3+Kw==\n", "pHlved4MCz4=\n") + this.f3378 + StringFog.decrypt("me0C\n", "vtciOQOpxnE=\n") + th.getMessage();
            AbstractC0927.m11093(str2, str4, th, new C1155(str2, str3, str, m11250(), str4));
        }
    }

    public final String toString() {
        StringBuilder sbAppend = new StringBuilder().append(StringFog.decrypt("bcMoic7sLhEr\n", "C7ZG6rqFQX8=\n")).append(this.f3378).append(StringFog.decrypt("PA==\n", "FPs3xCY2+mg=\n")).append(UByte$$ExternalSyntheticBackport0.m((CharSequence) StringFog.decrypt("BBQ=\n", "KDSLPlazpyc=\n"), (CharSequence[]) this.f3376)).append(StringFog.decrypt("fIA=\n", "VaBzpNqtyqk=\n"));
        C0966 c0966 = this.f3375;
        return sbAppend.append(c0966 != null ? c0966.toString() : StringFog.decrypt("7Ipk\n", "l6oZ65KsTFI=\n")).toString();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C1046 m11251(C0903 c0903, C0903 c09032, C1212 c1212, List list) {
        HashMap map;
        List listAsList = Arrays.asList(this.f3376);
        if (list.size() != listAsList.size()) {
            AbstractC0927.m11093(c1212.m11290(), this.f3378 + StringFog.decrypt("bhFaQQukDWwrBE9QAL8MKG4=\n", "Tnw/NWPLaUw=\n") + listAsList.size() + StringFog.decrypt("QHtdn0adP7IUaQ+aRoR6rgV5SpFFlT78\n", "YBov+DPwWtw=\n") + list.size(), null, null);
            map = null;
        } else {
            HashMap map2 = new HashMap();
            for (int i = 0; i < list.size(); i++) {
                map2.put((String) listAsList.get(i), list.get(i));
            }
            map = map2;
        }
        C0903 c09033 = new C0903(map, c09032, this, c0903, c09032 == null);
        C0966 c0966 = this.f3375;
        if (c0966 != null) {
            return c0966.m10946(c09033, c1212);
        }
        new C1305(c1212, c09033, AbstractC1169.m11281("wVGlwX5BNYWCS+3NaBUzn4oHpc50USQ=\n", "5muFrBs1Xeo=\n", new StringBuilder().append(StringFog.decrypt("twrqzLxgaRGEF/PKoCcgEpcM8MyqYCc=\n", "8niYo85AAH8=\n")).append(this.f3378)), null).m11027(c1212.m11290());
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final int m11250() {
        if (this.f3373 == -1) {
            C1143 c1143 = this.f3374;
            if (c1143 == null) {
                this.f3373 = 1;
            } else {
                int iM11250 = c1143.m11250();
                C0966 c0966 = this.f3374.f3375;
                this.f3373 = iM11250 + (c0966 != null ? c0966.mo10804() : 1) + 1;
            }
        }
        return this.f3373;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C1046 m11252(C0903 c0903, C1212 c1212, List list) {
        return m11251(c0903, c0903.f2477, c1212, list);
    }
}
