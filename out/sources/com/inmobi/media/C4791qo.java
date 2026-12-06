package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4791qo extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bo f6667a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Bo c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4791qo(Bo bo, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.c = bo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.b(this);
    }
}
