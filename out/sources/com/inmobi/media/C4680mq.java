package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.mq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4680mq extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6584a;
    public final /* synthetic */ C4708nq b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4680mq(C4708nq c4708nq, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4708nq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6584a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
