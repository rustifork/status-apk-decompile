package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ب, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0647 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0626 f1754;

    public C0647(C0626 c0626) {
        this.f1754 = c0626;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean zMo11179;
        C1202 c1202;
        C0530 c0530 = this.f1754.f1590.f1569;
        if (c0530 != null && (c1202 = c0530.f1254) != null) {
            c1202.f3670 = true;
            HashMap map = c1202.f3676.f1405.f1255;
            Iterator it = ((map == null || map.isEmpty()) ? new ArrayList() : new ArrayList(map.values())).iterator();
            while (true) {
                if (!it.hasNext()) {
                    c1202.m11284(false);
                    break;
                }
                EnumC0597 enumC0597 = ((C0595) it.next()).f1521;
                if (enumC0597 == EnumC0597.f1535 || enumC0597 == EnumC0597.f1534 || enumC0597 == EnumC0597.f1536) {
                    break;
                }
            }
        }
        synchronized (this.f1754.f1590) {
            zMo11179 = AbstractC1094.m11178().mo11179();
        }
        if (zMo11179) {
            C0617.m10949(this.f1754.f1590);
        }
    }
}
