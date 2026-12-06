package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4401d2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6387a;
    public final /* synthetic */ C4457f2 b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4401d2(C4457f2 c4457f2, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4457f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6387a = obj;
        this.c |= Integer.MIN_VALUE;
        return C4457f2.a(this.b, null, null, this);
    }
}
