package com.apollographql.apollo.network.websocket;

import com.apollographql.apollo.api.Adapters;
import com.apollographql.apollo.api.ApolloRequest;
import com.apollographql.apollo.api.Operation;
import com.apollographql.apollo.api.http.DefaultHttpRequestComposer;
import com.apollographql.apollo.api.json.BufferedSinkJsonWriter;
import com.apollographql.apollo.api.json.JsonReaders;
import com.apollographql.apollo.api.json.JsonWriters;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;

/* JADX INFO: compiled from: AppSyncWsProtocol.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\u0012 \b\u0002\u0010\u0002\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J&\u0010\u0012\u001a\u00020\u0010\"\b\b\u0000\u0010\u0013*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0096@¢\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\u00020\u0010\"\b\b\u0000\u0010\u0013*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\fH\u0016R+\u0010\u0002\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/apollographql/apollo/network/websocket/AppSyncWsProtocol;", "Lcom/apollographql/apollo/network/websocket/WsProtocol;", "authorization", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getAuthorization", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "name", "", "getName", "()Ljava/lang/String;", "connectionInit", "Lcom/apollographql/apollo/network/websocket/ClientMessage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "operationStart", "D", "Lcom/apollographql/apollo/api/Operation$Data;", "request", "Lcom/apollographql/apollo/api/ApolloRequest;", "(Lcom/apollographql/apollo/api/ApolloRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "operationStop", "ping", "pong", "parseServerMessage", "Lcom/apollographql/apollo/network/websocket/ServerMessage;", "text", "Companion", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppSyncWsProtocol implements WsProtocol {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function1<Continuation<Object>, Object> authorization;

    /* JADX INFO: renamed from: com.apollographql.apollo.network.websocket.AppSyncWsProtocol$operationStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSyncWsProtocol.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.network.websocket.AppSyncWsProtocol", f = "AppSyncWsProtocol.kt", i = {}, l = {41}, m = "operationStart", n = {}, s = {})
    static final class C23891<D extends Operation.Data> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C23891(Continuation<? super C23891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppSyncWsProtocol.this.operationStart(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppSyncWsProtocol() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: com.apollographql.apollo.network.websocket.AppSyncWsProtocol$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppSyncWsProtocol.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0001\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.apollographql.apollo.network.websocket.AppSyncWsProtocol$1", f = "AppSyncWsProtocol.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppSyncWsProtocol(Function1<? super Continuation<Object>, ? extends Object> authorization) {
        Intrinsics.checkNotNullParameter(authorization, "authorization");
        this.authorization = authorization;
    }

    public /* synthetic */ AppSyncWsProtocol(AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new AnonymousClass1(null) : anonymousClass1);
    }

    public final Function1<Continuation<Object>, Object> getAuthorization() {
        return this.authorization;
    }

    @Override // com.apollographql.apollo.network.websocket.WsProtocol
    public String getName() {
        return "graphql-ws";
    }

    @Override // com.apollographql.apollo.network.websocket.WsProtocol
    public Object connectionInit(Continuation<? super ClientMessage> continuation) {
        return ClientMessageKt.toClientMessage(MapsKt.mapOf(TuplesKt.to("type", "connection_init")));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.apollographql.apollo.network.websocket.WsProtocol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <D extends Operation.Data> Object operationStart(ApolloRequest<D> apolloRequest, Continuation<? super ClientMessage> continuation) {
        C23891 c23891;
        Pair[] pairArr;
        int i;
        String str;
        Pair[] pairArr2;
        String str2;
        Pair[] pairArr3;
        String str3;
        Pair[] pairArr4;
        if (continuation instanceof C23891) {
            c23891 = (C23891) continuation;
            if ((c23891.label & Integer.MIN_VALUE) != 0) {
                c23891.label -= Integer.MIN_VALUE;
            } else {
                c23891 = new C23891(continuation);
            }
        }
        Object objInvoke = c23891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c23891.label;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            String strM9275toJson$default = Adapters.m9275toJson$default(Adapters.NullableAnyAdapter, DefaultHttpRequestComposer.INSTANCE.composePayload(apolloRequest), null, null, 6, null);
            pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("type", "start");
            pairArr[1] = TuplesKt.to("id", apolloRequest.getRequestUuid().toString());
            i = 2;
            Pair[] pairArr5 = new Pair[2];
            pairArr5[0] = TuplesKt.to("data", strM9275toJson$default);
            Function1<Continuation<Object>, Object> function1 = this.authorization;
            c23891.L$0 = pairArr;
            c23891.L$1 = pairArr5;
            c23891.L$2 = pairArr;
            str = "payload";
            c23891.L$3 = "payload";
            c23891.L$4 = pairArr5;
            c23891.L$5 = "extensions";
            c23891.L$6 = "authorization";
            c23891.I$0 = 2;
            c23891.I$1 = 1;
            c23891.label = 1;
            objInvoke = function1.invoke(c23891);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            pairArr2 = pairArr;
            str2 = "authorization";
            pairArr3 = pairArr5;
            str3 = "extensions";
            pairArr4 = pairArr3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = c23891.I$1;
            i = c23891.I$0;
            str2 = (String) c23891.L$6;
            str3 = (String) c23891.L$5;
            pairArr4 = (Pair[]) c23891.L$4;
            str = (String) c23891.L$3;
            pairArr = (Pair[]) c23891.L$2;
            pairArr3 = (Pair[]) c23891.L$1;
            pairArr2 = (Pair[]) c23891.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        pairArr4[i3] = TuplesKt.to(str3, MapsKt.mapOf(TuplesKt.to(str2, objInvoke)));
        pairArr[i] = TuplesKt.to(str, MapsKt.mapOf(pairArr3));
        return ClientMessageKt.toClientMessage(MapsKt.mapOf(pairArr2));
    }

    @Override // com.apollographql.apollo.network.websocket.WsProtocol
    public <D extends Operation.Data> ClientMessage operationStop(ApolloRequest<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return ClientMessageKt.toClientMessage(MapsKt.mapOf(TuplesKt.to("type", "stop"), TuplesKt.to("id", request.getRequestUuid().toString())));
    }

    @Override // com.apollographql.apollo.network.websocket.WsProtocol
    public ClientMessage ping() {
        return ClientMessageKt.toClientMessage(MapsKt.mapOf(TuplesKt.to("type", "ping")));
    }

    @Override // com.apollographql.apollo.network.websocket.WsProtocol
    public ClientMessage pong() {
        return ClientMessageKt.toClientMessage(MapsKt.mapOf(TuplesKt.to("type", "pong")));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c1, code lost:
    
        if (r2.equals("data") == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
    
        if (r2.equals(com.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
    
        r3 = r1.get("id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00df, code lost:
    
        if ((r3 instanceof java.lang.String) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e1, code lost:
    
        r4 = (java.lang.String) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e4, code lost:
    
        if (r4 != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0100, code lost:
    
        return new com.apollographql.apollo.network.websocket.ParseErrorServerMessage("No 'id' found in message: '" + r10 + "'");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0105, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, "data") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0112, code lost:
    
        return new com.apollographql.apollo.network.websocket.ResponseServerMessage(r4, r1.get("payload"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0117, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, com.mbridge.msdk.foundation.entity.CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0120, code lost:
    
        return new com.apollographql.apollo.network.websocket.CompleteServerMessage(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012c, code lost:
    
        throw new java.lang.IllegalStateException("".toString());
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.apollographql.apollo.network.websocket.WsProtocol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ServerMessage parseServerMessage(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Object any = JsonReaders.readAny(JsonReaders.jsonReader(new Buffer().writeUtf8(text)));
            Intrinsics.checkNotNull(any, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            Map map = (Map) any;
            Object obj = map.get("type");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return new ParseErrorServerMessage("No 'type' found in server message: '" + this + "'");
            }
            switch (str.hashCode()) {
                case -599445191:
                    break;
                case 3414:
                    if (str.equals("ka")) {
                        return PingServerMessage.INSTANCE;
                    }
                    return new ParseErrorServerMessage("Unknown type: '" + str + "' found in server message: '" + text + "'");
                case 3076010:
                    break;
                case 96784904:
                    if (str.equals("error")) {
                        Object obj2 = map.get("id");
                        str = obj2 instanceof String ? (String) obj2 : null;
                        return str != null ? new OperationErrorServerMessage(str, map.get("payload")) : new ParseErrorServerMessage("General error: " + text);
                    }
                    return new ParseErrorServerMessage("Unknown type: '" + str + "' found in server message: '" + text + "'");
                case 1198953831:
                    if (str.equals("connection_error")) {
                        return new ConnectionErrorServerMessage(map.get("payload"));
                    }
                    return new ParseErrorServerMessage("Unknown type: '" + str + "' found in server message: '" + text + "'");
                case 1270515624:
                    if (str.equals("connection_ack")) {
                        return ConnectionAckServerMessage.INSTANCE;
                    }
                    return new ParseErrorServerMessage("Unknown type: '" + str + "' found in server message: '" + text + "'");
                default:
                    return new ParseErrorServerMessage("Unknown type: '" + str + "' found in server message: '" + text + "'");
            }
        } catch (Exception unused) {
            return new ParseErrorServerMessage("Invalid JSON: '" + this + "'");
        }
    }

    /* JADX INFO: compiled from: AppSyncWsProtocol.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bJ\u001a\u0010\n\u001a\u00020\u0005*\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/apollographql/apollo/network/websocket/AppSyncWsProtocol$Companion;", "", "<init>", "()V", "buildUrl", "", "baseUrl", "authorization", "", "payload", "base64Encode", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String buildUrl$default(Companion companion, String str, Map map, Map map2, int i, Object obj) {
            if ((i & 4) != 0) {
                map2 = MapsKt.emptyMap();
            }
            return companion.buildUrl(str, map, map2);
        }

        public final String buildUrl(String baseUrl, Map<String, ? extends Object> authorization, Map<String, ? extends Object> payload) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(authorization, "authorization");
            Intrinsics.checkNotNullParameter(payload, "payload");
            return DefaultHttpRequestComposer.INSTANCE.appendQueryParameters(baseUrl, MapsKt.mapOf(TuplesKt.to("header", base64Encode(authorization)), TuplesKt.to("payload", base64Encode(payload))));
        }

        private final String base64Encode(Map<String, ? extends Object> map) {
            Buffer buffer = new Buffer();
            JsonWriters.writeAny(new BufferedSinkJsonWriter(buffer, null), map);
            return buffer.readByteString().base64();
        }
    }
}
