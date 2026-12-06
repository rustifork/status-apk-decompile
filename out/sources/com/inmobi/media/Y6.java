package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes13.dex */
public final class Y6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6286a;
    public final CoroutineScope b;
    public final MutableSharedFlow c;
    public final Z9 d;

    public Y6(Context context, CoroutineScope coroutineScope, MutableSharedFlow mediaEventFlow, Z9 z9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(mediaEventFlow, "mediaEventFlow");
        this.f6286a = context;
        this.b = coroutineScope;
        this.c = mediaEventFlow;
        this.d = z9;
    }
}
