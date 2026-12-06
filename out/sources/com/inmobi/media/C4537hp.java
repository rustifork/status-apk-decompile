package com.inmobi.media;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.hp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4537hp extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6480a;
    public int b;
    public final /* synthetic */ C4564ip c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4537hp(C4564ip c4564ip, Continuation continuation) {
        super(continuation);
        this.c = c4564ip;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6480a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.emit(null, this);
    }
}
