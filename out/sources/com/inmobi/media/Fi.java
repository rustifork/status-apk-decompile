package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryPurchasesParams;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Fi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f5873a;
    public BillingClient b;
    public final AtomicInteger c = new AtomicInteger(0);
    public final C4785qi d = new C4785qi();
    public final int e = 2;

    public static final void a(BillingResult billingResult, List list) {
        Intrinsics.checkNotNullParameter(billingResult, "<unused var>");
    }

    public static final void b(BillingResult billingResult, List list) {
        Intrinsics.checkNotNullParameter(billingResult, "<unused var>");
    }

    public static BillingClient b(Context context) {
        try {
            return BillingClient.newBuilder(context).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).setListener(new PurchasesUpdatedListener() { // from class: com.inmobi.media.Fi$$ExternalSyntheticLambda0
                @Override // com.android.billingclient.api.PurchasesUpdatedListener
                public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                    Fi.b(billingResult, list);
                }
            }).build();
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
            String str = "Caught an unhandled exception: " + e.getMessage();
            return null;
        } catch (NoClassDefFoundError e2) {
            Lazy lazy2 = Ba.f5784a;
            Ba.a(new C4570j3(e2));
            String str2 = "Class Not Found at run time : " + e2.getMessage();
            return null;
        }
    }

    public final void a(Context context, Function1 onComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        try {
            this.f5873a = onComplete;
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            if (string == null) {
                a(new C4869ti((short) 2236), (C4785qi) null);
                return;
            }
            BillingClient billingClient = (BillingClient) a(string).invoke(context);
            if (billingClient == null) {
                a(new C4869ti((short) 2233), (C4785qi) null);
                return;
            }
            this.b = billingClient;
            Function1 onComplete2 = new Function1() { // from class: com.inmobi.media.Fi$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Fi.a(this.f$0, (Ai) obj);
                }
            };
            Intrinsics.checkNotNullParameter(onComplete2, "onComplete");
            BillingClient billingClient2 = this.b;
            if (billingClient2 != null) {
                billingClient2.startConnection(new Bi(onComplete2, this));
            }
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
            String str = "Caught an unhandled exception: " + e.getMessage();
            a(new C4869ti((short) 2237), (C4785qi) null);
        }
    }

    public static final void b(final Fi fi, final Function1 function1, BillingResult billingResult, List purchasesResult) {
        Intrinsics.checkNotNullParameter(billingResult, "<unused var>");
        Intrinsics.checkNotNullParameter(purchasesResult, "purchasesResult");
        C4785qi c4785qi = fi.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchasesResult) {
            Purchase purchase = (Purchase) obj;
            if (purchase.getPurchaseState() == 1 && purchase.isAcknowledged()) {
                arrayList.add(obj);
            }
        }
        c4785qi.f6662a = arrayList.size();
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Fi$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Fi.b(function1, fi);
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    public static final Unit a(final Fi fi, Ai result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof C5006yi) {
            fi.a(new C4841si(String.valueOf(((C5006yi) result).f6843a)), (C4785qi) null);
            return Unit.INSTANCE;
        }
        fi.a(new Function1() { // from class: com.inmobi.media.Fi$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Fi.a(this.f$0, (C4785qi) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void b(Function1 function1, Fi fi) {
        function1.invoke(fi.d);
    }

    public static final Unit a(Fi fi, C4785qi data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (fi.c.incrementAndGet() != fi.e) {
            return Unit.INSTANCE;
        }
        int i = data.f6662a;
        if (i == 0 && data.b == 0) {
            fi.a(new C4869ti((short) 2234), (C4785qi) null);
            return Unit.INSTANCE;
        }
        StringsKt.trimMargin$default("No of In-App Purchases: " + i + "\n                                    | and No of Subscriptions: " + data.b + "\n                                ", null, 1, null);
        fi.a(C4898ui.f6753a, data);
        return Unit.INSTANCE;
    }

    public final Function1 a(String str) {
        if (StringsKt.startsWith$default(str, "6", false, 2, (Object) null)) {
            return new Ci(this);
        }
        if (StringsKt.startsWith$default(str, "7", false, 2, (Object) null)) {
            return new Di(this);
        }
        String str2 = "Forward compatible Billing Client Version detected: " + str;
        return new Ei(this);
    }

    public final void a(AbstractC4952wi abstractC4952wi, C4785qi c4785qi) {
        AbstractC4979xi.a(abstractC4952wi);
        Function1 function1 = this.f5873a;
        if (function1 != null) {
            function1.invoke(c4785qi);
        }
    }

    public static BillingClient a(Context context) {
        try {
            return BillingClient.newBuilder(context).enablePendingPurchases().setListener(new PurchasesUpdatedListener() { // from class: com.inmobi.media.Fi$$ExternalSyntheticLambda3
                @Override // com.android.billingclient.api.PurchasesUpdatedListener
                public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                    Fi.a(billingResult, list);
                }
            }).build();
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
            String str = "Caught an unhandled exception: " + e.getMessage();
            return null;
        } catch (NoClassDefFoundError e2) {
            Lazy lazy2 = Ba.f5784a;
            Ba.a(new C4570j3(e2));
            String str2 = "Class Not Found at run time : " + e2.getMessage();
            return null;
        }
    }

    public final void a(final Function1 onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        QueryPurchasesParams.Builder builderNewBuilder = QueryPurchasesParams.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        builderNewBuilder.setProductType("inapp");
        QueryPurchasesParams.Builder builderNewBuilder2 = QueryPurchasesParams.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        builderNewBuilder2.setProductType("subs");
        BillingClient billingClient = this.b;
        if (billingClient != null) {
            billingClient.queryPurchasesAsync(builderNewBuilder.build(), new PurchasesResponseListener() { // from class: com.inmobi.media.Fi$$ExternalSyntheticLambda4
                @Override // com.android.billingclient.api.PurchasesResponseListener
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    Fi.b(this.f$0, onComplete, billingResult, list);
                }
            });
        }
        BillingClient billingClient2 = this.b;
        if (billingClient2 != null) {
            billingClient2.queryPurchasesAsync(builderNewBuilder2.build(), new PurchasesResponseListener() { // from class: com.inmobi.media.Fi$$ExternalSyntheticLambda5
                @Override // com.android.billingclient.api.PurchasesResponseListener
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    Fi.a(this.f$0, onComplete, billingResult, list);
                }
            });
        }
    }

    public static final void a(final Fi fi, final Function1 function1, BillingResult billingResult, List purchasesResult) {
        Intrinsics.checkNotNullParameter(billingResult, "<unused var>");
        Intrinsics.checkNotNullParameter(purchasesResult, "purchasesResult");
        C4785qi c4785qi = fi.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchasesResult) {
            Purchase purchase = (Purchase) obj;
            if (purchase.getPurchaseState() == 1 && purchase.isAcknowledged()) {
                arrayList.add(obj);
            }
        }
        c4785qi.b = arrayList.size();
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Fi$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                Fi.a(function1, fi);
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    public static final void a(Function1 function1, Fi fi) {
        function1.invoke(fi.d);
    }
}
