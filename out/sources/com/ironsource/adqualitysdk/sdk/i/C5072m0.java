package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5072m0 {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public final List f479;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public final List f480;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final List f481;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public final List f482;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public final boolean f483;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final boolean f484;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean f485;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final boolean f486;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final boolean f487;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final boolean f488;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String f489;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean f490;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String f491;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String f492;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f493;

    public C5072m0() {
        this.f482 = new ArrayList();
        this.f481 = new ArrayList();
        this.f480 = new ArrayList();
        this.f479 = new ArrayList();
    }

    public C5072m0(JSONObject jSONObject) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        this.f482 = new ArrayList();
        this.f481 = new ArrayList();
        this.f480 = new ArrayList();
        this.f479 = new ArrayList();
        this.f493 = jSONObject.optString(StringFog.decrypt("ercQry63XSp6oDWIKq17\n", "G9NGxkvAHkY=\n"));
        this.f492 = jSONObject.optString(StringFog.decrypt("unRk3HVtvOK4e1PSdQ==\n", "2xAytRAa7IM=\n"));
        this.f491 = jSONObject.optString(StringFog.decrypt("+DWZu8yqdpzxMg==\n", "kkbN1IXEHPk=\n"));
        this.f490 = jSONObject.optBoolean(StringFog.decrypt("opLsGmLCT+aylsohbsV3+w==\n", "1+GJTQegGY8=\n"));
        jSONObject.optBoolean(StringFog.decrypt("qX9ar/7w8SeuY1Kd2P7bKrJ4\n", "3Aw/+JuSsk8=\n"));
        this.f489 = jSONObject.optString(StringFog.decrypt("luagn+/0WX2b\n", "45TMz52RPxQ=\n"));
        this.f488 = jSONObject.optBoolean(StringFog.decrypt("l5+k/80z+GS/iA==\n", "/uzqnrlajgE=\n"));
        this.f487 = jSONObject.optBoolean(StringFog.decrypt("ew/eL4NrkdR5IcAgo06R1GkT\n", "HWCsTOY49Lo=\n"));
        this.f486 = jSONObject.optBoolean(StringFog.decrypt("opSthpQl9Fe1\n", "0PHO8+ZWnSE=\n"));
        this.f485 = jSONObject.optBoolean(StringFog.decrypt("/rd0HmyImH/otngkeQ==\n", "i8QRVA3++Qw=\n"), true);
        this.f484 = jSONObject.optBoolean(StringFog.decrypt("5pZf5ZLi32nZlg==\n", "k+U6oOqWrQg=\n"));
        this.f483 = jSONObject.optBoolean(StringFog.decrypt("PASBSILBAAklE5lYqNw+PiUYukOV1xI7\n", "THbuK+eyc18=\n"), true);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(StringFog.decrypt("k5+ON+Grrw==\n", "5fbrQKjP3N0=\n"));
        ArrayList arrayList4 = null;
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i);
                if (objOpt != null) {
                    arrayList.add(objOpt);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.f482 = arrayList;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(StringFog.decrypt("GOSrtpUDy3sc9Iuwqg3RfQvi\n", "eYff3+NqvxI=\n"));
        if (jSONArrayOptJSONArray2 != null) {
            arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                Object objOpt2 = jSONArrayOptJSONArray2.opt(i2);
                if (objOpt2 != null) {
                    arrayList2.add(objOpt2);
                }
            }
        } else {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            this.f481 = arrayList2;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(StringFog.decrypt("xiOqJz0vdGXXJKAiKw==\n", "sErPUE57Gyw=\n"));
        if (jSONArrayOptJSONArray3 != null) {
            arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                Object objOpt3 = jSONArrayOptJSONArray3.opt(i3);
                if (objOpt3 != null) {
                    arrayList3.add(objOpt3);
                }
            }
        } else {
            arrayList3 = null;
        }
        if (arrayList3 != null) {
            this.f480 = arrayList3;
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray(StringFog.decrypt("Oj6RC02sAIc2GZUdTg==\n", "WVLweD7Jc9M=\n"));
        if (jSONArrayOptJSONArray4 != null) {
            arrayList4 = new ArrayList();
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                Object objOpt4 = jSONArrayOptJSONArray4.opt(i4);
                if (objOpt4 != null) {
                    arrayList4.add(objOpt4);
                }
            }
        }
        if (arrayList4 != null) {
            this.f479 = arrayList4;
        }
    }
}
