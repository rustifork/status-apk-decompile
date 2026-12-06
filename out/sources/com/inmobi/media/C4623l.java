package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: renamed from: com.inmobi.media.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4623l extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.media.VOLUME_CHANGED_ACTION")) {
            r rVar = r.f6670a;
            Y5.f6284a.getClass();
            if (Y5.y()) {
                BuildersKt__Builders_commonKt.launch$default(r.g, null, null, new C4681n(null), 3, null);
            } else {
                r.a((Float) null);
            }
        }
    }
}
