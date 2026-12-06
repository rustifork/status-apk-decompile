package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes13.dex */
public final class Re extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6140a;
    public final /* synthetic */ Te b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Re(Te te, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = te;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6140a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
