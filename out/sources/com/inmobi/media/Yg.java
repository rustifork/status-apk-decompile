package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes13.dex */
public final class Yg extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6294a;
    public final /* synthetic */ Zg b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Yg(Zg zg, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = zg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6294a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
