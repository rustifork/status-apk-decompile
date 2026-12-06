package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4449em extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6418a;
    public final /* synthetic */ C4589jm b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4449em(C4589jm c4589jm, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4589jm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6418a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a((Continuation) this);
    }
}
