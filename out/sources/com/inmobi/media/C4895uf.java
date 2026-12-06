package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: renamed from: com.inmobi.media.uf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4895uf extends AbstractC5014z implements Ok, Pm, InterfaceC4454f {
    public final C4922vf b;
    public final Jd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4895uf(C4922vf provider, Jd stateMachine) {
        super(provider.g.f5846a);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.b = provider;
        this.c = stateMachine;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeRenderedState", "Initialize Called");
        }
        Ok ok = this.b.g.c.c;
        J j = ok instanceof J ? (J) ok : null;
        if (j != null) {
            j.g();
        }
        C4922vf c4922vf = this.b;
        Uj uj = c4922vf.b;
        if (!uj.f6211a) {
            uj.f6211a = true;
            AbstractC4484g1 abstractC4484g1 = c4922vf.e;
            if (abstractC4484g1.c == null) {
                Y9 y9 = abstractC4484g1.b;
                if (y9 != null) {
                    ((Z9) y9).a(AbstractC4484g1.f, "Failed to startAdSession. adSession is null");
                }
            } else {
                Y9 y92 = abstractC4484g1.b;
                if (y92 != null) {
                    ((Z9) y92).a(AbstractC4484g1.f, "startAdSession");
                }
                AbstractC4772q5.a(abstractC4484g1.f6441a, new C4400d1(abstractC4484g1, null));
            }
            C4922vf c4922vf2 = this.b;
            AbstractC4484g1 abstractC4484g12 = c4922vf2.e;
            ViewGroup adView = c4922vf2.c.f6579a.getParentView();
            abstractC4484g12.getClass();
            Intrinsics.checkNotNullParameter(adView, "adView");
            if (abstractC4484g12.c == null) {
                Y9 y93 = abstractC4484g12.b;
                if (y93 != null) {
                    ((Z9) y93).a(AbstractC4484g1.f, "Failed to registerAdView. adSession is null");
                }
            } else {
                Y9 y94 = abstractC4484g12.b;
                if (y94 != null) {
                    ((Z9) y94).a(AbstractC4484g1.f, "registerAdView");
                }
                AbstractC4772q5.a(abstractC4484g12.f6441a, new C4315a1(abstractC4484g12, adView, null));
            }
            H h = this.f6852a.b;
            Intrinsics.checkNotNullParameter(h, "<this>");
            MetaInfo metaInfo = h.d;
            if (Intrinsics.areEqual(metaInfo != null ? metaInfo.getCreativeType() : null, "video")) {
                this.b.e.a(true);
            } else {
                this.b.e.a();
            }
        }
        Y9 y9L2 = l();
        if (y9L2 != null) {
            ((Z9) y9L2).a("NativeRenderedState", "listenMediaEvents - setting up media event listener");
        }
        BuildersKt__Builders_commonKt.launch$default(this.b.h, null, null, new C4498gf(((C4637ld) this.b.g.g.getValue()).e, null, this), 3, null);
        AbstractC4772q5.a(this.b.h, new C4414df(this, null));
        C4922vf c4922vf3 = this.b;
        if (c4922vf3.b.b) {
            Y9 y9L3 = l();
            if (y9L3 != null) {
                ((Z9) y9L3).a("NativeRenderedState", "Track Views Attached to Telemetry - Already triggered, skipping");
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(c4922vf3.h, null, null, new C4838sf(this, null), 3, null);
        }
        if (this.b.b.c) {
            Y9 y9L4 = l();
            if (y9L4 != null) {
                ((Z9) y9L4).a("NativeRenderedState", "Impression Tracking - Already triggered, skipping");
            }
        } else {
            H h2 = this.f6852a.b;
            Intrinsics.checkNotNullParameter(h2, "<this>");
            if (h2.m.f5880a == 0) {
                Y9 y9L5 = l();
                if (y9L5 != null) {
                    ((Z9) y9L5).a("NativeRenderedState", "Impression Event Occurred - Load (immediate fire)");
                }
                m();
            } else {
                BuildersKt__Builders_commonKt.launch$default(this.b.h, null, null, new C4726of(this, null), 3, null);
            }
        }
        if (!this.b.b.d) {
            if (AbstractC4319a5.a(this.f6852a.b, "mrc50").isEmpty()) {
                Y9 y9L6 = l();
                if (y9L6 != null) {
                    ((Z9) y9L6).a("NativeRenderedState", "MRC50 Trackers unavailable");
                }
            } else {
                Map mapA = AbstractC4929vm.a(((Dd) this.b.g.f.getValue()).f5823a);
                C4589jm c4589jm = C4589jm.f6516a;
                C4589jm.b("MRCViewable50Started", mapA, EnumC4704nm.f6602a);
                BuildersKt__Builders_commonKt.launch$default(this.b.h, null, null, new C4782qf(this, null), 3, null);
            }
        }
        C4637ld c4637ld = (C4637ld) this.b.g.g.getValue();
        MutableStateFlow windowFlow = ((Mq) this.b.l.getValue()).b;
        c4637ld.getClass();
        Intrinsics.checkNotNullParameter(windowFlow, "windowFlow");
        Z9 z9 = c4637ld.f6553a;
        if (z9 != null) {
            z9.a("MediaViewManager", "attachWindowLifecycleObserver called");
        }
        G2 g2 = c4637ld.b;
        if (g2 != null) {
            g2.a(windowFlow);
        }
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeRenderedState", "Finalize Called");
        }
        AbstractC4772q5.a(this.b.k(), new C4441ef(this, null));
        AbstractC4487g4.a(this.b.h);
        ((Fe) this.b.k.getValue()).f5869a.a();
        ((C4469fe) this.b.j.getValue()).a();
        AbstractC4547i7.a(((Mq) this.b.l.getValue()).f6041a);
    }

    @Override // com.inmobi.media.Pm
    public final void d() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeRenderedState", "unTrackViews");
        }
        C4637ld c4637ld = (C4637ld) this.b.g.g.getValue();
        Z9 z9 = c4637ld.f6553a;
        if (z9 != null) {
            z9.a("MediaViewManager", "detachObserversAndPause called");
        }
        G2 g2 = c4637ld.b;
        if (g2 != null) {
            g2.b();
        }
        C4922vf c4922vf = this.b;
        C4672mi c4672mi = c4922vf.c;
        this.c.a(new C5031zf(c4672mi.c, c4672mi.b, c4922vf.b, c4922vf.e, c4922vf.d, c4922vf.f, c4922vf.g, this.c), this);
    }

    public final void m() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeRenderedState", "fireNativeImpression - Starting impression fire");
        }
        C4922vf c4922vf = this.b;
        c4922vf.b.c = true;
        Map mapA = AbstractC4929vm.a(((Dd) c4922vf.g.f.getValue()).f5823a);
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("AdImpressionSuccessful", mapA, EnumC4704nm.f6602a);
        this.b.g.c.g();
        this.b.f.b.f.a(Uf.f6207a);
        AbstractC4484g1 abstractC4484g1 = this.b.e;
        if (abstractC4484g1.e == null) {
            Y9 y9 = abstractC4484g1.b;
            if (y9 != null) {
                ((Z9) y9).a(AbstractC4484g1.f, "Failed to registerImpression: AdEvent is null");
                return;
            }
            return;
        }
        Y9 y92 = abstractC4484g1.b;
        if (y92 != null) {
            ((Z9) y92).a(AbstractC4484g1.f, "registerImpression");
        }
        AbstractC4772q5.a(abstractC4484g1.f6441a, new C4343b1(abstractC4484g1, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0122, code lost:
    
        if (r9.a(r2, r8, r0) == r1) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.inmobi.media.InterfaceC4454f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation continuation) {
        Cif cif;
        if (continuation instanceof Cif) {
            cif = (Cif) continuation;
            int i = cif.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cif.c = i - Integer.MIN_VALUE;
            } else {
                cif = new Cif(this, (ContinuationImpl) continuation);
            }
        }
        Object obj = cif.f6491a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cif.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Y9 y9L = l();
            if (y9L != null) {
                ((Z9) y9L).a("NativeRenderedState", "onDestroy");
            }
            AbstractC4484g1 abstractC4484g1 = this.b.e;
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
            C4729oi c4729oi = (C4729oi) this.b.o.getValue();
            C4672mi pubView = this.b.c;
            c4729oi.getClass();
            Intrinsics.checkNotNullParameter(pubView, "pubView");
            pubView.f6579a.getParentView().setOnClickListener(null);
            View titleView = pubView.f6579a.getTitleView();
            if (titleView != null) {
                titleView.setOnClickListener(null);
            }
            View descriptionView = pubView.f6579a.getDescriptionView();
            if (descriptionView != null) {
                descriptionView.setOnClickListener(null);
            }
            ImageView iconView = pubView.f6579a.getIconView();
            if (iconView != null) {
                iconView.setOnClickListener(null);
            }
            View ctaView = pubView.f6579a.getCtaView();
            if (ctaView != null) {
                ctaView.setOnClickListener(null);
            }
            View advertiserView = pubView.f6579a.getAdvertiserView();
            if (advertiserView != null) {
                advertiserView.setOnClickListener(null);
            }
            View ratingView = pubView.f6579a.getRatingView();
            if (ratingView != null) {
                ratingView.setOnClickListener(null);
            }
            View view = pubView.c;
            if (view != null) {
                view.setOnClickListener(null);
            }
            C4637ld c4637ld = (C4637ld) this.b.g.g.getValue();
            cif.c = 1;
            c4637ld.getClass();
            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C4580jd(c4637ld, null), cif);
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
        this.b.d.b();
        Jd jd = this.c;
        Vd vd = new Vd();
        cif.c = 2;
    }
}
