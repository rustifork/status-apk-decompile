package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ڌ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0673 implements InterfaceC0877 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ List f1791;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f1792;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f1793;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1263 f1794;

    public C0673(C1263 c1263, C0903 c0903, C1212 c1212, List list) {
        this.f1794 = c1263;
        this.f1793 = c0903;
        this.f1792 = c1212;
        this.f1791 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0877
    /* JADX INFO: renamed from: ﾒ */
    public final boolean mo10780(InterfaceC0880 interfaceC0880) {
        C0520 c0520 = this.f1794.f3866;
        C0903 c0903 = this.f1793;
        C1212 c1212 = this.f1792;
        List list = this.f1791;
        AbstractC0581 abstractC0581 = c0520.f1228;
        if (abstractC0581 != null && !abstractC0581.mo10933(interfaceC0880)) {
            return false;
        }
        if (c0520.f1227 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, interfaceC0880);
        C1143 c1143 = c0520.f1227;
        c1143.getClass();
        return c1143.m11251(c0903, c0903.f2477, c1212, arrayList).m11168();
    }
}
