package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4708a;
    private final String b;

    public c4(JSONObject jSONObject, com.applovin.impl.sdk.l lVar) {
        this.f4708a = JsonUtils.getString(jSONObject, "id", "");
        this.b = JsonUtils.getString(jSONObject, "price", null);
    }

    public String a() {
        return this.f4708a;
    }

    public String b() {
        return this.b;
    }
}
