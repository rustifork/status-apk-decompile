package com.inmobi.media;

import com.inmobi.sdk.SdkInitializationListener;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4843sk {
    public static byte a(Pa initRequest, byte b) {
        Intrinsics.checkNotNullParameter(initRequest, "initRequest");
        byte b2 = 0;
        if (initRequest.c != 2) {
            return (byte) 0;
        }
        if (b == 1) {
            return (byte) 1;
        }
        if (b != 2 && b != 3) {
            return (byte) 0;
        }
        AtomicBoolean atomicBoolean = AbstractC4787qk.f6664a;
        if (b == 2) {
            b2 = 1;
        } else if (b == 3) {
            b2 = 2;
        }
        AbstractC4787qk.f = b2;
        SdkInitializationListener sdkInitializationListener = initRequest.e;
        if (sdkInitializationListener != null) {
            AbstractC4787qk.e.add(sdkInitializationListener);
        }
        byte b3 = AbstractC4787qk.f;
        String str = "Publisher SDK init joined active SDK init; activeSource=" + (b3 == 1 ? "PROVIDER" : b3 == 2 ? "PUBLISHER" : "NONE") + " pendingListeners=" + AbstractC4787qk.e.size() + ".";
        return (byte) 2;
    }
}
