package com.ironsource.adqualitysdk.sdk.i;

import com.vungle.warren.model.Placement;
import com.vungle.warren.persistence.Repository;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5080q0 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C5089v0 f531;

    public C5080q0(C5089v0 c5089v0) {
        this.f531 = c5089v0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C5089v0 c5089v0 = this.f531;
        Repository repository = (Repository) arrayList.get(0);
        String str = (String) arrayList.get(1);
        c5089v0.getClass();
        return (Placement) repository.load(str, Placement.class).get();
    }
}
