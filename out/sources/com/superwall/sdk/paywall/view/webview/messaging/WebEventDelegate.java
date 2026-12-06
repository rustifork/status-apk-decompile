package com.superwall.sdk.paywall.view.webview.messaging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RawWebMessageHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/superwall/sdk/paywall/view/webview/messaging/WebEventDelegate;", "", "handle", "", "message", "Lcom/superwall/sdk/paywall/view/webview/messaging/PaywallMessage;", "(Lcom/superwall/sdk/paywall/view/webview/messaging/PaywallMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WebEventDelegate {
    Object handle(PaywallMessage paywallMessage, Continuation<? super Unit> continuation);
}
