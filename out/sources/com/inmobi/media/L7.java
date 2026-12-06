package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes13.dex */
public final class L7 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f6003a;
    public /* synthetic */ Object b;
    public final /* synthetic */ P7 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7(P7 p7, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.c = p7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.h(this);
    }
}
