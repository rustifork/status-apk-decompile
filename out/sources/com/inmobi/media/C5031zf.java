package com.inmobi.media;

import android.view.View;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: com.inmobi.media.zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5031zf implements Ok, Pi, InterfaceC4454f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6862a;
    public final MediaView b;
    public final Uj c;
    public final AbstractC4484g1 d;
    public final C4431e5 e;
    public final Nd f;
    public final Ed g;
    public final Jd h;

    public C5031zf(View view, MediaView mediaView, Uj renderedStateCache, AbstractC4484g1 adSessionManager, C4431e5 contextualDataHandler, Nd nativeBeaconProcessor, Ed nativeAdUnitComponent, Jd stateMachine) {
        Intrinsics.checkNotNullParameter(renderedStateCache, "renderedStateCache");
        Intrinsics.checkNotNullParameter(adSessionManager, "adSessionManager");
        Intrinsics.checkNotNullParameter(contextualDataHandler, "contextualDataHandler");
        Intrinsics.checkNotNullParameter(nativeBeaconProcessor, "nativeBeaconProcessor");
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.f6862a = view;
        this.b = mediaView;
        this.c = renderedStateCache;
        this.d = adSessionManager;
        this.e = contextualDataHandler;
        this.f = nativeBeaconProcessor;
        this.g = nativeAdUnitComponent;
        this.h = stateMachine;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        C4445ej c4445ej;
        Z9 z9 = this.g.f5846a.f6827a.c;
        if (z9 == null || (c4445ej = z9.f6308a) == null) {
            return;
        }
        c4445ej.a();
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    @Override // com.inmobi.media.Pi
    public final void a(InMobiNativeViewData nativeViewData) {
        Intrinsics.checkNotNullParameter(nativeViewData, "nativeViewData");
        this.h.a(new C4895uf(new C4922vf(this.c, new C4672mi(nativeViewData, this.b, this.f6862a), this.e, this.d, this.f, this.g), this.h), this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
    
        if (r9.a(r2, r8, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.inmobi.media.InterfaceC4454f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation continuation) {
        C4976xf c4976xf;
        if (continuation instanceof C4976xf) {
            c4976xf = (C4976xf) continuation;
            int i = c4976xf.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4976xf.c = i - Integer.MIN_VALUE;
            } else {
                c4976xf = new C4976xf(this, (ContinuationImpl) continuation);
            }
        }
        Object obj = c4976xf.f6817a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4976xf.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC4484g1 abstractC4484g1 = this.d;
            if (abstractC4484g1.c == null) {
                Y9 y9 = abstractC4484g1.b;
                if (y9 != null) {
                    ((Z9) y9).a(AbstractC4484g1.f, "Failed to stopAdSession. adSession is null");
                }
            } else {
                Y9 y92 = abstractC4484g1.b;
                if (y92 != null) {
                    ((Z9) y92).a(AbstractC4484g1.f, "stopAdSession");
                }
                AbstractC4772q5.a(abstractC4484g1.f6441a, new C4427e1(abstractC4484g1, null));
            }
            C4637ld c4637ld = (C4637ld) this.g.g.getValue();
            c4976xf.c = 1;
            c4637ld.getClass();
            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C4580jd(c4637ld, null), c4976xf);
            if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.e.b();
        Jd jd = this.h;
        Vd vd = new Vd();
        c4976xf.c = 2;
    }
}
