package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺭ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class HandlerC1289 extends Handler {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1268 f3922;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1289(C1268 c1268, Looper looper) {
        super(looper);
        this.f3922 = c1268;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        AbstractC1286[] abstractC1286Arr;
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        C1268 c1268 = this.f3922;
        do {
            synchronized (c1268.f3894) {
                size = c1268.f3892.size();
                if (size <= 0) {
                    return;
                }
                abstractC1286Arr = new AbstractC1286[size];
                c1268.f3892.toArray(abstractC1286Arr);
                c1268.f3892.clear();
            }
        } while (size <= 0);
        AbstractC1286 abstractC1286 = abstractC1286Arr[0];
        throw null;
    }
}
