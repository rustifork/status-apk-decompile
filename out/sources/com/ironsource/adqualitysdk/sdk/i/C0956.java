package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᘆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0956 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0933 f2631;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f2632;

    public C0956(C0933 c0933, ArrayList arrayList) {
        this.f2631 = c0933;
        this.f2632 = arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        ArrayList arrayListM10835 = AbstractC5076o0.m10835(this.f2631.f2520.f2462, this.f2632);
        for (View view : this.f2632) {
            Iterator it = this.f2631.f2520.f2462.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((WeakReference) it.next()).get() == view) {
                        break;
                    }
                } else {
                    this.f2631.f2520.f2462.add(new WeakReference(view));
                    AbstractC5073n.m10815(new C1001(this, view));
                    break;
                }
            }
        }
        for (int i = 0; i < arrayListM10835.size(); i++) {
            AbstractC5073n.m10815(new C0973(this, (View) arrayListM10835.get(i)));
        }
    }
}
