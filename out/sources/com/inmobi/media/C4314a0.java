package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4314a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4768q1 f6320a;
    public final Y b;
    public final C4796r1 c;
    public final AdConfig d;
    public final C4471fg e;
    public final Cm f;
    public final boolean g;

    public C4314a0(C4768q1 adManagerComponent, C4695nd mediationSpecificConfig) {
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(mediationSpecificConfig, "mediationSpecificConfig");
        this.f6320a = adManagerComponent;
        this.b = new Y(adManagerComponent.d, adManagerComponent.f);
        C4796r1 c4796r1 = adManagerComponent.f6648a;
        this.c = c4796r1;
        AdConfig adConfig = c4796r1.b;
        this.d = adConfig;
        this.e = new C4528hg(adManagerComponent.b, adManagerComponent.c).a();
        Integer num = mediationSpecificConfig.d;
        long jIntValue = num != null ? num.intValue() : 15000;
        Integer num2 = mediationSpecificConfig.d;
        this.f = new Cm(jIntValue, num2 != null ? num2.intValue() : 15000, mediationSpecificConfig.d != null ? r9.intValue() : 15000);
        this.g = adConfig.getApplyGzipReq();
    }

    public final Object a(C4774q7 c4774q7) {
        Z9 z9 = this.f6320a.c;
        if (z9 != null) {
            z9.a("AdFetchManager", "fetchAd Called");
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C4360bi c4360bi = this.c.f6672a;
        Map map = c4360bi.d;
        long j = c4360bi.f6357a;
        Context context = this.f6320a.b;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = context instanceof Activity ? "activity" : "others";
        this.c.getClass();
        return new C4708nq(new C4767q0(this.d.getUrl(), new Nm(this.d.getIncludeIds()), new C4710o0(string, map, j, str, "native", MapsKt.emptyMap(), this.c.f6672a.c, this.d.getRendering().getEnablePubMuteControl() && AbstractC4674mk.g), this.f, this.e, this.f6320a.c, this.g).a(), this.f6320a.c).a(new Function1() { // from class: com.inmobi.media.a0$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4314a0.a(this.f$0, (X) obj);
            }
        }, c4774q7);
    }

    public static final Unit a(C4314a0 c4314a0, X adFetchEvent) {
        Intrinsics.checkNotNullParameter(adFetchEvent, "adFetchEvent");
        Z9 z9 = c4314a0.f6320a.c;
        if (z9 != null) {
            z9.a("AdFetchManager", "adFetchEvent " + adFetchEvent);
        }
        c4314a0.b.a(adFetchEvent);
        return Unit.INSTANCE;
    }
}
