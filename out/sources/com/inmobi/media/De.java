package com.inmobi.media;

import android.view.View;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.nativeAd.MediaView;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes13.dex */
public final class De extends AbstractC5014z implements Ok, InterfaceC4454f {
    public final Ed b;
    public final Jd c;
    public final AbstractC4484g1 d;
    public final CoroutineScope e;
    public final C4960x f;
    public final Lazy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public De(Ed nativeAdUnitComponent, Jd stateMachine) {
        NativeMedia media;
        super(nativeAdUnitComponent.f5846a);
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.b = nativeAdUnitComponent;
        this.c = stateMachine;
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "<this>");
        JsonAssetObject assetsObject = nativeAdUnitComponent.b.getAssetsObject();
        CoroutineScope coroutineScope = nativeAdUnitComponent.f5846a.f6827a.e;
        this.d = Intrinsics.areEqual((assetsObject == null || (media = assetsObject.getMedia()) == null) ? null : media.getType(), "video") ? new Bf(coroutineScope, nativeAdUnitComponent.f5846a.f6827a.c) : new Cd(coroutineScope, nativeAdUnitComponent.f5846a.f6827a.c);
        this.e = AbstractC4772q5.a(k());
        C4987y adComponent = nativeAdUnitComponent.f5846a;
        JsonAssetObject assetsObject2 = nativeAdUnitComponent.b.getAssetsObject();
        Image adChoice = assetsObject2 != null ? assetsObject2.getAdChoice() : null;
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        this.f = new C4960x(adComponent.f6827a.b, adChoice, adComponent.b.f5902a.b.getNative().getAdChoiceConfig(), adComponent.f6827a.c);
        this.g = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.De$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return De.a(this.f$0);
            }
        });
    }

    public static final Nk a(final De de) {
        return new Nk(new Md(de.f6852a.f6827a.d, null, null, 30), new Function0() { // from class: com.inmobi.media.De$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return De.b(this.f$0);
            }
        });
    }

    public static final List b(De de) {
        return AbstractC4319a5.a("load_called", de.b.f5846a.b.g);
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
        AbstractC4487g4.a(this.e);
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeLoadingState", "Initialize Called - starting inflation process");
        }
        BuildersKt__Builders_commonKt.launch$default(this.e, null, null, new C4809re(this, null), 3, null);
    }

    @Override // com.inmobi.media.InterfaceC4454f
    public final Object a(Continuation continuation) {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeLoadingState", "onDestroy");
        }
        Object objA = this.c.a(new Vd(), this, (ContinuationImpl) continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Deferred deferred, ContinuationImpl continuationImpl) {
        Be be;
        if (continuationImpl instanceof Be) {
            be = (Be) continuationImpl;
            int i = be.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                be.c = i - Integer.MIN_VALUE;
            } else {
                be = new Be(this, continuationImpl);
            }
        }
        Object objAwait = be.f5786a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = be.c;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                be.c = 1;
                objAwait = deferred.await(be);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            View view = (View) objAwait;
            Y9 y9L = l();
            if (y9L != null) {
                ((Z9) y9L).a("NativeLoadingState", "waitForAdChoiceView - ad choice view inflated successfully");
            }
            return view;
        } catch (Exception e) {
            Z9 z9 = this.b.f5846a.f6827a.c;
            if (z9 == null) {
                return null;
            }
            z9.b("NativeLoadingState", "AdChoiceView inflation failed: " + e);
            return null;
        }
    }

    public final void a(MediaView mediaView, View view, Nd nd) {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeLoadingState", "onInflateSuccess - transitioning to loaded state (mediaView: " + (mediaView != null) + ", adChoice: " + (view != null) + ")");
        }
        this.c.a(new C4781qe(mediaView, view, this.d, nd, this.b, this.c), this);
    }

    public final void a(short s) {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeLoadingState", "transitionToFailedState - errorCode: " + ((int) s));
        }
        this.c.a(new Xd(s, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.b, this.c), this);
    }
}
