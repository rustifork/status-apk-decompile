package com.tiktok.open.sdk.share;

import android.os.Bundle;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.tiktok.open.sdk.core.model.Base;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShareResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003JH\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\f¨\u0006$"}, d2 = {"Lcom/tiktok/open/sdk/share/ShareResponse;", "Lcom/tiktok/open/sdk/core/model/Base$Response;", "state", "", "errorCode", "", "subErrorCode", "errorMsg", "extras", "Landroid/os/Bundle;", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Landroid/os/Bundle;)V", "getErrorCode", "()I", "getErrorMsg", "()Ljava/lang/String;", "getExtras", "()Landroid/os/Bundle;", "getState", "getSubErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "type", "getType", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Landroid/os/Bundle;)Lcom/tiktok/open/sdk/share/ShareResponse;", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "tiktok-open-sdk-share_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ShareResponse extends Base.Response {
    private final int errorCode;
    private final String errorMsg;
    private final Bundle extras;
    private final String state;
    private final Integer subErrorCode;
    private final int type;

    public static /* synthetic */ ShareResponse copy$default(ShareResponse shareResponse, String str, int i, Integer num, String str2, Bundle bundle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shareResponse.state;
        }
        if ((i2 & 2) != 0) {
            i = shareResponse.getErrorCode();
        }
        if ((i2 & 4) != 0) {
            num = shareResponse.subErrorCode;
        }
        if ((i2 & 8) != 0) {
            str2 = shareResponse.getErrorMsg();
        }
        if ((i2 & 16) != 0) {
            bundle = shareResponse.getExtras();
        }
        Bundle bundle2 = bundle;
        Integer num2 = num;
        return shareResponse.copy(str, i, num2, str2, bundle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public final int component2() {
        return getErrorCode();
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSubErrorCode() {
        return this.subErrorCode;
    }

    public final String component4() {
        return getErrorMsg();
    }

    public final Bundle component5() {
        return getExtras();
    }

    public final ShareResponse copy(String state, int errorCode, Integer subErrorCode, String errorMsg, Bundle extras) {
        return new ShareResponse(state, errorCode, subErrorCode, errorMsg, extras);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareResponse)) {
            return false;
        }
        ShareResponse shareResponse = (ShareResponse) other;
        return Intrinsics.areEqual(this.state, shareResponse.state) && getErrorCode() == shareResponse.getErrorCode() && Intrinsics.areEqual(this.subErrorCode, shareResponse.subErrorCode) && Intrinsics.areEqual(getErrorMsg(), shareResponse.getErrorMsg()) && Intrinsics.areEqual(getExtras(), shareResponse.getExtras());
    }

    public int hashCode() {
        String str = this.state;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(getErrorCode())) * 31;
        Integer num = this.subErrorCode;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (getErrorMsg() == null ? 0 : getErrorMsg().hashCode())) * 31) + (getExtras() != null ? getExtras().hashCode() : 0);
    }

    public String toString() {
        return "ShareResponse(state=" + ((Object) this.state) + ", errorCode=" + getErrorCode() + ", subErrorCode=" + this.subErrorCode + ", errorMsg=" + ((Object) getErrorMsg()) + ", extras=" + getExtras() + ')';
    }

    public /* synthetic */ ShareResponse(String str, int i, Integer num, String str2, Bundle bundle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, num, str2, (i2 & 16) != 0 ? null : bundle);
    }

    public final String getState() {
        return this.state;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Response
    public int getErrorCode() {
        return this.errorCode;
    }

    public final Integer getSubErrorCode() {
        return this.subErrorCode;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Response
    public String getErrorMsg() {
        return this.errorMsg;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Response
    public Bundle getExtras() {
        return this.extras;
    }

    public ShareResponse(String str, int i, Integer num, String str2, Bundle bundle) {
        this.state = str;
        this.errorCode = i;
        this.subErrorCode = num;
        this.errorMsg = str2;
        this.extras = bundle;
        this.type = 4;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Response
    public int getType() {
        return this.type;
    }
}
