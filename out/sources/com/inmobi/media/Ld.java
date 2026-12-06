package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Ld {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pd f6006a;
    public final Nk b;
    public final C2 c;
    public final Nk d;
    public final Nk e;
    public final Nk f;
    public final Nk g;

    public Ld(Md nativeBeaconMacroData, Pd trackerData) {
        Intrinsics.checkNotNullParameter(nativeBeaconMacroData, "nativeBeaconMacroData");
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        this.f6006a = trackerData;
        this.b = new Nk(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Ld$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Ld.c(this.f$0);
            }
        });
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        this.c = ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getNative().getInteraction().getClickDedupingEnabled() ? new C5018z3(nativeBeaconMacroData) : new C5001yd(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Ld$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Ld.a();
            }
        });
        this.d = new Nk(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Ld$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Ld.e(this.f$0);
            }
        });
        this.e = new Nk(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Ld$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Ld.b(this.f$0);
            }
        });
        this.f = new Nk(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Ld$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Ld.a(this.f$0);
            }
        });
        this.g = new Nk(nativeBeaconMacroData, new Function0() { // from class: com.inmobi.media.Ld$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Ld.d(this.f$0);
            }
        });
    }

    public static final List a() {
        return CollectionsKt.emptyList();
    }

    public static final List b(Ld ld) {
        return AbstractC4319a5.a("impression_shown", ld.f6006a.f6095a.f6296a);
    }

    public static final List c(Ld ld) {
        return AbstractC4319a5.a("loaded", ld.f6006a.f6095a.f6296a);
    }

    public static final List d(Ld ld) {
        return AbstractC4319a5.a("mrc50", ld.f6006a.f6095a.f6296a);
    }

    public static final List e(Ld ld) {
        return AbstractC4319a5.a("start_tracking", ld.f6006a.f6095a.f6296a);
    }

    public static final List a(Ld ld) {
        return CollectionsKt.plus((Collection) AbstractC4319a5.a("impression", ld.f6006a.f6095a.f6296a), (Iterable) Vn.a("Impression", ld.f6006a.b));
    }
}
