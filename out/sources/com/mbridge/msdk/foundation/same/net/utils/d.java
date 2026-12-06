package com.mbridge.msdk.foundation.same.net.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.tracker.network.toolbox.h;
import com.mbridge.msdk.tracker.network.toolbox.i;
import com.mbridge.msdk.tracker.p;
import com.mbridge.msdk.tracker.u;
import com.mbridge.msdk.tracker.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: RequestUrlUtil.java */
/* JADX INFO: loaded from: classes13.dex */
public class d {
    public String A;
    private String B;
    public String C;
    public String D;
    private String E;
    public String F;
    private String G;
    public String H;
    private String I;
    public String J;
    public String K;
    private String L;
    public String M;
    private String N;
    public String O;
    private String P;
    public String Q;
    public String R;
    private String S;
    public String T;
    public String U;
    private String V;
    public String W;
    public String X;
    private String Y;
    public String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7482a;
    private String a0;
    public String b;
    public String b0;
    public String c;
    private String c0;
    public String d;
    public String d0;
    public String e;
    private boolean e0;
    public String f;
    private int f0;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7483n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public int t;
    public ArrayList<String> u;
    public int v;
    public int w;
    public ArrayList<String> x;
    public String y;
    private String z;

    /* JADX INFO: compiled from: RequestUrlUtil.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f7484a = new d();
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("(https|http)://[-A-Za-z0-9{}+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]").matcher(str.trim()).matches();
    }

    private void b() {
        this.M = this.f + this.L;
    }

    private void c() {
        this.A = this.y + this.z;
        this.H = this.y + this.G;
        i.b().f(this.y);
    }

    public static d h() {
        return b.f7484a;
    }

    public void d(int i) {
        this.f0 = i;
    }

    public void e() {
        this.Q = this.i + this.P;
        this.C = this.i + this.B;
        this.T = this.i + this.S;
        this.J = this.i + this.I;
        this.W = this.i + this.V;
    }

    public void f() {
        this.R = this.m + this.P;
        this.D = this.m + this.B;
        this.U = this.m + this.S;
        this.K = this.m + this.I;
        this.X = this.m + this.V;
    }

    public boolean g() {
        try {
            if (this.s) {
                ArrayList<String> arrayList = this.x;
                if (arrayList != null && this.w <= arrayList.size() - 1) {
                    if (!a(this.x.get(this.w))) {
                        this.m = this.x.get(this.w);
                        f();
                    }
                    return true;
                }
            } else {
                ArrayList<String> arrayList2 = this.u;
                if (arrayList2 != null && this.v <= arrayList2.size() - 1) {
                    this.i = this.u.get(this.v);
                    e();
                    return true;
                }
            }
            if (this.r) {
                this.v = 0;
                this.w = 0;
            }
            return false;
        } catch (Throwable th) {
            q0.a("RequestUrlUtil", th.getMessage());
            return false;
        }
    }

    public int i() {
        return this.f0;
    }

    public void j() {
        HashMap<String, String> mapE;
        g gVarF = com.mbridge.msdk.setting.i.b().f(com.mbridge.msdk.foundation.controller.c.n().b());
        if (gVarF != null) {
            com.mbridge.msdk.setting.a aVarJ = gVarF.j();
            if (aVarJ != null) {
                this.l = aVarJ.f();
                this.p = aVarJ.g();
                this.h = aVarJ.e();
                a();
            }
            com.mbridge.msdk.setting.d dVarA = gVarF.A();
            if (dVarA != null) {
                this.k = dVarA.d();
                this.o = dVarA.e();
                this.f = dVarA.c();
                b();
                a(gVarF);
            }
            this.s = gVarF.t0() == 2;
            this.t = gVarF.t0();
            a(!gVarF.b(2));
            if (gVarF.E() != null && gVarF.E().size() > 0 && (mapE = gVarF.E()) != null && mapE.size() > 0) {
                if (mapE.containsKey("v") && !TextUtils.isEmpty(mapE.get("v")) && a(mapE.get("v"))) {
                    this.e = mapE.get("v");
                    d();
                }
                if (mapE.containsKey(CampaignEx.JSON_KEY_HB) && !TextUtils.isEmpty(mapE.get(CampaignEx.JSON_KEY_HB)) && a(mapE.get(CampaignEx.JSON_KEY_HB))) {
                    this.y = mapE.get(CampaignEx.JSON_KEY_HB);
                    c();
                }
                if (mapE.containsKey("lg") && !TextUtils.isEmpty(mapE.get("lg"))) {
                    String str = mapE.get("lg");
                    if (a(str)) {
                        this.d = str;
                    } else {
                        this.j = str;
                    }
                }
                if (mapE.containsKey("lgt") && !TextUtils.isEmpty(mapE.get("lgt"))) {
                    String str2 = mapE.get("lgt");
                    if (a(str2)) {
                        String strB = b(str2);
                        if (!TextUtils.isEmpty(strB)) {
                            this.j = strB;
                        }
                    } else {
                        this.j = str2;
                    }
                }
            }
            String strV = gVarF.v();
            if (!TextUtils.isEmpty(strV)) {
                this.i = strV;
                e();
                this.u.add(0, strV);
            }
            String strW = gVarF.w();
            if (TextUtils.isEmpty(strW)) {
                return;
            }
            this.m = strW;
            f();
            this.x.add(0, strW);
        }
    }

    private d() {
        this.f7482a = "RequestUrlUtil";
        this.b = DomainNameUtils.getInstance().DEFAULT_HOST_APPLETS;
        this.c = DomainNameUtils.getInstance().DEFAULT_CDN_SPARE_SETTING_URL;
        this.d = DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS;
        this.e = DomainNameUtils.getInstance().DEFAULT_HOST_API;
        this.f = DomainNameUtils.getInstance().DEFAULT_HOST_MONITOR_DEFAULT;
        this.g = DomainNameUtils.getInstance().DEFAULT_HOST_PRIVACY;
        this.h = DomainNameUtils.getInstance().DEFAULT_HOST_REVENUE_DEFAULT;
        this.i = DomainNameUtils.getInstance().DEFAULT_HOST_SETTING;
        this.j = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_ANALYTICS;
        this.k = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_MONITOR;
        this.l = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_REVENUE;
        this.m = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_SETTING;
        this.f7483n = 9377;
        this.o = 9377;
        this.p = 9988;
        this.q = 9377;
        this.r = false;
        this.s = false;
        this.t = 1;
        this.u = DomainNameUtils.getInstance().SPARE_SETTING_HOST;
        this.v = 0;
        this.w = 0;
        this.x = DomainNameUtils.getInstance().SPARE_TCP_SETTING_HOST;
        this.y = DomainNameUtils.getInstance().DEFAULT_HB_HOST;
        this.z = "/bid";
        this.A = this.y + this.z;
        this.B = "/sdk/customid";
        this.C = this.i + this.B;
        this.D = this.m + this.B;
        this.E = "/image";
        this.F = this.e + this.E;
        this.G = "/load";
        this.H = this.y + this.G;
        this.I = "/mapping";
        this.J = this.i + this.I;
        this.K = this.m + this.I;
        this.L = "";
        this.M = this.h + this.L;
        this.N = "/batchPaidEvent";
        this.O = this.h + this.N;
        this.P = "/setting";
        this.Q = this.i + this.P;
        this.R = this.m + this.P;
        this.S = "/rewardsetting";
        this.T = this.i + this.S;
        this.U = this.m + this.S;
        this.V = "/appwall/setting";
        this.W = this.i + this.V;
        this.X = this.m + this.V;
        this.Y = "/openapi/ad/v3";
        this.Z = this.e + this.Y;
        this.a0 = "/openapi/ad/v4";
        this.b0 = this.e + this.a0;
        this.c0 = "/openapi/ad/v5";
        this.d0 = this.e + this.c0;
        this.e0 = true;
        this.f0 = 0;
    }

    private String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Uri.parse(str).getHost();
        } catch (Throwable th) {
            q0.b("RequestUrlUtil", th.getMessage());
            return "";
        }
    }

    private void d() {
        this.Z = this.e + this.Y;
        this.b0 = this.e + this.a0;
        this.d0 = this.e + this.c0;
        this.F = this.e + this.E;
    }

    public void c(int i) {
        this.q = i;
    }

    public String a(String str, int i) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("_");
                if (strArrSplit.length > 1) {
                    return a(true, strArrSplit[1]);
                }
                return a(true, "");
            }
        } catch (Exception e) {
            q0.b("RequestUrlUtil", e.getMessage());
        }
        return i % 2 == 0 ? this.d0 : this.Z;
    }

    public void b(int i) {
        this.f7483n = i;
    }

    public String a(boolean z, String str) {
        if (z) {
            if (this.H.contains("{}") && !TextUtils.isEmpty(str)) {
                return this.H.replace("{}", str + "-");
            }
            return this.H.replace("{}", "");
        }
        return this.A.replace("{}", "");
    }

    public void a(boolean z) {
        this.e0 = z;
    }

    private void a() {
        this.O = this.h + this.N;
    }

    private void a(g gVar) {
        com.mbridge.msdk.setting.d dVarA;
        if (gVar == null || (dVarA = gVar.A()) == null || dVarA.a() == 1) {
            return;
        }
        int iB = s0.a().b("monitor", "type", s0.a().b("t_r_t", 1));
        if (iB != 0 && iB != 1) {
            iB = 0;
        }
        u.a().a(com.mbridge.msdk.foundation.controller.c.n().d(), new x.b().a(new com.mbridge.msdk.foundation.same.report.d()).a(new n()).a(iB, a(iB)).a(s0.a().b("t_m_e_t", 604800000)).b(s0.a().b("t_m_e_s", 50)).d(s0.a().b("t_m_r_c", 50)).c(s0.a().b("t_m_t", 15000)).e(s0.a().b("t_m_r_t_s", 1)).a(), dVarA.b() * 1000, com.mbridge.msdk.foundation.same.report.c.b());
    }

    private p a(int i) {
        if (i == 1) {
            return new p(new m((byte) 2), h().k, h().o);
        }
        return new p(new h(), h().M, 0);
    }
}
