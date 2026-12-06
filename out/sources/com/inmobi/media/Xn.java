package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Xn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zn f6275a;
    public final C5001yd b;
    public final C5001yd c;
    public final C5001yd d;
    public final C5001yd e;
    public final C5001yd f;
    public final C5001yd g;
    public final Nk h;
    public final C5001yd i;
    public final C5001yd j;
    public final C5001yd k;
    public final C5001yd l;
    public final C5001yd m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C4716o6 f6276n;
    public final C5001yd o;

    public Xn(Md nativeBeaconMacroData, Zn trackerData) {
        Intrinsics.checkNotNullParameter(nativeBeaconMacroData, "nativeBeaconMacroData");
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        this.f6275a = trackerData;
        Nk nk = new Nk(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.e(this.f$0);
            }
        });
        Nk nk2 = new Nk(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.f(this.f$0);
            }
        });
        this.b = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.d(this.f$0);
            }
        });
        this.c = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.g(this.f$0);
            }
        });
        this.d = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.h(this.f$0);
            }
        });
        this.e = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.b(this.f$0);
            }
        });
        this.f = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.j(this.f$0);
            }
        });
        this.g = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.n(this.f$0);
            }
        });
        this.h = new Nk(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.c(this.f$0);
            }
        });
        this.i = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.k(this.f$0);
            }
        });
        this.j = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.o(this.f$0);
            }
        });
        this.k = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.l(this.f$0);
            }
        });
        this.l = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.m(this.f$0);
            }
        });
        this.m = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.i(this.f$0);
            }
        });
        this.f6276n = new C4716o6(nativeBeaconMacroData, trackerData, nk, nk2);
        this.o = new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Xn$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Xn.a(this.f$0);
            }
        });
    }

    public static final List b(Xn xn) {
        return xn.a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public static final List d(Xn xn) {
        return xn.a(CampaignEx.JSON_NATIVE_VIDEO_FIRST_QUARTILE, "firstQuartile");
    }

    public static final List g(Xn xn) {
        return xn.a("second_quartile", CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public static final List h(Xn xn) {
        return xn.a(CampaignEx.JSON_NATIVE_VIDEO_THIRD_QUARTILE, "thirdQuartile");
    }

    public static final List i(Xn xn) {
        return xn.a("error", "error");
    }

    public static final List j(Xn xn) {
        return xn.a("load", "loaded");
    }

    public static final List k(Xn xn) {
        return xn.a(CampaignEx.JSON_NATIVE_VIDEO_MUTE, CampaignEx.JSON_NATIVE_VIDEO_MUTE);
    }

    public static final List l(Xn xn) {
        return xn.a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public static final List m(Xn xn) {
        return xn.a(CampaignEx.JSON_NATIVE_VIDEO_RESUME, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public static final List n(Xn xn) {
        return xn.a("start", "start");
    }

    public static final List o(Xn xn) {
        return xn.a(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
    }

    public static final List a(Xn xn) {
        return AbstractC4319a5.a("companion_rendered", xn.f6275a.f6318a.f6758a);
    }

    public static final List c(Xn xn) {
        return AbstractC4319a5.a("creative_view", xn.f6275a.f6318a.f6758a);
    }

    public static final List e(Xn xn) {
        return AbstractC4319a5.a("progress_received", xn.f6275a.f6318a.f6758a);
    }

    public static final List f(Xn xn) {
        return AbstractC4319a5.a("progress_occurred", xn.f6275a.f6318a.f6758a);
    }

    public final List a(String str, String str2) {
        return CollectionsKt.plus((Collection) Vn.a(str2, this.f6275a.b), (Iterable) AbstractC4319a5.a(str, this.f6275a.f6318a.f6758a));
    }
}
