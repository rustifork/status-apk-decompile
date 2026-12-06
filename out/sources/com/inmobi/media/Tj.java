package com.inmobi.media;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Tj extends AbstractC5014z implements Ok, InterfaceC4482g {
    public final Fd b;
    public final C4987y c;
    public final PublisherCallbacks d;
    public final Rk e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tj(Fd adUnit, C4987y adComponent, PublisherCallbacks publisherCallbacks, Rk stateMachine) {
        super(adComponent);
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        Intrinsics.checkNotNullParameter(publisherCallbacks, "publisherCallbacks");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.b = adUnit;
        this.c = adComponent;
        this.d = publisherCallbacks;
        this.e = stateMachine;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-RenderedState", "Initialize Called");
        }
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC4482g
    public final void j() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-RenderedState", "onDestroy");
        }
        this.e.a(new S5(this.b, null, this.c), this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(H h) {
        boolean z;
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        if (((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getNative().getInteraction().getBlockCallbackOnExpiry()) {
            C4796r1 c4796r1 = h.f5902a;
            if (Intrinsics.areEqual("native", "native")) {
                Intrinsics.checkNotNullParameter(h, "<this>");
                Intrinsics.checkNotNullParameter(h, "<this>");
                long timeToLive = h.f5902a.b.getCacheConfig("native").getTimeToLive();
                long millis = h.k;
                if (millis == -1) {
                    millis = h.j + TimeUnit.SECONDS.toMillis(timeToLive);
                }
                z = millis - System.currentTimeMillis() < 0;
            }
        }
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).b("AUM-RenderedState", "shouldBlockCallback - " + z);
        }
        return z;
    }
}
