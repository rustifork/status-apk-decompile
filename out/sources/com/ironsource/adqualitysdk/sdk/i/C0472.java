package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʖ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0472 extends BroadcastReceiver {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f1024;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ List f1025;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f1026;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f1027;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f1028;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ boolean f1029;

    public C0472(C1336 c1336, C1143 c1143, C1212 c1212, C0903 c0903, List list, boolean z) {
        this.f1024 = c1336;
        this.f1029 = z;
        this.f1028 = c1143;
        this.f1027 = c0903;
        this.f1026 = c1212;
        this.f1025 = list;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            if (!this.f1029) {
                AbstractC5073n.m10816(new C0486(this, context, intent));
                return;
            }
            C1143 c1143 = this.f1028;
            C0903 c0903 = this.f1027;
            C1212 c1212 = this.f1026;
            ArrayList arrayListM11344 = C1336.m11344(this.f1024, this.f1025, new Object[]{this, context, intent});
            c1143.getClass();
            c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344);
        } catch (Throwable th) {
            AbstractC1303.m11318(this.f1026.m11290(), StringFog.decrypt("cAING2aX8+oVMg0bddP55UYELRF30vPyUAJfHXrE8+BQUA==\n", "NXB/dBS3moQ=\n") + this.f1028.f3378, th, false);
        }
    }
}
