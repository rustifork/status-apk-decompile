package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.e0;
import com.applovin.impl.n5;
import com.applovin.impl.r7;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.z7;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
class p5 extends n5 {
    private final r7 q;

    class a implements e0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z7 f4941a;

        a(z7 z7Var) {
            this.f4941a = z7Var;
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri != null) {
                this.f4941a.a(uri);
                p5.this.q.b(true);
                return;
            }
            com.applovin.impl.sdk.p pVar = p5.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                p5 p5Var = p5.this;
                p5Var.c.b(p5Var.b, "Failed to cache static companion ad");
            }
        }
    }

    class b implements n5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z7 f4942a;

        b(z7 z7Var) {
            this.f4942a = z7Var;
        }

        @Override // com.applovin.impl.n5.c
        public void a(String str) {
            this.f4942a.a(str);
            p5.this.q.b(true);
        }
    }

    class c implements n5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z7 f4943a;

        c(z7 z7Var) {
            this.f4943a = z7Var;
        }

        @Override // com.applovin.impl.n5.c
        public void a(String str) {
            this.f4943a.a(str);
            p5.this.q.b(true);
        }
    }

    class d implements e0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f8 f4944a;

        d(f8 f8Var) {
            this.f4944a = f8Var;
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri != null) {
                com.applovin.impl.sdk.p pVar = p5.this.c;
                if (com.applovin.impl.sdk.p.a()) {
                    p5 p5Var = p5.this;
                    p5Var.c.a(p5Var.b, "Video file successfully cached into: " + uri);
                }
                this.f4944a.a(uri);
                return;
            }
            com.applovin.impl.sdk.p pVar2 = p5.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                p5 p5Var2 = p5.this;
                p5Var2.c.b(p5Var2.b, "Failed to cache video file: " + this.f4944a);
            }
        }
    }

    class e implements n5.c {
        e() {
        }

        @Override // com.applovin.impl.n5.c
        public void a(String str) {
            if (p5.this.q.isOpenMeasurementEnabled()) {
                str = p5.this.f4823a.g0().a(str, h2.a((AppLovinAdImpl) p5.this.g));
            }
            p5.this.q.c(str);
            com.applovin.impl.sdk.p pVar = p5.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                p5 p5Var = p5.this;
                p5Var.c.a(p5Var.b, "Finish caching HTML template " + p5.this.q.c1() + " for ad #" + p5.this.q.getAdIdNumber());
            }
        }
    }

    public p5(r7 r7Var, com.applovin.impl.sdk.l lVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheVastAd", r7Var, lVar, appLovinAdLoadListener);
        this.q = r7Var;
    }

    private String c(String str) {
        for (String str2 : StringUtils.getRegexMatches(StringUtils.match(str, (String) this.f4823a.a(z4.k5)), 1)) {
            if (!TextUtils.isEmpty(str2)) {
                Uri uriA = a(str2, Collections.emptyList(), false);
                if (uriA != null) {
                    str = str.replace(str2, uriA.toString());
                    this.g.a(uriA.toString(), str2);
                } else if (com.applovin.impl.sdk.p.a()) {
                    this.c.b(this.b, "Failed to cache JavaScript resource: " + str2);
                }
            }
        }
        return str;
    }

    private void k() {
        if (j()) {
            return;
        }
        if (!this.q.o1()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Companion ad caching disabled. Skipping...");
                return;
            }
            return;
        }
        u7 u7VarA1 = this.q.a1();
        if (u7VarA1 == null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "No companion ad provided. Skipping...");
                return;
            }
            return;
        }
        z7 z7VarE = u7VarA1.e();
        if (z7VarE == null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Failed to retrieve non-video resources from companion ad. Skipping...");
                return;
            }
            return;
        }
        Uri uriC = z7VarE.c();
        String string = uriC != null ? uriC.toString() : "";
        String strB = z7VarE.b();
        if (!URLUtil.isValidUrl(string) && !StringUtils.isValidString(strB)) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.k(this.b, "Companion ad does not have any resources attached. Skipping...");
                return;
            }
            return;
        }
        if (z7VarE.d() == z7.a.STATIC) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Caching static companion ad at " + string + "...");
            }
            Uri uriA = a(string, Collections.emptyList(), false);
            if (uriA != null) {
                z7VarE.a(uriA);
                this.q.b(true);
                return;
            } else {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.b(this.b, "Failed to cache static companion ad");
                    return;
                }
                return;
            }
        }
        if (z7VarE.d() != z7.a.HTML) {
            if (z7VarE.d() == z7.a.IFRAME && com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Skip caching of iFrame resource...");
                return;
            }
            return;
        }
        if (!StringUtils.isValidString(string)) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Caching provided HTML for companion ad. No fetch required. HTML: " + strB);
            }
            if (((Boolean) this.f4823a.a(z4.j5)).booleanValue()) {
                strB = c(strB);
            }
            z7VarE.a(a(strB, Collections.emptyList(), this.q));
            this.q.b(true);
            return;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Begin caching HTML companion ad. Fetching from " + string + "...");
        }
        String strC = c(string, null, false);
        if (!StringUtils.isValidString(strC)) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Unable to load companion ad resources from " + string);
            }
        } else {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "HTML fetched. Caching HTML now...");
            }
            z7VarE.a(a(strC, Collections.emptyList(), this.q));
            this.q.b(true);
        }
    }

    private void l() {
        if (j() || !d8.a(this.q)) {
            return;
        }
        String strC1 = this.q.c1();
        if (!StringUtils.isValidString(strC1)) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Unable to load HTML template");
                return;
            }
            return;
        }
        String strA = a(strC1, this.q.S(), this.g);
        if (this.q.isOpenMeasurementEnabled()) {
            strA = this.f4823a.g0().a(strA, h2.a((AppLovinAdImpl) this.g));
        }
        this.q.c(strA);
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Finish caching HTML template " + this.q.c1() + " for ad #" + this.q.getAdIdNumber());
        }
    }

    private void m() {
        f8 f8VarK1;
        Uri uriE;
        if (j()) {
            return;
        }
        if (!this.q.p1()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Video caching disabled. Skipping...");
            }
        } else {
            if (this.q.j1() == null || (f8VarK1 = this.q.k1()) == null || (uriE = f8VarK1.e()) == null) {
                return;
            }
            Uri uriB = b(uriE.toString(), Collections.emptyList(), false);
            if (uriB != null) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.a(this.b, "Video file successfully cached into: " + uriB);
                }
                f8VarK1.a(uriB);
            } else if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Failed to cache video file: " + f8VarK1);
            }
        }
    }

    private c0 n() {
        if (!this.q.o1()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Companion ad caching disabled. Skipping...");
            }
            return null;
        }
        u7 u7VarA1 = this.q.a1();
        if (u7VarA1 == null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "No companion ad provided. Skipping...");
            }
            return null;
        }
        z7 z7VarE = u7VarA1.e();
        if (z7VarE == null) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Failed to retrieve non-video resources from companion ad. Skipping...");
            }
            return null;
        }
        Uri uriC = z7VarE.c();
        String string = uriC != null ? uriC.toString() : "";
        String strB = z7VarE.b();
        if (URLUtil.isValidUrl(string) || StringUtils.isValidString(strB)) {
            if (z7VarE.d() == z7.a.STATIC) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.a(this.b, "Caching static companion ad at " + string + "...");
                }
                return new e0(string, this.q, Collections.emptyList(), false, this.i, this.f4823a, new a(z7VarE));
            }
            if (z7VarE.d() == z7.a.HTML) {
                if (!StringUtils.isValidString(string)) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.a(this.b, "Caching provided HTML for companion ad. No fetch required. HTML: " + strB);
                    }
                    return a(strB, Collections.emptyList(), new c(z7VarE));
                }
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.a(this.b, "Begin caching HTML companion ad. Fetching from " + string + "...");
                }
                String strC = c(string, null, false);
                if (StringUtils.isValidString(strC)) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.a(this.b, "HTML fetched. Caching HTML now...");
                    }
                    return a(strC, Collections.emptyList(), new b(z7VarE));
                }
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.b(this.b, "Unable to load companion ad resources from " + string);
                }
            } else if (z7VarE.d() == z7.a.IFRAME && com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Skip caching of iFrame resource...");
            }
        } else if (com.applovin.impl.sdk.p.a()) {
            this.c.k(this.b, "Companion ad does not have any resources attached. Skipping...");
        }
        return null;
    }

    @Override // com.applovin.impl.n5
    void e() {
        this.q.getAdEventTracker().h();
        super.e();
    }

    protected d0 o() {
        if (!TextUtils.isEmpty(this.q.c1())) {
            return a(this.q.c1(), this.q.S(), new e());
        }
        if (!com.applovin.impl.sdk.p.a()) {
            return null;
        }
        this.c.a(this.b, "Unable to load HTML template");
        return null;
    }

    protected e0 p() {
        f8 f8VarK1;
        Uri uriE;
        if (!this.q.p1()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Video caching disabled. Skipping...");
            }
            return null;
        }
        if (this.q.j1() == null || (f8VarK1 = this.q.k1()) == null || (uriE = f8VarK1.e()) == null) {
            return null;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Caching video file " + f8VarK1 + " creative...");
        }
        return a(uriE.toString(), Collections.emptyList(), false, new d(f8VarK1));
    }

    @Override // com.applovin.impl.n5, java.lang.Runnable
    public void run() {
        super.run();
        boolean zY0 = this.q.y0();
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Begin caching for VAST " + (zY0 ? "streaming " : "") + "ad #" + this.g.getAdIdNumber() + "...");
        }
        if (zY0) {
            if (!((Boolean) this.f4823a.a(z4.J0)).booleanValue()) {
                if (this.q.m1()) {
                    e();
                }
                r7.c cVarD1 = this.q.d1();
                r7.c cVar = r7.c.COMPANION_AD;
                if (cVarD1 == cVar) {
                    k();
                    l();
                } else {
                    m();
                }
                if (!this.q.m1()) {
                    e();
                }
                if (this.q.d1() == cVar) {
                    m();
                } else {
                    k();
                    l();
                }
            } else if (this.q.m1()) {
                e();
                ArrayList arrayList = new ArrayList();
                c0 c0VarN = n();
                if (c0VarN != null) {
                    arrayList.add(c0VarN);
                }
                d0 d0VarO = o();
                if (d0VarO != null) {
                    arrayList.add(d0VarO);
                }
                e0 e0VarP = p();
                if (e0VarP != null) {
                    arrayList.add(e0VarP);
                }
                a(arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (this.q.d1() == r7.c.COMPANION_AD) {
                    c0 c0VarN2 = n();
                    if (c0VarN2 != null) {
                        arrayList2.add(c0VarN2);
                    }
                    d0 d0VarO2 = o();
                    if (d0VarO2 != null) {
                        arrayList2.add(d0VarO2);
                    }
                    a(arrayList2);
                    e();
                    e0 e0VarP2 = p();
                    if (e0VarP2 != null) {
                        arrayList3.add(e0VarP2);
                    }
                    a(arrayList3);
                } else {
                    e0 e0VarP3 = p();
                    if (e0VarP3 != null) {
                        arrayList2.add(e0VarP3);
                    }
                    a(arrayList2);
                    e();
                    c0 c0VarN3 = n();
                    if (c0VarN3 != null) {
                        arrayList3.add(c0VarN3);
                    }
                    d0 d0VarO3 = o();
                    if (d0VarO3 != null) {
                        arrayList3.add(d0VarO3);
                    }
                    a(arrayList3);
                }
            }
        } else if (((Boolean) this.f4823a.a(z4.J0)).booleanValue()) {
            ArrayList arrayList4 = new ArrayList();
            c0 c0VarN4 = n();
            if (c0VarN4 != null) {
                arrayList4.add(c0VarN4);
            }
            e0 e0VarP4 = p();
            if (e0VarP4 != null) {
                arrayList4.add(e0VarP4);
            }
            d0 d0VarO4 = o();
            if (d0VarO4 != null) {
                arrayList4.add(d0VarO4);
            }
            a(arrayList4);
            e();
        } else {
            k();
            m();
            l();
            e();
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Finished caching VAST ad #" + this.q.getAdIdNumber());
        }
        this.q.n1();
        i();
    }

    @Override // com.applovin.impl.n5
    void a(int i) {
        this.q.getAdEventTracker().f();
        super.a(i);
    }
}
