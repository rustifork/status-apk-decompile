package com.inmobi.media;

import android.view.View;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.mi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4672mi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InMobiNativeViewData f6579a;
    public final MediaView b;
    public final View c;

    public C4672mi(InMobiNativeViewData pubView, MediaView mediaView, View view) {
        Intrinsics.checkNotNullParameter(pubView, "pubView");
        this.f6579a = pubView;
        this.b = mediaView;
        this.c = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4672mi)) {
            return false;
        }
        C4672mi c4672mi = (C4672mi) obj;
        return Intrinsics.areEqual(this.f6579a, c4672mi.f6579a) && Intrinsics.areEqual(this.b, c4672mi.b) && Intrinsics.areEqual(this.c, c4672mi.c);
    }

    public final int hashCode() {
        int iHashCode = this.f6579a.hashCode() * 31;
        MediaView mediaView = this.b;
        int iHashCode2 = (iHashCode + (mediaView == null ? 0 : mediaView.hashCode())) * 31;
        View view = this.c;
        return iHashCode2 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        return "PublisherNativeViewData(pubView=" + this.f6579a + ", mediaView=" + this.b + ", adChoice=" + this.c + ")";
    }
}
