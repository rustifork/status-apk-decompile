package com.inmobi.media;

import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: com.inmobi.media.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4740p1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4768q1 f6629a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4740p1(CoroutineExceptionHandler.Companion companion, C4768q1 c4768q1) {
        super(companion);
        this.f6629a = c4768q1;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        Z9 z9 = this.f6629a.c;
        if (z9 != null) {
            z9.b("AdUnitManager", "Exception: " + ExceptionsKt.stackTraceToString(th));
        }
        Lazy lazy = Ba.f5784a;
        Ba.a(new C4570j3(th));
    }
}
