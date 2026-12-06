package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4154nq implements InterfaceC25203u {
    public Message A00;
    public C4153np A01;

    public C4154nq() {
    }

    private void A00() {
        this.A00 = null;
        this.A01 = null;
        C4153np.A01(this);
    }

    public final C4154nq A01(Message message, C4153np c4153np) {
        this.A00 = message;
        this.A01 = c4153np;
        return this;
    }

    public final void A02() {
        ((Message) C3M.A01(this.A00)).sendToTarget();
        A00();
    }

    public final boolean A03(Handler handler) {
        boolean success = handler.sendMessageAtFrontOfQueue((Message) C3M.A01(this.A00));
        A00();
        return success;
    }
}
