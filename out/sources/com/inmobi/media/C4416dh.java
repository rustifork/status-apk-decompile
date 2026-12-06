package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4416dh extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vg f6397a;
    public /* synthetic */ Object b;
    public final /* synthetic */ AbstractC4556ih c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4416dh(AbstractC4556ih abstractC4556ih, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.c = abstractC4556ih;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a((Vg) null, this);
    }
}
