package com.ironsource.adqualitysdk.sdk.i;

import android.view.Choreographer;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﾄ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class ChoreographerFrameCallbackC1353 implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1350 f4098;

    public ChoreographerFrameCallbackC1353(C1350 c1350) {
        this.f4098 = c1350;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        try {
            AbstractC5073n.m10819(this.f4098);
        } catch (Throwable th) {
            String strDecrypt = StringFog.decrypt("pigHtNXQzKaeHxKK\n", "50xWwbS8pdI=\n");
            AbstractC0522.m10910(strDecrypt, strDecrypt, StringFog.decrypt("4attNhyf7hXojHY7F54=\n", "h8oEWnn7znE=\n"), th, null, false);
        }
    }
}
