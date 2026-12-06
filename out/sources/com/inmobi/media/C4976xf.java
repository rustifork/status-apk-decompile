package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4976xf extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6817a;
    public final /* synthetic */ C5031zf b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4976xf(C5031zf c5031zf, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c5031zf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6817a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
