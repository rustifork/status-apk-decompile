package com.mbridge.msdk.config.component.animation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AnimationNodeSpec.java */
/* JADX INFO: loaded from: classes13.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6985a;
    private Map<String, Object> b;
    private List<e> c;

    public e() {
        this.f6985a = "";
        this.b = new HashMap();
        this.c = new ArrayList();
    }

    public void a(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        this.b = map;
    }

    public Map<String, Object> b() {
        return this.b;
    }

    public String c() {
        return this.f6985a;
    }

    public List<e> a() {
        return this.c;
    }

    public void a(List<e> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.c = list;
    }

    public void a(String str, Object obj) {
        if (this.b == null) {
            this.b = new HashMap();
        }
        this.b.put(str, obj);
    }

    public e(String str) {
        this.f6985a = "";
        this.b = new HashMap();
        this.c = new ArrayList();
        this.f6985a = str;
    }
}
