package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.if, reason: invalid class name */
/* JADX INFO: loaded from: classes13.dex */
public final class Cif extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6491a;
    public final /* synthetic */ C4895uf b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cif(C4895uf c4895uf, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4895uf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6491a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
