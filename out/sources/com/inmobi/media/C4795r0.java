package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4795r0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6671a;
    public final /* synthetic */ C4851t0 b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4795r0(C4851t0 c4851t0, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4851t0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6671a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
