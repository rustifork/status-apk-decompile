package com.inmobi.media;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.j9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4576j9 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vg f6506a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C4691n9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4576j9(C4691n9 c4691n9, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.c = c4691n9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.b((Vg) null, this);
    }
}
