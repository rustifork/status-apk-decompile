package com.ironsource.adqualitysdk.sdk.i;

import com.hyprmx.android.sdk.core.DependencyHolder;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ꮠ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0789 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0758 f2143;

    public C0789(C0758 c0758) {
        this.f2143 = c0758;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0758 c0758 = this.f2143;
        DependencyHolder dependencyHolder = (DependencyHolder) arrayList.get(0);
        c0758.getClass();
        return dependencyHolder.getDistributorId();
    }
}
