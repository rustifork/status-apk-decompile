package com.inmobi.media;

import kotlin.collections.ArrayDeque;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: renamed from: com.inmobi.media.fh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4472fh extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CoroutineScope f6434a;
    public Function1 b;
    public Semaphore c;
    public ArrayDeque d;
    public Vg e;
    public /* synthetic */ Object f;
    public final /* synthetic */ AbstractC4556ih g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4472fh(AbstractC4556ih abstractC4556ih, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.g = abstractC4556ih;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.h |= Integer.MIN_VALUE;
        return this.g.a(null, 0, null, this);
    }
}
