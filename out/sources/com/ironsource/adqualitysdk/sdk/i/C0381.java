package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ĩ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0381 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0378 f798;

    public C0381(C0378 c0378) {
        this.f798 = c0378;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean z;
        C0378 c0378 = this.f798;
        if (c0378.f795) {
            C0617 c0617 = c0378.f790.f4048;
            Context context = c0378.f794;
            C0458 c0458 = new C0458(this);
            if (c0617.f1578.get()) {
                return;
            }
            C5082s.f537 = AbstractC1094.m11178().mo11187();
            AbstractC0836.f2273 = AbstractC1094.m11178().mo11188();
            synchronized (c0617) {
                z = c0617.f1577;
            }
            if (z) {
                AbstractC5073n.m10815(new C0712(c0458));
                return;
            }
            String str = AbstractC0901.f2470;
            ArrayList<String> arrayList = new ArrayList(AbstractC0901.f2468.keySet());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str2 : arrayList) {
                List<AbstractC0464> list = (List) AbstractC0901.f2468.get(str2);
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (AbstractC0464 abstractC0464 : list) {
                        if (AbstractC0901.m11053(abstractC0464)) {
                            arrayList2.add(abstractC0464);
                        }
                    }
                    linkedHashMap.put(str2, arrayList2);
                }
            }
            c0617.m10960(context, c0458, linkedHashMap);
        }
    }
}
