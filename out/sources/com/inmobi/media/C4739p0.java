package com.inmobi.media;

import com.inmobi.ads.WatermarkData;
import com.inmobi.media.ads.network.common.model.AdQualityControl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4739p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6627a;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final AbstractC4683n1 i;
    public final String j;
    public final LinkedHashMap k;
    public final Boolean l;
    public final WatermarkData m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AdQualityControl f6628n;
    public final byte o;
    public final LinkedHashSet p;
    public final String q;
    public final String r;
    public final Ij s;
    public final Z9 t;

    public C4739p0(String str, boolean z, long j, boolean z2, String str2, String str3, String str4, String str5, AbstractC4683n1 abstractC4683n1, String str6, LinkedHashMap linkedHashMap, Boolean bool, WatermarkData watermarkData, AdQualityControl adQualityControl, byte b, LinkedHashSet linkedHashSet, String str7, String landingScheme, Ij ij, Z9 z9) {
        Intrinsics.checkNotNullParameter(landingScheme, "landingScheme");
        this.f6627a = str;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = abstractC4683n1;
        this.j = str6;
        this.k = linkedHashMap;
        this.l = bool;
        this.m = watermarkData;
        this.f6628n = adQualityControl;
        this.o = b;
        this.p = linkedHashSet;
        this.q = str7;
        this.r = landingScheme;
        this.s = ij;
        this.t = z9;
    }

    public static C4739p0 a(C4739p0 c4739p0, Ij ij, int i) {
        boolean z;
        Ij ij2;
        String str = c4739p0.f6627a;
        boolean z2 = c4739p0.b;
        long j = c4739p0.c;
        boolean z3 = c4739p0.d;
        String str2 = c4739p0.e;
        String str3 = c4739p0.f;
        String str4 = c4739p0.g;
        String str5 = c4739p0.h;
        String str6 = c4739p0.j;
        LinkedHashMap linkedHashMap = c4739p0.k;
        Boolean bool = c4739p0.l;
        WatermarkData watermarkData = (i & 4096) != 0 ? c4739p0.m : null;
        AdQualityControl adQualityControl = c4739p0.f6628n;
        byte b = c4739p0.o;
        LinkedHashSet linkedHashSet = c4739p0.p;
        String str7 = c4739p0.q;
        String landingScheme = c4739p0.r;
        if ((i & 524288) != 0) {
            z = z2;
            ij2 = c4739p0.s;
        } else {
            z = z2;
            ij2 = ij;
        }
        Z9 z9 = c4739p0.t;
        Intrinsics.checkNotNullParameter(landingScheme, "landingScheme");
        return new C4739p0(str, z, j, z3, str2, str3, str4, str5, null, str6, linkedHashMap, bool, watermarkData, adQualityControl, b, linkedHashSet, str7, landingScheme, ij2, z9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4739p0)) {
            return false;
        }
        C4739p0 c4739p0 = (C4739p0) obj;
        return Intrinsics.areEqual(this.f6627a, c4739p0.f6627a) && this.b == c4739p0.b && this.c == c4739p0.c && this.d == c4739p0.d && Intrinsics.areEqual(this.e, c4739p0.e) && Intrinsics.areEqual(this.f, c4739p0.f) && Intrinsics.areEqual(this.g, c4739p0.g) && Intrinsics.areEqual(this.h, c4739p0.h) && Intrinsics.areEqual(this.i, c4739p0.i) && Intrinsics.areEqual(this.j, c4739p0.j) && Intrinsics.areEqual(this.k, c4739p0.k) && Intrinsics.areEqual(this.l, c4739p0.l) && Intrinsics.areEqual(this.m, c4739p0.m) && Intrinsics.areEqual(this.f6628n, c4739p0.f6628n) && this.o == c4739p0.o && Intrinsics.areEqual(this.p, c4739p0.p) && Intrinsics.areEqual(this.q, c4739p0.q) && Intrinsics.areEqual(this.r, c4739p0.r) && Intrinsics.areEqual(this.s, c4739p0.s) && Intrinsics.areEqual(this.t, c4739p0.t);
    }

    public final int hashCode() {
        String str = this.f6627a;
        int iHashCode = (Boolean.hashCode(this.d) + ((Long.hashCode(this.c) + ((Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31)) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode3 = (this.g.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AbstractC4683n1 abstractC4683n1 = this.i;
        int iHashCode5 = (iHashCode4 + (abstractC4683n1 == null ? 0 : abstractC4683n1.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LinkedHashMap linkedHashMap = this.k;
        int iHashCode7 = (this.l.hashCode() + ((iHashCode6 + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31)) * 31;
        WatermarkData watermarkData = this.m;
        int iHashCode8 = (iHashCode7 + (watermarkData == null ? 0 : watermarkData.hashCode())) * 31;
        AdQualityControl adQualityControl = this.f6628n;
        int iHashCode9 = (this.p.hashCode() + ((Byte.hashCode(this.o) + ((iHashCode8 + (adQualityControl == null ? 0 : adQualityControl.hashCode())) * 31)) * 31)) * 31;
        String str6 = this.q;
        int iHashCode10 = (this.r.hashCode() + ((Boolean.hashCode(false) + ((iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31)) * 31;
        Ij ij = this.s;
        int iHashCode11 = (iHashCode10 + (ij == null ? 0 : ij.hashCode())) * 31;
        Z9 z9 = this.t;
        return Long.hashCode(-1L) + ((iHashCode11 + (z9 != null ? z9.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.f6627a;
        boolean z = this.b;
        long j = this.c;
        boolean z2 = this.d;
        String str2 = this.e;
        String str3 = this.f;
        String str4 = this.g;
        String str5 = this.h;
        AbstractC4683n1 abstractC4683n1 = this.i;
        String str6 = this.j;
        LinkedHashMap linkedHashMap = this.k;
        Boolean bool = this.l;
        WatermarkData watermarkData = this.m;
        AdQualityControl adQualityControl = this.f6628n;
        byte b = this.o;
        return "AdMetaData(adType=" + str + ", isImmersiveMode=" + z + ", placementId=" + j + ", allowAutoRedirection=" + z2 + ", creativeId=" + str2 + ", creativeType=" + str3 + ", markupTypeAdUnit=" + str4 + ", adSize=" + str5 + ", adPodHandler=" + abstractC4683n1 + ", contentURL=" + str6 + ", telemetryManagerMap=" + linkedHashMap + ", isHardwareAccelerationDisabled=" + bool + ", watermarkData=" + watermarkData + ", adQualityControl=" + adQualityControl + ", placementType=" + ((int) b) + ", viewabilityTrackers=" + this.p + ", impressionId=" + this.q + ", isInAppBrowser=false, landingScheme=" + this.r + ", renderViewMetaData=" + this.s + ", logger=" + this.t + ", viewTouchTimestamp=-1)";
    }
}
