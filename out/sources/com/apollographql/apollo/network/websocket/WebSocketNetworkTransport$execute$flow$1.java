package com.apollographql.apollo.network.websocket;

import com.apollographql.apollo.api.ApolloRequest;
import com.apollographql.apollo.api.ApolloResponse;
import com.apollographql.apollo.api.http.HttpHeader;
import com.apollographql.apollo.network.websocket.internal.SubscribableWebSocket;
import com.apollographql.apollo.network.websocket.internal.WebSocketPool;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: Add missing generic type declarations: [D] */
/* JADX INFO: compiled from: WebSocketNetworkTransport.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/apollographql/apollo/api/ApolloResponse;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.apollographql.apollo.network.websocket.WebSocketNetworkTransport$execute$flow$1", f = "WebSocketNetworkTransport.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
final class WebSocketNetworkTransport$execute$flow$1<D> extends SuspendLambda implements Function2<ProducerScope<? super ApolloResponse<D>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $renewUuid;
    final /* synthetic */ ApolloRequest<D> $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WebSocketNetworkTransport this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketNetworkTransport$execute$flow$1(Ref.BooleanRef booleanRef, ApolloRequest<D> apolloRequest, WebSocketNetworkTransport webSocketNetworkTransport, Continuation<? super WebSocketNetworkTransport$execute$flow$1> continuation) {
        super(2, continuation);
        this.$renewUuid = booleanRef;
        this.$request = apolloRequest;
        this.this$0 = webSocketNetworkTransport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebSocketNetworkTransport$execute$flow$1 webSocketNetworkTransport$execute$flow$1 = new WebSocketNetworkTransport$execute$flow$1(this.$renewUuid, this.$request, this.this$0, continuation);
        webSocketNetworkTransport$execute$flow$1.L$0 = obj;
        return webSocketNetworkTransport$execute$flow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super ApolloResponse<D>> producerScope, Continuation<? super Unit> continuation) {
        return ((WebSocketNetworkTransport$execute$flow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ApolloRequest<D> apolloRequestBuild;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            if (this.$renewUuid.element) {
                ApolloRequest.Builder<D> builderNewBuilder = this.$request.newBuilder();
                UUID uuidRandomUUID = UUID.randomUUID();
                Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
                apolloRequestBuild = builderNewBuilder.requestUuid(uuidRandomUUID).build();
            } else {
                apolloRequestBuild = this.$request;
            }
            this.$renewUuid.element = true;
            DefaultOperationListener defaultOperationListener = new DefaultOperationListener(apolloRequestBuild, producerScope, this.this$0.parserFactory.createParser(this.$request));
            WebSocketPool webSocketPool = this.this$0.pool;
            List<HttpHeader> httpHeaders = apolloRequestBuild.getHttpHeaders();
            if (httpHeaders == null) {
                httpHeaders = CollectionsKt.emptyList();
            }
            final SubscribableWebSocket subscribableWebSocketAcquire = webSocketPool.acquire(httpHeaders);
            subscribableWebSocketAcquire.startOperation(apolloRequestBuild, defaultOperationListener);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.apollographql.apollo.network.websocket.WebSocketNetworkTransport$execute$flow$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebSocketNetworkTransport$execute$flow$1.invokeSuspend$lambda$0(subscribableWebSocketAcquire, apolloRequestBuild);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(SubscribableWebSocket subscribableWebSocket, ApolloRequest apolloRequest) {
        subscribableWebSocket.stopOperation(apolloRequest);
        return Unit.INSTANCE;
    }
}
