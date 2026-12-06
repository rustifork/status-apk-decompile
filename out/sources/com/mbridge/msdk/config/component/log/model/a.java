package com.mbridge.msdk.config.component.log.model;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Map;

/* JADX INFO: compiled from: LogSenderModel.java */
/* JADX INFO: loaded from: classes13.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7110a = 2;
    private int b = 15000;
    private int c = 0;
    private int d = 0;
    private int e = 50;
    private int f = 50;
    private int g = 604800000;
    private int h;
    private Map<String, Object> i;
    private Map<String, Object> j;
    private Map<String, Object> k;

    public a(Map<String, Object> map) {
        if (map != null) {
            a(map);
        }
    }

    private void a(Map<String, Object> map) {
        if (map != null) {
            if (map.containsKey(c.c("181"))) {
                String strValueOf = String.valueOf(map.get(c.c("181")));
                if (!TextUtils.isEmpty(strValueOf) && !"null".equalsIgnoreCase(strValueOf)) {
                    try {
                        this.f7110a = Integer.parseInt(strValueOf);
                    } catch (Exception e) {
                        q0.b("LogSenderModel", e.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("162"))) {
                String strValueOf2 = String.valueOf(map.get(c.c("162")));
                if (!TextUtils.isEmpty(strValueOf2) && !"null".equalsIgnoreCase(strValueOf2)) {
                    try {
                        this.b = Integer.parseInt(strValueOf2) * 1000;
                    } catch (Exception e2) {
                        q0.b("LogSenderModel", e2.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("182"))) {
                String strValueOf3 = String.valueOf(map.get(c.c("182")));
                if (!TextUtils.isEmpty(strValueOf3) && !"null".equalsIgnoreCase(strValueOf3)) {
                    try {
                        this.c = Integer.parseInt(strValueOf3);
                    } catch (Exception e3) {
                        q0.b("LogSenderModel", e3.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("183"))) {
                String strValueOf4 = String.valueOf(map.get(c.c("183")));
                if (!TextUtils.isEmpty(strValueOf4) && !"null".equalsIgnoreCase(strValueOf4)) {
                    try {
                        this.d = Integer.parseInt(strValueOf4);
                    } catch (Exception e4) {
                        q0.b("LogSenderModel", e4.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("174"))) {
                String strValueOf5 = String.valueOf(map.get(c.c("174")));
                if (!TextUtils.isEmpty(strValueOf5) && !"null".equalsIgnoreCase(strValueOf5)) {
                    try {
                        this.e = Integer.parseInt(strValueOf5);
                    } catch (Exception e5) {
                        q0.b("LogSenderModel", e5.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("184"))) {
                String strValueOf6 = String.valueOf(map.get(c.c("184")));
                if (!TextUtils.isEmpty(strValueOf6) && !"null".equalsIgnoreCase(strValueOf6)) {
                    try {
                        this.f = Integer.parseInt(strValueOf6);
                    } catch (Exception e6) {
                        q0.b("LogSenderModel", e6.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("185"))) {
                String strValueOf7 = String.valueOf(map.get(c.c("185")));
                if (!TextUtils.isEmpty(strValueOf7) && !"null".equalsIgnoreCase(strValueOf7)) {
                    try {
                        this.g = Integer.parseInt(strValueOf7) * 1000;
                    } catch (Exception e7) {
                        q0.b("LogSenderModel", e7.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("178"))) {
                String strValueOf8 = String.valueOf(map.get(c.c("178")));
                if (!TextUtils.isEmpty(strValueOf8) && !"null".equalsIgnoreCase(strValueOf8)) {
                    try {
                        this.h = Integer.parseInt(strValueOf8);
                    } catch (Exception e8) {
                        q0.b("LogSenderModel", e8.getMessage());
                    }
                }
            }
            if (map.containsKey(c.c("180"))) {
                Object obj = map.get(c.c("180"));
                if (obj instanceof Map) {
                    this.i = (Map) obj;
                } else if (obj instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) {
                    this.i = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) obj).b();
                }
            }
            if (map.containsKey(c.c("179"))) {
                Object obj2 = map.get(c.c("179"));
                if (obj2 instanceof Map) {
                    this.j = (Map) obj2;
                } else if (obj2 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) {
                    this.j = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) obj2).b();
                }
            }
            if (map.containsKey(c.c("186"))) {
                Object obj3 = map.get(c.c("186"));
                if (obj3 instanceof Map) {
                    this.k = (Map) obj3;
                } else if (obj3 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) {
                    this.k = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) obj3).b();
                }
            }
        }
    }

    public int b() {
        return this.b;
    }

    public String c() {
        Map<String, Object> map = this.i;
        if (map == null || !map.containsKey(c.c("116"))) {
            return "";
        }
        String strValueOf = String.valueOf(this.i.get(c.c("116")));
        return (TextUtils.isEmpty(strValueOf) || "null".equalsIgnoreCase(strValueOf)) ? "" : strValueOf;
    }

    public int d() {
        return this.f;
    }

    public int e() {
        return this.h;
    }

    public int f() {
        Map<String, Object> map = this.i;
        return (map == null || map.isEmpty()) ? 1 : 0;
    }

    public int g() {
        return this.e;
    }

    public Map<String, Object> h() {
        return this.k;
    }

    public String i() {
        Map<String, Object> map = this.j;
        if (map == null || !map.containsKey(c.c("114"))) {
            return "";
        }
        String strValueOf = String.valueOf(this.j.get(c.c("114")));
        return (TextUtils.isEmpty(strValueOf) || "null".equalsIgnoreCase(strValueOf)) ? "" : strValueOf;
    }

    public int j() {
        Map<String, Object> map = this.j;
        if (map == null || !map.containsKey(c.c("172"))) {
            return 9377;
        }
        String strValueOf = String.valueOf(this.j.get(c.c("172")));
        if (TextUtils.isEmpty(strValueOf) || "null".equals(strValueOf)) {
            return 9377;
        }
        try {
            return Integer.parseInt(strValueOf);
        } catch (Exception e) {
            q0.b("LogSenderModel", e.getMessage());
            return 9377;
        }
    }

    public int k() {
        return this.g;
    }

    public int a() {
        return this.f7110a;
    }
}
