package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.ve, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4921ve extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6773a;
    public int b;
    public final /* synthetic */ C4948we c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4921ve(C4948we c4948we, Continuation continuation) {
        super(continuation);
        this.c = c4948we;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6773a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.emit(null, this);
    }
}
