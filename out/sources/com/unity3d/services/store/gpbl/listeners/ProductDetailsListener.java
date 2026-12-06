package com.unity3d.services.store.gpbl.listeners;

import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProductDetailsListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/unity3d/services/store/gpbl/listeners/ProductDetailsListener;", "", "onProductDetailsResponse", "", "billingResultBridge", "Lcom/unity3d/services/store/gpbl/bridges/BillingResultBridge;", "productDetailsJson", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ProductDetailsListener {
    void onProductDetailsResponse(BillingResultBridge billingResultBridge, String productDetailsJson);
}
