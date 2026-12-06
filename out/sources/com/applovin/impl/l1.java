package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4830a;
    private final String b;
    private final boolean c;

    l1(JSONObject jSONObject, com.applovin.impl.sdk.l lVar) {
        this.f4830a = JsonUtils.getString(jSONObject, "name", "");
        this.b = JsonUtils.getString(jSONObject, "description", "");
        List list = JsonUtils.getList(jSONObject, "existence_classes", null);
        if (list != null) {
            this.c = q7.a(list);
        } else {
            this.c = q7.a(JsonUtils.getString(jSONObject, "existence_class", ""));
        }
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.f4830a;
    }

    public boolean c() {
        return this.c;
    }

    public static boolean a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (str2 == null || q7.a(str2, str) != 1) {
            return str3 == null || q7.a(str3, str) != -1;
        }
        return false;
    }
}
