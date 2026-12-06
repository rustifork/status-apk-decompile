package com.inmobi.media;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4709o extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y9 f6606a;
    public final /* synthetic */ InterfaceC4594k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4709o(Y9 y9, InterfaceC4594k interfaceC4594k, Continuation continuation) {
        super(2, continuation);
        this.f6606a = y9;
        this.b = interfaceC4594k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4709o(this.f6606a, this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4709o(this.f6606a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Y9 y9 = this.f6606a;
        if (y9 != null) {
            ((Z9) y9).c("AdAudioTracker", "Removing audio volume change listener");
        }
        CopyOnWriteArraySet<WeakReference> copyOnWriteArraySet = r.h;
        InterfaceC4594k interfaceC4594k = this.b;
        for (WeakReference weakReference : copyOnWriteArraySet) {
            if (Intrinsics.areEqual(weakReference.get(), interfaceC4594k)) {
                r.h.remove(weakReference);
            }
        }
        if (r.h.isEmpty()) {
            Y9 y92 = this.f6606a;
            if (y92 != null) {
                ((Z9) y92).c("AdAudioTracker", "Stopping audio volume change listener");
            }
            r rVar = r.f6670a;
            Y9 y93 = this.f6606a;
            Context context = AbstractC4674mk.f6581a;
            if (context == null) {
                if (y93 != null) {
                    ((Z9) y93).b("AdAudioTracker", "Context is null. Cannot stop audio volume tracking");
                }
                r.a((Float) null);
            } else if (r.d.compareAndSet(true, false)) {
                if (y93 != null) {
                    ((Z9) y93).c("AdAudioTracker", "Stopping audio volume tracking");
                }
                r.a(context, y93);
            } else if (y93 != null) {
                ((Z9) y93).c("AdAudioTracker", "Audio volume tracking is already stopped");
            }
        }
        return Unit.INSTANCE;
    }
}
