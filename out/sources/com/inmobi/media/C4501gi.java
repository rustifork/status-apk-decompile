package com.inmobi.media;

import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: renamed from: com.inmobi.media.gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4501gi extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ReceiveChannel f6452a;
    public ChannelIterator b;
    public int c;

    public C4501gi(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4501gi(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4501gi((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041 A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:6:0x000f, B:18:0x0039, B:20:0x0041, B:15:0x002c, B:21:0x004d, B:14:0x0027), top: B:33:0x0007, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #0 {all -> 0x0013, blocks: (B:6:0x000f, B:18:0x0039, B:20:0x0041, B:15:0x002c, B:21:0x004d, B:14:0x0027), top: B:33:0x0007, outer: #2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0036 -> B:18:0x0039). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ReceiveChannel receiveChannel;
        ChannelIterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.c;
        try {
            try {
            } finally {
            }
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            U9.a(e);
            C4530hi.j.set(false);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C5036zk.f6866a.getClass();
            receiveChannel = C5036zk.i;
            it = receiveChannel.iterator();
            this.f6452a = receiveChannel;
            this.b = it;
            this.c = 1;
            obj = it.hasNext(this);
            if (obj == coroutine_suspended) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
            Lazy lazy2 = Ba.f5784a;
            U9.a(e);
            C4530hi.j.set(false);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        it = this.b;
        receiveChannel = this.f6452a;
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            C4530hi.c(C4530hi.f6473a);
            this.f6452a = receiveChannel;
            this.b = it;
            this.c = 1;
            obj = it.hasNext(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) obj).booleanValue()) {
                Unit unit = Unit.INSTANCE;
                ChannelsKt.cancelConsumed(receiveChannel, null);
                return Unit.INSTANCE;
            }
        }
        Lazy lazy22 = Ba.f5784a;
        U9.a(e);
        C4530hi.j.set(false);
        return Unit.INSTANCE;
    }
}
