package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4247pf {
    public final InterfaceC4252pk A00;
    public final String A01;
    public final Collection<C4261pu> A02;
    public final Collection<C4261pu> A03;
    public final List<Rect> A04;

    public C4247pf(String str, InterfaceC4252pk interfaceC4252pk, List<Rect> rects, Collection<C4261pu> collection, Collection<C4261pu> collection2) {
        this.A01 = str;
        this.A00 = interfaceC4252pk;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
