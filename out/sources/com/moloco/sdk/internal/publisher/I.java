package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class I implements RewardedInterstitialAd, s, FullscreenAd<RewardedInterstitialAdShowListener> {
    public static final a e = new a(null);
    public static final String f = "reward_on_skip_visible";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w<RewardedInterstitialAdShowListener> f8790a;
    public final String b;
    public final com.moloco.sdk.internal.services.config.a c;
    public final MetricsRecorder d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void a() {
        }

        public a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public I(w<? super RewardedInterstitialAdShowListener> fullscreenAd, String adUnitId, com.moloco.sdk.internal.services.config.a configService, MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(fullscreenAd, "fullscreenAd");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(configService, "configService");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f8790a = fullscreenAd;
        this.b = adUnitId;
        this.c = configService;
        this.d = metricsRecorder;
    }

    public static final Boolean b(I i) {
        return i.f8790a.f();
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j c(I i) {
        return i.f8790a.b();
    }

    @Override // com.moloco.sdk.internal.publisher.s
    public void a(long j, long j2) {
        this.f8790a.a(j, j2);
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public void destroy() {
        this.f8790a.destroy();
    }

    @Override // com.moloco.sdk.internal.publisher.s
    /* JADX INFO: renamed from: getCreateAdObjectDuration-UwyO8pc */
    public long mo12807getCreateAdObjectDurationUwyO8pc() {
        return this.f8790a.mo12807getCreateAdObjectDurationUwyO8pc();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public boolean isLoaded() {
        return this.f8790a.isLoaded();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public void load(String bidResponseJson, AdLoad.Listener listener) {
        Intrinsics.checkNotNullParameter(bidResponseJson, "bidResponseJson");
        this.f8790a.load(bidResponseJson, listener);
    }

    @Override // com.moloco.sdk.internal.publisher.s
    /* JADX INFO: renamed from: setCreateAdObjectDuration-LRDsOJo */
    public void mo12808setCreateAdObjectDurationLRDsOJo(long j) {
        this.f8790a.mo12808setCreateAdObjectDurationLRDsOJo(j);
    }

    public static final com.moloco.sdk.internal.ortb.model.D a(I i) {
        return i.f8790a.d();
    }

    @Override // com.moloco.sdk.publisher.FullscreenAd
    public void show(RewardedInterstitialAdShowListener rewardedInterstitialAdShowListener) {
        final K k = new K(new L(rewardedInterstitialAdShowListener, new Function0() { // from class: com.moloco.sdk.internal.publisher.I$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return I.a(this.f$0);
            }
        }, com.moloco.sdk.internal.A.b()), this.f8790a.b() == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.f9826a, new Function0() { // from class: com.moloco.sdk.internal.publisher.I$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return I.b(this.f$0);
            }
        }, this.b, this.c.a(f), new Function0() { // from class: com.moloco.sdk.internal.publisher.I$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return I.c(this.f$0);
            }
        }, this.d);
        this.f8790a.a(new Function1() { // from class: com.moloco.sdk.internal.publisher.I$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return I.a(k, this, ((Boolean) obj).booleanValue());
            }
        });
        this.f8790a.a(new Function0() { // from class: com.moloco.sdk.internal.publisher.I$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return I.a(k);
            }
        });
        this.f8790a.show(k);
    }

    public static final Unit a(K k, I i, boolean z) {
        k.onRewardedVideoCompleted(MolocoAdKt.createAdInfo$default(i.b, null, null, 6, null));
        return Unit.INSTANCE;
    }

    public static final Unit a(K k) {
        k.a();
        return Unit.INSTANCE;
    }
}
