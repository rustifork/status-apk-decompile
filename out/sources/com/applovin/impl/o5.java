package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.e0;
import com.applovin.impl.n5;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class o5 extends n5 {
    private final com.applovin.impl.sdk.ad.a q;
    private boolean r;
    private boolean s;

    class a implements e0.a {
        a() {
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri != null) {
                o5.this.q.g1();
                o5.this.q.a(uri);
            }
        }
    }

    class b implements n5.c {
        b() {
        }

        @Override // com.applovin.impl.n5.c
        public void a(String str) {
            o5.this.q.c(o5.this.c(str));
            o5.this.q.b(true);
            com.applovin.impl.sdk.p pVar = o5.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                o5 o5Var = o5.this;
                o5Var.c.a(o5Var.b, "Finish caching non-video resources for ad #" + o5.this.q.getAdIdNumber());
            }
            o5 o5Var2 = o5.this;
            o5Var2.c.f(o5Var2.b, "Ad updated with cachedHTML = " + o5.this.q.a1());
        }
    }

    public o5(com.applovin.impl.sdk.ad.a aVar, com.applovin.impl.sdk.l lVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheAppLovinAd", aVar, lVar, appLovinAdLoadListener);
        this.q = aVar;
    }

    private void k() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Caching non-optional HTML resources...");
        }
        this.q.c(c(a(this.q.a1(), this.q.S(), this.q)));
        this.q.b(true);
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Finish caching non-optional HTML resources for ad #" + this.q.getAdIdNumber());
        }
        this.c.f(this.b, "Ad HTML updated to reference locally cached non-optional resources = " + this.q.a1());
    }

    private void l() {
        Uri uriB;
        if (j() || (uriB = b(this.q.e1())) == null) {
            return;
        }
        this.q.g1();
        this.q.a(uriB);
    }

    private d0 m() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Caching HTML resources...");
        }
        return a(this.q.a1(), this.q.S(), new b());
    }

    private e0 n() {
        return a(this.q.e1(), new a());
    }

    private void o() {
        List<String> listH = this.q.H();
        if (CollectionUtils.isEmpty(listH)) {
            return;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Caching optional HTML resources...");
        }
        String strA1 = this.q.a1();
        for (String str : listH) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Caching optional resource: " + str);
            }
            int iA = this.f4823a.I().a(str, this.g);
            Map mapA = h2.a((AppLovinAdImpl) this.g);
            String strA = this.f4823a.I().a(com.applovin.impl.sdk.l.p(), str, this.q.getCachePrefix(), this.q.S(), true, true, iA, this.i, mapA);
            if (StringUtils.isValidString(strA)) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.a(this.b, "Updating HTML with cached optional resource: " + strA);
                }
                this.q.a(strA, str);
                strA1 = strA1.replace(str, strA);
                this.q.c(strA1);
            } else {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.b(this.b, "Failed to cache optional resource: " + str);
                }
                a(str, "cacheOptionalHtmlResource", mapA);
            }
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Finish caching optional HTML resources for ad #" + this.q.getAdIdNumber());
        }
    }

    public void b(boolean z) {
        this.s = z;
    }

    public void c(boolean z) {
        this.r = z;
    }

    @Override // com.applovin.impl.n5, java.lang.Runnable
    public void run() {
        super.run();
        boolean zY0 = this.q.y0();
        boolean z = this.s;
        if (zY0 || z) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Begin caching for streaming ad #" + this.q.getAdIdNumber() + "...");
            }
            if (((Boolean) this.f4823a.a(z4.J0)).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                if (!zY0) {
                    e();
                    d0 d0VarM = m();
                    if (d0VarM != null) {
                        arrayList.add(d0VarM);
                    }
                } else if (this.r) {
                    e();
                    d0 d0VarM2 = m();
                    if (d0VarM2 != null) {
                        arrayList.add(d0VarM2);
                    }
                    e0 e0VarN = n();
                    if (e0VarN != null) {
                        arrayList.add(e0VarN);
                    }
                } else {
                    d0 d0VarM3 = m();
                    if (d0VarM3 != null) {
                        a(Arrays.asList(d0VarM3));
                    }
                    e();
                    e0 e0VarN2 = n();
                    if (e0VarN2 != null) {
                        arrayList.add(e0VarN2);
                    }
                }
                a(arrayList);
                e();
            } else if (zY0) {
                if (this.r) {
                    e();
                }
                k();
                if (!this.r) {
                    e();
                }
                l();
            } else {
                e();
                k();
            }
        } else {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Begin processing for non-streaming ad #" + this.q.getAdIdNumber() + "...");
            }
            if (((Boolean) this.f4823a.a(z4.J0)).booleanValue()) {
                ArrayList arrayList2 = new ArrayList();
                d0 d0VarM4 = m();
                if (d0VarM4 != null) {
                    arrayList2.add(d0VarM4);
                }
                e0 e0VarN3 = n();
                if (e0VarN3 != null) {
                    arrayList2.add(e0VarN3);
                }
                a(arrayList2);
                e();
                o();
            } else {
                k();
                l();
                e();
                o();
            }
        }
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(String str) {
        if (q7.j(com.applovin.impl.sdk.l.p())) {
            str = q7.c(str);
        }
        if (!this.q.isOpenMeasurementEnabled()) {
            return str;
        }
        return this.f4823a.g0().a(str, h2.a((AppLovinAdImpl) this.g));
    }
}
