package com.tiktok.open.sdk.share;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.tiktok.open.sdk.core.model.Base;
import com.tiktok.open.sdk.share.constants.Keys;
import com.tiktok.open.sdk.share.model.MediaContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShareRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\t\u0010!\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0014HÖ\u0001J\b\u0010'\u001a\u00020(H\u0016J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\b\u0010*\u001a\u00020#H\u0016J\u0019\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u00020\u0014X\u0096\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/tiktok/open/sdk/share/ShareRequest;", "Lcom/tiktok/open/sdk/core/model/Base$Request;", "clientKey", "", "mediaContent", "Lcom/tiktok/open/sdk/share/model/MediaContent;", "shareFormat", "Lcom/tiktok/open/sdk/share/Format;", "packageName", "resultActivityFullPath", "(Ljava/lang/String;Lcom/tiktok/open/sdk/share/model/MediaContent;Lcom/tiktok/open/sdk/share/Format;Ljava/lang/String;Ljava/lang/String;)V", "getClientKey", "()Ljava/lang/String;", "getMediaContent", "()Lcom/tiktok/open/sdk/share/model/MediaContent;", "getPackageName", "getResultActivityFullPath", "getShareFormat", "()Lcom/tiktok/open/sdk/share/Format;", "type", "", "getType$annotations", "()V", "getType", "()I", "setType", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toBundle", "Landroid/os/Bundle;", InAppPurchaseConstants.METHOD_TO_STRING, "validate", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "tiktok-open-sdk-share_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ShareRequest extends Base.Request {
    public static final Parcelable.Creator<ShareRequest> CREATOR = new Creator();
    private final String clientKey;
    private final MediaContent mediaContent;
    private final String packageName;
    private final String resultActivityFullPath;
    private final Format shareFormat;
    private int type;

    /* JADX INFO: compiled from: ShareRequest.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ShareRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShareRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShareRequest(parcel.readString(), MediaContent.CREATOR.createFromParcel(parcel), Format.valueOf(parcel.readString()), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShareRequest[] newArray(int i) {
            return new ShareRequest[i];
        }
    }

    public static /* synthetic */ ShareRequest copy$default(ShareRequest shareRequest, String str, MediaContent mediaContent, Format format, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shareRequest.clientKey;
        }
        if ((i & 2) != 0) {
            mediaContent = shareRequest.mediaContent;
        }
        if ((i & 4) != 0) {
            format = shareRequest.shareFormat;
        }
        if ((i & 8) != 0) {
            str2 = shareRequest.packageName;
        }
        if ((i & 16) != 0) {
            str3 = shareRequest.resultActivityFullPath;
        }
        String str4 = str3;
        Format format2 = format;
        return shareRequest.copy(str, mediaContent, format2, str2, str4);
    }

    public static /* synthetic */ void getType$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientKey() {
        return this.clientKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaContent getMediaContent() {
        return this.mediaContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Format getShareFormat() {
        return this.shareFormat;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResultActivityFullPath() {
        return this.resultActivityFullPath;
    }

    public final ShareRequest copy(String clientKey, MediaContent mediaContent, Format shareFormat, String packageName, String resultActivityFullPath) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(mediaContent, "mediaContent");
        Intrinsics.checkNotNullParameter(shareFormat, "shareFormat");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(resultActivityFullPath, "resultActivityFullPath");
        return new ShareRequest(clientKey, mediaContent, shareFormat, packageName, resultActivityFullPath);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareRequest)) {
            return false;
        }
        ShareRequest shareRequest = (ShareRequest) other;
        return Intrinsics.areEqual(this.clientKey, shareRequest.clientKey) && Intrinsics.areEqual(this.mediaContent, shareRequest.mediaContent) && this.shareFormat == shareRequest.shareFormat && Intrinsics.areEqual(this.packageName, shareRequest.packageName) && Intrinsics.areEqual(this.resultActivityFullPath, shareRequest.resultActivityFullPath);
    }

    public int hashCode() {
        return (((((((this.clientKey.hashCode() * 31) + this.mediaContent.hashCode()) * 31) + this.shareFormat.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.resultActivityFullPath.hashCode();
    }

    public String toString() {
        return "ShareRequest(clientKey=" + this.clientKey + ", mediaContent=" + this.mediaContent + ", shareFormat=" + this.shareFormat + ", packageName=" + this.packageName + ", resultActivityFullPath=" + this.resultActivityFullPath + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.clientKey);
        this.mediaContent.writeToParcel(parcel, flags);
        parcel.writeString(this.shareFormat.name());
        parcel.writeString(this.packageName);
        parcel.writeString(this.resultActivityFullPath);
    }

    public final String getClientKey() {
        return this.clientKey;
    }

    public final MediaContent getMediaContent() {
        return this.mediaContent;
    }

    public /* synthetic */ ShareRequest(String str, MediaContent mediaContent, Format format, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mediaContent, (i & 4) != 0 ? Format.DEFAULT : format, str2, str3);
    }

    public final Format getShareFormat() {
        return this.shareFormat;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getResultActivityFullPath() {
        return this.resultActivityFullPath;
    }

    public ShareRequest(String clientKey, MediaContent mediaContent, Format shareFormat, String packageName, String resultActivityFullPath) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(mediaContent, "mediaContent");
        Intrinsics.checkNotNullParameter(shareFormat, "shareFormat");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(resultActivityFullPath, "resultActivityFullPath");
        this.clientKey = clientKey;
        this.mediaContent = mediaContent;
        this.shareFormat = shareFormat;
        this.packageName = packageName;
        this.resultActivityFullPath = resultActivityFullPath;
        this.type = 3;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Request
    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Request
    public boolean validate() {
        if (this.shareFormat == Format.GREEN_SCREEN) {
            return this.mediaContent.getMediaPaths().size() == 1;
        }
        return this.mediaContent.validate();
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Request
    public Bundle toBundle() {
        Bundle bundle = super.toBundle(BuildConfig.SHARE_SDK_NAME, BuildConfig.SHARE_SDK_VERSION);
        bundle.putString(Keys.Share.CLIENT_KEY, getClientKey());
        bundle.putAll(getMediaContent().toBundle());
        bundle.putInt(Keys.Share.SHARE_FORMAT, getShareFormat().getFormat());
        bundle.putString(Keys.Share.CALLER_PKG, getPackageName());
        bundle.putString(Keys.Share.CALLER_LOCAL_ENTRY, getResultActivityFullPath());
        return bundle;
    }
}
