package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4836sd extends BroadcastReceiver implements Zc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6707a;
    public final /* synthetic */ C4947wd b;

    public C4836sd(C4947wd c4947wd, String jsCallbackNamespace) {
        Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
        this.b = c4947wd;
        this.f6707a = jsCallbackNamespace;
    }

    @Override // com.inmobi.media.Zc
    public final void a() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return;
        }
        context.unregisterReceiver(this);
    }

    @Override // com.inmobi.media.Zc
    public final void b() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return;
        }
        AbstractC4487g4.a(context, this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual("android.media.RINGER_MODE_CHANGED", intent.getAction())) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", 2);
            Y9 y9 = this.b.b;
            if (y9 != null) {
                ((Z9) y9).a("MraidMediaProcessor", "Ringer mode action changed: " + intExtra);
            }
            this.b.a(this.f6707a, 2 != intExtra);
        }
    }
}
