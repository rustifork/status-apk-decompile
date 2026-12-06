package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ڹ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0687 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0682 f1824;

    public C0687(C0682 c0682) {
        this.f1824 = c0682;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0682 c0682 = this.f1824;
        C0617 c0617 = c0682.f1815;
        Context context = c0682.f1819;
        ArrayList arrayList = c0682.f1818;
        ArrayList arrayList2 = c0682.f1817;
        C0695 c0695 = c0682.f1816;
        String str = C0617.f1564;
        c0617.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        AbstractC0464 abstractC0464 = (AbstractC0464) arrayList.remove(0);
        String str2 = (String) arrayList2.remove(0);
        AbstractRunnableC1109 c06822 = c0695;
        if (!arrayList.isEmpty()) {
            c06822 = new C0682(c0617, context, arrayList, arrayList2, c0695);
        }
        AbstractC5073n.m10815(new C0672(c0617, str2, context, abstractC0464, c06822));
    }
}
