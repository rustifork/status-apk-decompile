package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.gn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4506gn extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6456a;
    public int b;

    public C4506gn(ContinuationImpl continuationImpl) {
        super(continuationImpl);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6456a = obj;
        this.b |= Integer.MIN_VALUE;
        return C4619kn.a(this);
    }
}
