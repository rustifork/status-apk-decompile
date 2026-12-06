package com.inmobi.media;

import kotlin.Lazy;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: com.inmobi.media.a9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4323a9 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4351b9 f6327a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4323a9(CoroutineExceptionHandler.Companion companion, C4351b9 c4351b9) {
        super(companion);
        this.f6327a = c4351b9;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        Y9 y9 = this.f6327a.c;
        if (y9 != null) {
            ((Z9) y9).b("HybridVideoPlayerHandler", "Unhandled exception: " + th.getMessage());
        }
        Lazy lazy = Ba.f5784a;
        Ba.a(new C4570j3(th));
    }
}
