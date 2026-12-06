package com.superwall.sdk.paywall.view.webview;

import com.superwall.sdk.paywall.view.webview.messaging.PaywallMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: SWWebView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/superwall/sdk/paywall/view/webview/SendPaywallMessages;", "", "handle", "", "message", "Lcom/superwall/sdk/paywall/view/webview/messaging/PaywallMessage;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SendPaywallMessages {
    void handle(PaywallMessage message);
}
