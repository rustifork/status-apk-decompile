package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3725gQ implements PZ {
    public final /* synthetic */ C25886k A00;
    public final /* synthetic */ PU A01;

    public C3725gQ(C25886k c25886k, PU pu) {
        this.A00 = c25886k;
        this.A01 = pu;
    }

    @Override // com.facebook.ads.redexgen.core.PZ
    public final Object A58(int i) {
        PS compatInfo = this.A01.A00(i);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.core.PZ
    public final List<Object> A6Q(String str, int i) {
        List<PS> listA03 = this.A01.A03(str, i);
        if (listA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int infoCount = listA03.size();
        for (int i2 = 0; i2 < infoCount; i2++) {
            arrayList.add(listA03.get(i2).A0M());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.core.PZ
    public final Object A6R(int i) {
        PS compatInfo = this.A01.A01(i);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.core.PZ
    public final boolean AGB(int i, int i2, Bundle bundle) {
        return this.A01.A04(i, i2, bundle);
    }
}
