package com.inmobi.media;

import kotlin.collections.ArrayDeque;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4529hh extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayDeque f6472a;
    public /* synthetic */ Object b;
    public int c;

    public C4529hh(ContinuationImpl continuationImpl) {
        super(continuationImpl);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return AbstractC4556ih.a(null, null, this);
    }
}
