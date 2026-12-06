package com.ironsource.adqualitysdk.sdk.i;

import android.view.Choreographer;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1350 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1338 f4095;

    public C1350(C1338 c1338) {
        this.f4095 = c1338;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1338 c1338 = this.f4095;
        if (!c1338.f4033) {
            c1338.f4030 = null;
            return;
        }
        HashMap map = new HashMap(c1338.f4032);
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            this.f4095.f4031.post((Runnable) map.get((InterfaceC0568) it.next()));
        }
        C1338 c13382 = this.f4095;
        if (c13382.f4030 == null) {
            c13382.f4030 = new ChoreographerFrameCallbackC1353(this);
        }
        Choreographer.getInstance().postFrameCallback(this.f4095.f4030);
    }
}
