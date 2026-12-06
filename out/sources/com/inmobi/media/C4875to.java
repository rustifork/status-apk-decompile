package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.to, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4875to extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6737a;
    public int b;
    public final /* synthetic */ C4904uo c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4875to(C4904uo c4904uo, Continuation continuation) {
        super(continuation);
        this.c = c4904uo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6737a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.emit(null, this);
    }
}
