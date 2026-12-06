package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4807rc extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6683a;
    public final /* synthetic */ C4973xc b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4807rc(C4973xc c4973xc, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4973xc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6683a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(0L, 0, this);
    }
}
