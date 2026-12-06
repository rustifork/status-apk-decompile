package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4653m extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y9 f6563a;
    public final /* synthetic */ InterfaceC4594k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4653m(Y9 y9, InterfaceC4594k interfaceC4594k, Continuation continuation) {
        super(2, continuation);
        this.f6563a = y9;
        this.b = interfaceC4594k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4653m(this.f6563a, this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4653m(this.f6563a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Y9 y9 = this.f6563a;
        if (y9 != null) {
            ((Z9) y9).c("AdAudioTracker", "Adding audio volume change listener. Existing listeners - " + r.h.size());
        }
        for (WeakReference weakReference : r.h) {
            if (weakReference.get() == null) {
                r.h.remove(weakReference);
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = r.h;
        boolean zIsEmpty = copyOnWriteArraySet.isEmpty();
        copyOnWriteArraySet.add(new WeakReference(this.b));
        InterfaceC4594k interfaceC4594k = this.b;
        Float f = (Float) r.e.get();
        ((C4701nj) interfaceC4594k).a(f != null ? Boxing.boxFloat(AbstractC4487g4.a(f.floatValue() * 100.0f)) : null);
        if (zIsEmpty) {
            Y9 y92 = this.f6563a;
            if (y92 != null) {
                ((Z9) y92).c("AdAudioTracker", "Starting audio volume change listener");
            }
            r rVar = r.f6670a;
            r.a(this.f6563a);
        } else {
            Y9 y93 = this.f6563a;
            if (y93 != null) {
                ((Z9) y93).c("AdAudioTracker", "Resuming audio volume change listener");
            }
        }
        return Unit.INSTANCE;
    }
}
