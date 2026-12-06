package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4812rh extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6688a;
    public final /* synthetic */ AbstractC4840sh b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4812rh(AbstractC4840sh abstractC4840sh, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = abstractC4840sh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6688a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a((Vg) null, this);
    }
}
