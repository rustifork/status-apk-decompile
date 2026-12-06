package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes13.dex */
public final class Zf extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6312a;
    public final /* synthetic */ C4442eg b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Zf(C4442eg c4442eg, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4442eg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6312a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.f(this);
    }
}
