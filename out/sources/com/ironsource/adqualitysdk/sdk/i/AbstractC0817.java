package com.ironsource.adqualitysdk.sdk.i;

import android.util.Log;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᑉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0817 extends RuntimeException {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Throwable f2197;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC1259 f2198;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f2199;

    public AbstractC0817(String str, AbstractC1259 abstractC1259, Throwable th) {
        this.f2199 = str;
        this.f2198 = abstractC1259;
        this.f2197 = th;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return mo10775() + StringFog.decrypt("FZI=\n", "L7LWfXbSpD8=\n") + this.f2199 + '\n' + this.f2198 + (this.f2197 != null ? StringFog.decrypt("gjKlHjITQi/qCP5L\n", "iHHEa0F2Jg8=\n") + Log.getStackTraceString(this.f2197) : "");
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract String mo10775();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11027(String str) {
        AbstractC0927.m11093(str, this.f2199, null, this);
    }
}
