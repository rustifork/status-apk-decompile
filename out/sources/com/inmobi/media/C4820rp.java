package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4820rp extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6694a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C4876tp d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4820rp(C4876tp c4876tp, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.d = c4876tp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return C4876tp.a(this.d, this);
    }
}
