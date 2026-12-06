package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ι, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractRunnableC1109 implements Runnable {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String f3272 = StringFog.decrypt("tjm0aR0ateKMFYZqFxo=\n", "4nvnCHt/55c=\n");

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo10758();
        } catch (Throwable th) {
            try {
                mo11000(th);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract void mo10758();

    /* JADX INFO: renamed from: ﾒ */
    public void mo11000(Throwable th) {
        String str = f3272;
        try {
            AbstractC1303.m11317(str, StringFog.decrypt("IMzsx3/3Fq1F3fLJfqRf\n", "Zb6eqA3Xf8M=\n") + getClass().getName(), AbstractC1169.m11281("0A==\n", "+TQ4gpgmgYQ=\n", new StringBuilder().append(StringFog.decrypt("fmTC6Ug+\n", "PQijmjsWv5Q=\n")).append(getClass().getName())), th, null, null, false, false, false);
        } catch (Throwable unused) {
        }
        AbstractC0522.m10901(str, StringFog.decrypt("oOMAv34KA8/F8h6xf1lK\n", "5ZFy0AwqaqE=\n") + getClass().getName());
        AbstractC0522.m10910(str, str, StringFog.decrypt("Co+I+Gi+6/w=\n", "Tur8mQHSmMY=\n"), th, null, false);
    }
}
