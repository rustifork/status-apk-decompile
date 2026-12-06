package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.k9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4604k9 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vg f6528a;
    public Object b;
    public InterfaceC4728oh c;
    public /* synthetic */ Object d;
    public final /* synthetic */ C4691n9 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4604k9(C4691n9 c4691n9, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.e = c4691n9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
