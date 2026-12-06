package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4335al extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6340a;
    public final /* synthetic */ C4363bl b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4335al(C4363bl c4363bl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = c4363bl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6340a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
