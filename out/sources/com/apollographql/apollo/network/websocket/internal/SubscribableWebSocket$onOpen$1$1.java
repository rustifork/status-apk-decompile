package com.apollographql.apollo.network.websocket.internal;

import com.apollographql.apollo.network.websocket.ClientMessage;
import com.apollographql.apollo.network.websocket.WebSocket;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SubscribableWebSocket.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.apollographql.apollo.network.websocket.internal.SubscribableWebSocket$onOpen$1$1", f = "SubscribableWebSocket.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
final class SubscribableWebSocket$onOpen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SubscribableWebSocket this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SubscribableWebSocket$onOpen$1$1(SubscribableWebSocket subscribableWebSocket, Continuation<? super SubscribableWebSocket$onOpen$1$1> continuation) {
        super(2, continuation);
        this.this$0 = subscribableWebSocket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubscribableWebSocket$onOpen$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SubscribableWebSocket$onOpen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WebSocket webSocket;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WebSocket webSocket2 = this.this$0.webSocket;
            this.L$0 = webSocket2;
            this.label = 1;
            Object objConnectionInit = this.this$0.wsProtocol.connectionInit(this);
            if (objConnectionInit == coroutine_suspended) {
                return coroutine_suspended;
            }
            webSocket = webSocket2;
            obj = objConnectionInit;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            webSocket = (WebSocket) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        SubscribableWebSocketKt.send(webSocket, (ClientMessage) obj);
        return Unit.INSTANCE;
    }
}
