package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.vc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4919vc extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6771a;
    public final /* synthetic */ C4973xc b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4919vc(C4973xc c4973xc, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4973xc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6771a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a((C4779qc) null, this);
    }
}
