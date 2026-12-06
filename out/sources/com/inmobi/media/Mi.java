package com.inmobi.media;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes13.dex */
public final class Mi extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CoroutineContext f6034a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Oi c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mi(Oi oi, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.c = oi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
