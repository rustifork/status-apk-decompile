package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4998ya extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6836a;
    public final /* synthetic */ C5026za b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4998ya(C5026za c5026za, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c5026za;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6836a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(0, this);
    }
}
