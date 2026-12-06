package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: renamed from: com.inmobi.media.lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4636lc extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f6552a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C4666mc c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4636lc(C4666mc c4666mc, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.c = c4666mc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
