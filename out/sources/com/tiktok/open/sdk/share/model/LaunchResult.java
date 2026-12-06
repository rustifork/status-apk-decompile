package com.tiktok.open.sdk.share.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: LaunchResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tiktok/open/sdk/share/model/LaunchResult;", "", "result", "", "(I)V", "getResult", "()I", "component1", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "tiktok-open-sdk-share_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LaunchResult {
    private final int result;

    public static /* synthetic */ LaunchResult copy$default(LaunchResult launchResult, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = launchResult.result;
        }
        return launchResult.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getResult() {
        return this.result;
    }

    public final LaunchResult copy(int result) {
        return new LaunchResult(result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LaunchResult) && this.result == ((LaunchResult) other).result;
    }

    public int hashCode() {
        return Integer.hashCode(this.result);
    }

    public String toString() {
        return "LaunchResult(result=" + this.result + ')';
    }

    public LaunchResult(int i) {
        this.result = i;
    }

    public final int getResult() {
        return this.result;
    }
}
