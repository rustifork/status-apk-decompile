package com.superwall.sdk.analytics.internal.trackable;

import com.superwall.sdk.analytics.superwall.SuperwallEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: TrackableSuperwallEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/superwall/sdk/analytics/internal/trackable/TrackableSuperwallEvent;", "Lcom/superwall/sdk/analytics/internal/trackable/Trackable;", "superwallPlacement", "Lcom/superwall/sdk/analytics/superwall/SuperwallEvent;", "getSuperwallPlacement", "()Lcom/superwall/sdk/analytics/superwall/SuperwallEvent;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TrackableSuperwallEvent extends Trackable {
    SuperwallEvent getSuperwallPlacement();
}
