package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class m8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4848a;
    private final String b;
    private final List c;

    public m8(JSONObject jSONObject) {
        this.f4848a = JsonUtils.getString(jSONObject, "user_type", "all");
        this.b = JsonUtils.getString(jSONObject, "device_type", "all");
        this.c = JsonUtils.getStringList(jSONObject, "segments", null);
    }

    public String a() {
        return this.f4848a;
    }

    public String b() {
        return this.b;
    }

    public List c() {
        return this.c;
    }
}
