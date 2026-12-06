package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4850t extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6718a;
    public final /* synthetic */ C4960x b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4850t(C4960x c4960x, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4960x;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6718a = obj;
        this.c |= Integer.MIN_VALUE;
        return C4960x.a(this.b, null, null, 0, this);
    }
}
