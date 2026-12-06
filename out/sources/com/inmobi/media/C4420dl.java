package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4420dl extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6400a;
    public final /* synthetic */ C4560il b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4420dl(C4560il c4560il, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4560il;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6400a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
