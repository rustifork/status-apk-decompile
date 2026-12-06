package com.applovin.impl;

import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class v1 implements a.InterfaceC0187a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.l f5101a;
    private final Map b = new HashMap();
    private final Object c = new Object();

    public v1(com.applovin.impl.sdk.l lVar) {
        this.f5101a = lVar;
    }

    public void a(e3 e3Var) {
        if (y3.b(e3Var)) {
            if (!this.f5101a.f().a(e3Var, this)) {
                this.f5101a.Z().destroyAd(e3Var);
                return;
            }
            synchronized (this.c) {
                String adUnitId = e3Var.getAdUnitId();
                List arrayList = (List) this.b.get(adUnitId);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.b.put(adUnitId, arrayList);
                }
                double dH = e3Var.H();
                int i = 0;
                while (i < arrayList.size() && dH <= ((e3) arrayList.get(i)).H()) {
                    i++;
                }
                arrayList.add(i, e3Var);
                if (arrayList.size() > ((Integer) this.f5101a.a(t3.H8)).intValue()) {
                    e3 e3Var2 = (e3) arrayList.remove(arrayList.size() - 1);
                    this.f5101a.f().a(e3Var2);
                    this.f5101a.Z().destroyAd(e3Var2);
                    this.f5101a.R().a(f2.I0, e3Var2);
                }
            }
        }
    }

    public void b(e3 e3Var) {
        synchronized (this.c) {
            List list = (List) this.b.get(e3Var.getAdUnitId());
            if (CollectionUtils.isEmpty(list)) {
                return;
            }
            list.remove(e3Var);
            this.f5101a.f().a(e3Var);
        }
    }

    @Override // com.applovin.impl.sdk.a.InterfaceC0187a
    public void onAdExpired(u1 u1Var) {
        e3 e3Var = (e3) u1Var;
        this.f5101a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.f5101a.Q().a("FailoverAdCacheManager", "Failover ad expired for ad unit: " + e3Var.getAdUnitId() + ". Removing from cache");
        }
        b(e3Var);
        this.f5101a.Z().destroyAd(e3Var);
        this.f5101a.R().a(f2.H0, e3Var);
    }

    public e3 a(String str) {
        synchronized (this.c) {
            List list = (List) this.b.get(str);
            if (CollectionUtils.isEmpty(list)) {
                return null;
            }
            return (e3) list.get(0);
        }
    }
}
