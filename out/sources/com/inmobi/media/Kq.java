package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Kq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f5995a = new ConcurrentHashMap();

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : this.f5995a.entrySet()) {
                jSONObject.put(String.valueOf(Ig.a((Hg) entry.getKey())), ((Jq) entry.getValue()).a());
            }
            return jSONObject;
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
            return new JSONObject();
        }
    }
}
