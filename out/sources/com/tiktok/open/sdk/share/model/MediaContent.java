package com.tiktok.open.sdk.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.tiktok.open.sdk.share.MediaType;
import com.tiktok.open.sdk.share.constants.Keys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\u0006\u0010\u001a\u001a\u00020\u0013J\u0019\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0011HÖ\u0001R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/tiktok/open/sdk/share/model/MediaContent;", "Landroid/os/Parcelable;", "mediaType", "Lcom/tiktok/open/sdk/share/MediaType;", "mediaPaths", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "(Lcom/tiktok/open/sdk/share/MediaType;Ljava/util/ArrayList;)V", "getMediaPaths", "()Ljava/util/ArrayList;", "getMediaType", "()Lcom/tiktok/open/sdk/share/MediaType;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toBundle", "Landroid/os/Bundle;", InAppPurchaseConstants.METHOD_TO_STRING, "validate", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "tiktok-open-sdk-share_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MediaContent implements Parcelable {
    public static final Parcelable.Creator<MediaContent> CREATOR = new Creator();
    private final ArrayList<String> mediaPaths;
    private final MediaType mediaType;

    /* JADX INFO: compiled from: MediaContent.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MediaContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MediaContent(MediaType.valueOf(parcel.readString()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaContent[] newArray(int i) {
            return new MediaContent[i];
        }
    }

    /* JADX INFO: compiled from: MediaContent.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaType.valuesCustom().length];
            iArr[MediaType.IMAGE.ordinal()] = 1;
            iArr[MediaType.VIDEO.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaContent copy$default(MediaContent mediaContent, MediaType mediaType, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = mediaContent.mediaType;
        }
        if ((i & 2) != 0) {
            arrayList = mediaContent.mediaPaths;
        }
        return mediaContent.copy(mediaType, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public final ArrayList<String> component2() {
        return this.mediaPaths;
    }

    public final MediaContent copy(MediaType mediaType, ArrayList<String> mediaPaths) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(mediaPaths, "mediaPaths");
        return new MediaContent(mediaType, mediaPaths);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaContent)) {
            return false;
        }
        MediaContent mediaContent = (MediaContent) other;
        return this.mediaType == mediaContent.mediaType && Intrinsics.areEqual(this.mediaPaths, mediaContent.mediaPaths);
    }

    public int hashCode() {
        return (this.mediaType.hashCode() * 31) + this.mediaPaths.hashCode();
    }

    public String toString() {
        return "MediaContent(mediaType=" + this.mediaType + ", mediaPaths=" + this.mediaPaths + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.mediaType.name());
        parcel.writeStringList(this.mediaPaths);
    }

    public MediaContent(MediaType mediaType, ArrayList<String> mediaPaths) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(mediaPaths, "mediaPaths");
        this.mediaType = mediaType;
        this.mediaPaths = mediaPaths;
    }

    public final ArrayList<String> getMediaPaths() {
        return this.mediaPaths;
    }

    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public final Bundle toBundle() {
        String str;
        int i = WhenMappings.$EnumSwitchMapping$0[this.mediaType.ordinal()];
        if (i == 1) {
            str = Keys.IMAGE_PATH;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = Keys.VIDEO_PATH;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(str, getMediaPaths());
        return bundle;
    }

    public final boolean validate() {
        return !this.mediaPaths.isEmpty();
    }
}
