package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes13.dex */
public final class V0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6218a;
    public final /* synthetic */ W0 b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(W0 w0, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = w0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6218a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
