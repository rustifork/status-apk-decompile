package com.inmobi.media;

import com.inmobi.ads.controllers.PublisherCallbacks;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4866tf extends Tj implements InterfaceC4479fo, Pm {
    public final Fd f;
    public final C4987y g;
    public final PublisherCallbacks h;
    public final Rk i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4866tf(Fd adUnit, C4987y adComponent, PublisherCallbacks publisherCallbacks, Rk stateMachine) {
        super(adUnit, adComponent, publisherCallbacks, stateMachine);
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        Intrinsics.checkNotNullParameter(publisherCallbacks, "publisherCallbacks");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.f = adUnit;
        this.g = adComponent;
        this.h = publisherCallbacks;
        this.i = stateMachine;
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void a(boolean z) {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeRenderedState", "onAudioStateChanged " + z);
        }
        AbstractC4772q5.a(k(), new C4527hf(this, z, null));
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void b() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeRenderedState", "onVideoPaused");
        }
        AbstractC4772q5.a(k(), new C4611kf(this, null));
    }

    @Override // com.inmobi.media.Pm
    public final void d() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeRenderedState", "unTrackViews - stopping view tracking");
        }
        this.i.a(new C5003yf(this.f, this.g, this.h, this.i), this);
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void f() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeRenderedState", "onVideoStarted");
        }
        AbstractC4772q5.a(k(), new C4669mf(this, null));
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void h() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeRenderedState", "onVideoCompleted");
        }
        AbstractC4772q5.a(k(), new C4582jf(this, null));
    }

    @Override // com.inmobi.media.InterfaceC4479fo
    public final void i() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-NativeRenderedState", "onVideoResumed");
        }
        AbstractC4772q5.a(k(), new C4639lf(this, null));
    }
}
