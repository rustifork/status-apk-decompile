package com.inmobi.media;

import android.content.Context;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Bi implements BillingClientStateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fi f5788a;
    public final /* synthetic */ Function1 b;

    public Bi(Function1 function1, Fi fi) {
        this.f5788a = fi;
        this.b = function1;
    }

    public static final void a(Function1 function1, Ai ai) {
        function1.invoke(ai);
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingServiceDisconnected() {
        this.f5788a.getClass();
        final Function1 function1 = this.b;
        final Fi fi = this.f5788a;
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Bi$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Bi.a(function1, fi);
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingSetupFinished(BillingResult billingResult) {
        final Ai c5006yi;
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        this.f5788a.getClass();
        String str = "onBillingSetupFinished - " + billingResult;
        if (billingResult.getResponseCode() == 0) {
            c5006yi = C5034zi.f6865a;
        } else {
            int responseCode = billingResult.getResponseCode();
            String debugMessage = billingResult.getDebugMessage();
            Intrinsics.checkNotNullExpressionValue(debugMessage, "getDebugMessage(...)");
            c5006yi = new C5006yi(debugMessage, responseCode);
        }
        final Function1 function1 = this.b;
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Bi$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Bi.a(function1, c5006yi);
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    public static final void a(Function1 function1, Fi fi) {
        fi.getClass();
        function1.invoke(new C5006yi("Billing Service Disconnected", -1));
    }
}
