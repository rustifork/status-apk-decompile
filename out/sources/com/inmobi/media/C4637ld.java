package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: renamed from: com.inmobi.media.ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4637ld {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z9 f6553a;
    public G2 b;
    public final MediaView c;
    public final Y6 d;
    public final MutableSharedFlow e;

    public C4637ld(Context context, CoroutineScope coroutineScope, Z9 z9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f6553a = z9;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.c = new MediaView(context);
        this.d = new Y6(context, coroutineScope, mutableSharedFlowMutableSharedFlow$default, z9);
        this.e = mutableSharedFlowMutableSharedFlow$default;
    }

    public final Object a(Z6 z6, ContinuationImpl continuationImpl) {
        Z9 z9 = this.f6553a;
        if (z9 != null) {
            z9.a("MediaViewManager", "load called - experienceModel: " + z6);
        }
        return this.b != null ? this.c : BuildersKt.withContext(Dispatchers.getIO(), new C4609kd(this, z6, null), continuationImpl);
    }
}
