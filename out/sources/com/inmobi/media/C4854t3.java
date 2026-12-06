package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4854t3 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6721a;
    public final /* synthetic */ C4937w3 b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4854t3(C4937w3 c4937w3, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4937w3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6721a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(0, 0, this);
    }
}
