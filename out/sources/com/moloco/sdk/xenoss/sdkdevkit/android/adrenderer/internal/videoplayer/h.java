package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.view.View;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.Q;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes14.dex */
public final class h {
    public static final Flow<Boolean> b(Q q, View view) {
        Flow<Boolean> flowA;
        return (view == null || (flowA = q.a(view)) == null) ? FlowKt.flowOf(Boolean.FALSE) : flowA;
    }
}
