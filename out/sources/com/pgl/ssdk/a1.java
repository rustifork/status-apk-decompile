package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.d1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes14.dex */
public class a1 extends d1 implements b1 {
    private final HandlerThread b;

    a1(HandlerThread handlerThread, d1.a aVar) {
        super(handlerThread.getLooper(), aVar);
        this.b = handlerThread;
    }

    public void a(d1.a aVar) {
        this.f9867a = new WeakReference<>(aVar);
    }

    public void a(String str) {
        HandlerThread handlerThread = this.b;
        if (handlerThread != null) {
            handlerThread.setName(str);
        }
    }
}
