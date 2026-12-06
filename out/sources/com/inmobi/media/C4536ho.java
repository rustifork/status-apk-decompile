package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.ho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4536ho extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4957wn f6479a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C4591jo c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4536ho(C4591jo c4591jo, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.c = c4591jo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a((C4957wn) null, (Co) null, this);
    }
}
