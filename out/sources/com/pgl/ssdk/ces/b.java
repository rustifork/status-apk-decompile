package com.pgl.ssdk.ces;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.moloco.sdk.BidRequest;
import com.pgl.ssdk.a0;
import com.pgl.ssdk.b0;
import com.pgl.ssdk.c0;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.d0;
import com.pgl.ssdk.e0;
import com.pgl.ssdk.e1;
import com.pgl.ssdk.f;
import com.pgl.ssdk.f0;
import com.pgl.ssdk.g0;
import com.pgl.ssdk.h0;
import com.pgl.ssdk.i0;
import com.pgl.ssdk.j0;
import com.pgl.ssdk.k0;
import com.pgl.ssdk.l0;
import com.pgl.ssdk.m0;
import com.pgl.ssdk.n0;
import com.pgl.ssdk.q0;
import com.pgl.ssdk.u;
import com.pgl.ssdk.v;
import com.pgl.ssdk.v0;
import com.pgl.ssdk.w;
import com.pgl.ssdk.w0;
import com.pgl.ssdk.x;
import com.pgl.ssdk.x0;
import com.pgl.ssdk.y;
import com.pgl.ssdk.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f9857a = null;
    private static boolean b = false;
    private static Map<String, Object> c = null;
    private static int d = 1;
    private static v0.a e;
    public Context g;
    private String h;
    private int i;
    private String j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f9858n;
    public boolean f = false;
    private String k = null;
    private String l = null;
    private boolean m = false;
    private boolean o = false;
    public int p = 2;
    public boolean q = true;

    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.b(z.b());
        }
    }

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.b$b, reason: collision with other inner class name */
    class RunnableC1653b implements Runnable {
        RunnableC1653b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.c();
            } catch (Throwable unused) {
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k0.a(b.this.g).a();
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.b(b.this.g);
        }
    }

    private b(Context context, String str) {
        this.g = context;
        this.h = str;
    }

    public static b a(Context context, String str, int i, int i2, String str2) {
        if (f9857a == null) {
            synchronized (b.class) {
                if (f9857a == null) {
                    if (context == null) {
                        context = b0.a().getApplicationContext();
                    }
                    if (context == null) {
                        d = 4;
                        return null;
                    }
                    a(i);
                    v0.a aVarB = v0.b(context, "nms");
                    if (aVarB != null) {
                        d = aVarB.f9891a;
                        e = aVarB;
                        return null;
                    }
                    b bVar = new b(context, str);
                    f9857a = bVar;
                    bVar.i = i2;
                    f9857a.j = str2;
                    f9857a.b(context);
                    f9857a.d(a(context));
                    z.c(context);
                    d = 0;
                    q0.b(new a());
                }
            }
        }
        return f9857a;
    }

    private void b(Context context) {
        if (context == null || b) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, "1");
            com.pgl.ssdk.ces.a.meta(102, null, this.h);
            com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.i));
            com.pgl.ssdk.ces.a.meta(105, null, new StringBuilder().append(b0.h(context)).toString());
            com.pgl.ssdk.ces.a.meta(152, null, b0.i(context));
            com.pgl.ssdk.ces.a.meta(153, null, b0.d(context));
            com.pgl.ssdk.ces.a.meta(106, null, b0.f(context));
            com.pgl.ssdk.ces.a.meta(107, null, b0.e(context));
            com.pgl.ssdk.ces.a.meta(108, null, b0.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, b0.d());
            com.pgl.ssdk.ces.a.meta(110, null, b0.c());
            com.pgl.ssdk.ces.a.meta(BidRequest.SdkBidRequest.Imp.Native.NativeRequest.EventTrackers.EventType.CUSTOM_ACTION_15_VALUE, null, this.j);
            b = true;
        } catch (Throwable unused) {
        }
    }

    public static String c() {
        if (h() != null) {
            return h().h;
        }
        return null;
    }

    public static String d() {
        if (h() != null) {
            return h().k;
        }
        return null;
    }

    public static String f() {
        b bVarH = h();
        if (bVarH == null || !bVarH.m || TextUtils.isEmpty(bVarH.l)) {
            return null;
        }
        return bVarH.l;
    }

    public static int g() {
        return d;
    }

    public static b h() {
        return f9857a;
    }

    public static v0.a i() {
        return e;
    }

    public long e() {
        return z.a(this.g);
    }

    public String j() {
        return z.c();
    }

    public String k() {
        return e1.a();
    }

    public void l() {
        this.o = true;
        e1.a(this.g, this.h);
        a("Start", (Map<String, Object>) null);
    }

    private void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f9858n = str;
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.l)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.l = str;
            e1.b();
        }
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.k)) {
            this.k = str;
            com.pgl.ssdk.ces.a.meta(103, null, str);
            e1.b();
        }
    }

    public void b() {
        q0.b(new d());
    }

    private static String a(Context context) {
        String strA = w0.a(context, "iid");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String string = UUID.randomUUID().toString();
        w0.b(context, "iid", string);
        return string;
    }

    public static void a(int i) {
        m0.a(i);
    }

    public void a(String str, String str2, String str3, String str4) {
        b(str2);
        c(str4);
        try {
            l();
        } catch (Throwable unused) {
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) com.pgl.ssdk.ces.a.meta(224, this.g, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            map.put("X-Armors", str2);
        }
        return map;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            long j = "Start".equals(str) ? 10000L : 0L;
            Handler handlerB = q0.b();
            if (handlerB != null) {
                handlerB.postDelayed(new n0(this.g, 222, new Object[]{str, map}), j);
                if (this.q && "Start".equals(str)) {
                    handlerB.postDelayed(new RunnableC1653b(), j * 2);
                }
            }
            a();
            z.a();
        } catch (Throwable unused) {
        }
    }

    public Object a(int i, Object obj) {
        if (i == 123) {
            return f0.a(this.g);
        }
        if (i == 121) {
            return d0.a();
        }
        if (i == 122) {
            return d0.b();
        }
        if (i == 126) {
            return d0.b(this.g);
        }
        if (i == 128) {
            return d0.c(this.g);
        }
        if (i == 120) {
            return c0.c();
        }
        if (i == 124) {
            return g0.c(this.g);
        }
        if (i == 130) {
            return g0.a(this.g);
        }
        if (i == 145) {
            return h0.b(this.g);
        }
        if (i == 125) {
            return g0.b(this.g);
        }
        if (i == 129) {
            return e0.e(this.g);
        }
        if (i == 141) {
            return e0.d(this.g);
        }
        if (i == 134) {
            return j0.a(this.g).b();
        }
        if (i == 140) {
            return k0.a(this.g).e();
        }
        if (i == 144) {
            return k0.a(this.g).d();
        }
        if (i == 133) {
            return a(obj);
        }
        if (i == 135) {
            return v.f();
        }
        if (i == 201) {
            return d0.a(this.g);
        }
        if (i == 202) {
            return d0.c();
        }
        if (i == 236) {
            return x0.a((String) obj);
        }
        if (i == 142) {
            return b0.g(this.g);
        }
        if (i == 143) {
            return h0.a(this.g);
        }
        if (i == 146) {
            try {
                return v.b();
            } catch (Throwable unused) {
                return null;
            }
        }
        if (i == 147) {
            return Boolean.valueOf(b0.j(this.g));
        }
        if (i == 148) {
            return u.b(this.g);
        }
        if (i == 149) {
            return w.a(this.g);
        }
        if (i == 150) {
            return Integer.valueOf(x.a());
        }
        if (i == 151) {
            return w.c();
        }
        if (i == 161) {
            return Boolean.valueOf(v.g());
        }
        if (i == 169) {
            return Boolean.valueOf(a0.b(this.g));
        }
        if (i == 170) {
            return Integer.valueOf(y.b((String) obj));
        }
        if (i == 203) {
            return b0.b();
        }
        return null;
    }

    public void a(MotionEvent motionEvent) {
        y.a(motionEvent, this.g);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void a(Map<String, Object> map) {
        byte b2;
        if (map != null) {
            if (!map.isEmpty()) {
                try {
                    for (String str : map.keySet()) {
                        Object obj = map.get(str);
                        if (obj != null) {
                            switch (str.hashCode()) {
                                case -2021683300:
                                    b2 = str.equals(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST) ? (byte) 2 : (byte) -1;
                                    break;
                                case -1195280656:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR)) {
                                        b2 = 5;
                                        break;
                                    }
                                    break;
                                case 156851746:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS)) {
                                        b2 = 3;
                                        break;
                                    }
                                    break;
                                case 398905722:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ)) {
                                        b2 = 0;
                                        break;
                                    }
                                    break;
                                case 485444716:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC)) {
                                        b2 = 4;
                                        break;
                                    }
                                    break;
                                case 500804551:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_IPV6)) {
                                        b2 = 1;
                                        break;
                                    }
                                    break;
                                default:
                                    break;
                            }
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 != 3) {
                                            if (b2 != 4) {
                                                if (b2 != 5) {
                                                    continue;
                                                } else if (obj instanceof String) {
                                                    a((String) obj);
                                                }
                                            } else if (obj instanceof String) {
                                                m0.b((String) obj);
                                            }
                                        } else if (obj instanceof Set) {
                                            try {
                                                Set set = (Set) obj;
                                                com.pgl.ssdk.ces.a.meta(165, null, Boolean.valueOf(set.contains("boot")));
                                                com.pgl.ssdk.ces.a.meta(166, null, Boolean.valueOf(set.contains("mnc")));
                                                com.pgl.ssdk.ces.a.meta(167, null, Boolean.valueOf(set.contains("mcc")));
                                                com.pgl.ssdk.ces.a.meta(168, null, Boolean.valueOf(set.contains("gaid")));
                                                this.m = set.contains("gaid");
                                            } catch (Throwable unused) {
                                            }
                                        }
                                    } else if (obj instanceof String) {
                                        m0.a((String) obj);
                                    }
                                } else if (obj instanceof String) {
                                    String str2 = (String) obj;
                                    if (!TextUtils.isEmpty(str2)) {
                                        l0.a(str2);
                                    }
                                }
                            } else if (obj instanceof String) {
                                String strA = i0.a((String) obj);
                                if (!TextUtils.isEmpty(strA)) {
                                    com.pgl.ssdk.ces.a.meta(159, null, strA);
                                }
                            }
                        }
                    }
                    if (c == null) {
                        c = new HashMap();
                    }
                    c.putAll(map);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(String str) {
        byte b2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                int iHashCode = next.hashCode();
                if (iHashCode != -93508180) {
                    if (iHashCode != 449342513) {
                        if (iHashCode != 944591168) {
                            b2 = (iHashCode == 1286849298 && next.equals("app_switch")) ? (byte) 2 : (byte) -1;
                        } else if (next.equals("report_ratio")) {
                            b2 = 1;
                        }
                    } else if (next.equals("craw_ratio")) {
                        b2 = 3;
                    }
                } else if (next.equals("autoctl_detect_enable")) {
                    b2 = 0;
                }
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 != 2) {
                            if (b2 == 3 && (obj instanceof Integer) && ((Integer) obj).intValue() > 0) {
                                f.b = ((Integer) obj).intValue();
                            }
                        } else if (obj instanceof Boolean) {
                            this.q = ((Boolean) obj).booleanValue();
                        }
                    } else if ((obj instanceof Integer) && ((Integer) obj).intValue() > 0) {
                        this.p = ((Integer) obj).intValue();
                    }
                } else if (obj instanceof Boolean) {
                    j0.b = ((Boolean) obj).booleanValue();
                }
            }
        } catch (JSONException unused) {
        }
    }

    private String a(Object obj) {
        Map<String, Object> map;
        if (!(obj instanceof String) || !"Start".equals((String) obj) || (map = c) == null || map.isEmpty()) {
            return "{}";
        }
        try {
            return new JSONObject(c).toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public void a() {
        q0.b(new c());
    }
}
