package com.inmobi.media;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Xl extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        ConcurrentHashMap concurrentHashMap = Yl.f6298a;
        Intrinsics.checkNotNullExpressionValue("Yl", "access$getTAG$p(...)");
        super.onAvailable(network);
        ((C4974xd) AbstractC4674mk.f.getValue()).b(new C4458f3(10, 4, "available"));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        ConcurrentHashMap concurrentHashMap = Yl.f6298a;
        Intrinsics.checkNotNullExpressionValue("Yl", "access$getTAG$p(...)");
        super.onLost(network);
        ((C4974xd) AbstractC4674mk.f.getValue()).b(new C4458f3(10, 4, "lost"));
    }
}
