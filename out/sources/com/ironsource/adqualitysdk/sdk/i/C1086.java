package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.Thread;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ọ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1086 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0962 f3188;

    public C1086(C0962 c0962) {
        this.f3188 = c0962;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            AbstractC1303.m11317(StringFog.decrypt("3du7SfgAoHTv\n", "nLXaJYF0yRc=\n"), StringFog.decrypt("PvZGz0vPiz1L/V3NW9iXIAT2\n", "a5glrj6o40k=\n"), StringFog.decrypt("edIdJUB4dVhG\n", "LaB8RiUaFDs=\n"), th, null, null, false, false, false);
        } catch (Throwable unused) {
        }
        this.f3188.m11134();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f3188.f2647;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        try {
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (SecurityException unused2) {
        }
    }
}
