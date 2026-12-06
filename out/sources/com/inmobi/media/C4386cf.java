package com.inmobi.media;

import android.view.View;
import com.inmobi.media.ads.nativeAd.InMobiNativeImage;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4386cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6373a;
    public final String b;
    public final InMobiNativeImage c;
    public final String d;
    public final JSONObject e;
    public final String f;
    public final Float g;
    public final boolean h;
    public final MediaView i;
    public final View j;

    public C4386cf(String str, String str2, InMobiNativeImage iconImage, String str3, JSONObject extras, String str4, Float f, boolean z, MediaView mediaView, View view) {
        Intrinsics.checkNotNullParameter(iconImage, "iconImage");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.f6373a = str;
        this.b = str2;
        this.c = iconImage;
        this.d = str3;
        this.e = extras;
        this.f = str4;
        this.g = f;
        this.h = z;
        this.i = mediaView;
        this.j = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4386cf)) {
            return false;
        }
        C4386cf c4386cf = (C4386cf) obj;
        return Intrinsics.areEqual(this.f6373a, c4386cf.f6373a) && Intrinsics.areEqual(this.b, c4386cf.b) && Intrinsics.areEqual(this.c, c4386cf.c) && Intrinsics.areEqual(this.d, c4386cf.d) && Intrinsics.areEqual(this.e, c4386cf.e) && Intrinsics.areEqual(this.f, c4386cf.f) && Intrinsics.areEqual((Object) this.g, (Object) c4386cf.g) && this.h == c4386cf.h && Intrinsics.areEqual(this.i, c4386cf.i) && Intrinsics.areEqual(this.j, c4386cf.j);
    }

    public final int hashCode() {
        String str = this.f6373a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.d;
        int iHashCode3 = (this.e.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.g;
        int iHashCode5 = (Boolean.hashCode(this.h) + ((iHashCode4 + (f == null ? 0 : f.hashCode())) * 31)) * 31;
        MediaView mediaView = this.i;
        int iHashCode6 = (iHashCode5 + (mediaView == null ? 0 : mediaView.hashCode())) * 31;
        View view = this.j;
        return iHashCode6 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        return "NativePubData(title=" + this.f6373a + ", description=" + this.b + ", iconImage=" + this.c + ", ctaText=" + this.d + ", extras=" + this.e + ", sponsored=" + this.f + ", adRating=" + this.g + ", isVideo=" + this.h + ", mediaView=" + this.i + ", adChoiceIcon=" + this.j + ")";
    }
}
