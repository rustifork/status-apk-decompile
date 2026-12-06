package com.inmobi.media;

import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4349b7 extends AbstractC4406d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaView f6350a;
    public final C4957wn b;

    public C4349b7(MediaView mediaView, C4957wn c4957wn) {
        Intrinsics.checkNotNullParameter(mediaView, "mediaView");
        this.f6350a = mediaView;
        this.b = c4957wn;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4349b7)) {
            return false;
        }
        C4349b7 c4349b7 = (C4349b7) obj;
        return Intrinsics.areEqual(this.f6350a, c4349b7.f6350a) && Intrinsics.areEqual(this.b, c4349b7.b);
    }

    public final int hashCode() {
        int iHashCode = this.f6350a.hashCode() * 31;
        C4957wn c4957wn = this.b;
        return iHashCode + (c4957wn == null ? 0 : c4957wn.hashCode());
    }

    public final String toString() {
        return "Success(mediaView=" + this.f6350a + ", vastBeaconData=" + this.b + ")";
    }
}
