package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Wl extends BroadcastReceiver {
    public static final void a(Intent intent, Context context) {
        Yl.a(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Wl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Wl.a(intent, context);
            }
        };
        Context context2 = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }
}
