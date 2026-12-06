package expo.modules.devmenu.react;

import android.util.Log;
import com.facebook.react.devsupport.DevServerHelper;
import com.facebook.react.devsupport.DevSupportManagerBase;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.packagerconnection.JSPackagerClient;
import com.facebook.react.packagerconnection.RequestHandler;
import expo.interfaces.devmenu.ReactHostWrapper;
import expo.modules.devmenu.DevMenuManager;
import expo.modules.devmenu.helpers.DevMenuReflectionExtensionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: DevMenuPackagerCommandHandlersSwapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tJ$\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¨\u0006\r"}, d2 = {"Lexpo/modules/devmenu/react/DevMenuPackagerCommandHandlersSwapper;", "", "<init>", "()V", "swapPackagerCommandHandlers", "", "reactHost", "Lexpo/interfaces/devmenu/ReactHostWrapper;", "handlers", "", "", "Lcom/facebook/react/packagerconnection/RequestHandler;", "swapCurrentCommandHandlers", "expo-dev-menu_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevMenuPackagerCommandHandlersSwapper {
    public static final int $stable = 0;

    public final void swapPackagerCommandHandlers(ReactHostWrapper reactHost, Map<String, ? extends RequestHandler> handlers) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(reactHost, "reactHost");
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        try {
            DevSupportManager devSupportManager = reactHost.getDevSupportManager();
            if (devSupportManager == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            if (devSupportManager instanceof DevSupportManagerBase) {
                Map map = (Map) DevMenuReflectionExtensionsKt.getPrivateDeclaredFieldValue(DevSupportManagerBase.class, "customPackagerCommandHandlers", devSupportManager);
                if (map == null || (linkedHashMap = MapsKt.toMutableMap(map)) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.putAll(handlers);
                DevMenuReflectionExtensionsKt.setPrivateDeclaredFieldValue(DevSupportManagerBase.class, "customPackagerCommandHandlers", devSupportManager, linkedHashMap);
                swapCurrentCommandHandlers(reactHost, handlers);
            }
        } catch (Exception e) {
            Log.w("DevMenu", "Couldn't add packager command handlers to current client: " + e.getMessage(), e);
        }
    }

    /* JADX INFO: renamed from: expo.modules.devmenu.react.DevMenuPackagerCommandHandlersSwapper$swapCurrentCommandHandlers$1, reason: invalid class name */
    /* JADX INFO: compiled from: DevMenuPackagerCommandHandlersSwapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.devmenu.react.DevMenuPackagerCommandHandlersSwapper$swapCurrentCommandHandlers$1", f = "DevMenuPackagerCommandHandlersSwapper.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, RequestHandler> $handlers;
        final /* synthetic */ ReactHostWrapper $reactHost;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(ReactHostWrapper reactHostWrapper, Map<String, ? extends RequestHandler> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$reactHost = reactHostWrapper;
            this.$handlers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$reactHost, this.$handlers, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LinkedHashMap linkedHashMap;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e) {
                    Log.w("DevMenu", "Couldn't add packager command handlers to current client: " + e.getMessage(), e);
                    return Unit.INSTANCE;
                }
            }
            do {
                DevSupportManager devSupportManager = this.$reactHost.getDevSupportManager();
                if (devSupportManager == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                JSPackagerClient jSPackagerClient = (JSPackagerClient) DevMenuReflectionExtensionsKt.getPrivateDeclaredFieldValue(DevServerHelper.class, "packagerClient", (DevServerHelper) DevMenuReflectionExtensionsKt.getPrivateDeclaredFieldValue(DevSupportManagerBase.class, "devServerHelper", devSupportManager));
                if (jSPackagerClient != null) {
                    Map map = (Map) DevMenuReflectionExtensionsKt.getPrivateDeclaredFieldValue(JSPackagerClient.class, "requestHandlers", jSPackagerClient);
                    if (map == null || (linkedHashMap = MapsKt.toMutableMap(map)) == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.putAll(this.$handlers);
                    DevMenuReflectionExtensionsKt.setPrivateDeclaredFieldValue(JSPackagerClient.class, "requestHandlers", jSPackagerClient, linkedHashMap);
                    return Unit.INSTANCE;
                }
                this.label = 1;
            } while (DelayKt.delay(50L, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    private final void swapCurrentCommandHandlers(ReactHostWrapper reactHost, Map<String, ? extends RequestHandler> handlers) {
        BuildersKt__Builders_commonKt.launch$default(DevMenuManager.INSTANCE.getCoroutineScope(), null, null, new AnonymousClass1(reactHost, handlers, null), 3, null);
    }
}
