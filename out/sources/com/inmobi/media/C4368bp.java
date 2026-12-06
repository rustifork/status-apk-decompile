package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.inmobi.media.bp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4368bp extends Vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableSharedFlow f6361a;
    public final long b;

    public C4368bp(MutableSharedFlow mediaEventFlow, long j) {
        Intrinsics.checkNotNullParameter(mediaEventFlow, "mediaEventFlow");
        this.f6361a = mediaEventFlow;
        this.b = j;
    }
}
