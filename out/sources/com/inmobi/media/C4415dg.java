package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: renamed from: com.inmobi.media.dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4415dg extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f6396a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C4442eg c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4415dg(C4442eg c4442eg, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.c = c4442eg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.h(this);
    }
}
