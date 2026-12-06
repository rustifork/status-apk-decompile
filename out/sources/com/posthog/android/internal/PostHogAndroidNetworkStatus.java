package com.posthog.android.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import com.posthog.internal.PostHogNetworkStatus;
import com.sun.jna.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogAndroidNetworkStatus.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/posthog/android/internal/PostHogAndroidNetworkStatus;", "Lcom/posthog/internal/PostHogNetworkStatus;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "isConnected", "", "register", "", Callback.METHOD_NAME, "Lkotlin/Function0;", "unregister", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogAndroidNetworkStatus implements PostHogNetworkStatus {
    private final Context context;
    private ConnectivityManager.NetworkCallback networkCallback;

    public PostHogAndroidNetworkStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.posthog.internal.PostHogNetworkStatus
    public boolean isConnected() {
        return PostHogAndroidUtilsKt.isConnected(this.context);
    }

    @Override // com.posthog.internal.PostHogNetworkStatus
    public void register(final Function0<Unit> callback) {
        ConnectivityManager connectivityManager;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (PostHogAndroidUtilsKt.hasPermission(this.context, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = PostHogAndroidUtilsKt.connectivityManager(this.context)) != null) {
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.posthog.android.internal.PostHogAndroidNetworkStatus$register$cb$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    Intrinsics.checkNotNullParameter(network, "network");
                    callback.invoke();
                }
            };
            try {
                connectivityManager.registerDefaultNetworkCallback(networkCallback);
                this.networkCallback = networkCallback;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.posthog.internal.PostHogNetworkStatus
    public void unregister() {
        ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
        if (networkCallback == null) {
            return;
        }
        this.networkCallback = null;
        ConnectivityManager connectivityManager = PostHogAndroidUtilsKt.connectivityManager(this.context);
        if (connectivityManager == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(networkCallback);
        } catch (Throwable unused) {
        }
    }
}
