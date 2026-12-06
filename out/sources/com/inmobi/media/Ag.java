package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes13.dex */
public final class Ag extends Sp {
    public final Tp d;
    public Bf e;
    public final X8 f;
    public final Y9 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ag(Context context, Ej adContainer, Tp mViewableAd, CoroutineScope hybridScope, Bf bf, X8 x8, Y9 y9) {
        super(adContainer);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        Intrinsics.checkNotNullParameter(mViewableAd, "mViewableAd");
        Intrinsics.checkNotNullParameter(hybridScope, "hybridScope");
        this.d = mViewableAd;
        this.e = bf;
        this.f = x8;
        this.g = y9;
        CoroutineScope coroutineScopeA = AbstractC4772q5.a(hybridScope);
        Intrinsics.checkNotNullParameter(context, "context");
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ag", "TAG");
            ((Z9) y9).b("Ag", "initializeOMSDK called");
        }
        int i = AbstractC4670mg.f6577a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        AbstractC4670mg.a(applicationContext);
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeA, null, null, new C5032zg(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Ag ag, ContinuationImpl continuationImpl) {
        C5004yg c5004yg;
        ag.getClass();
        if (continuationImpl instanceof C5004yg) {
            c5004yg = (C5004yg) continuationImpl;
            int i = c5004yg.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5004yg.c = i - Integer.MIN_VALUE;
            } else {
                c5004yg = new C5004yg(ag, continuationImpl);
            }
        }
        Object objWithContext = c5004yg.f6841a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c5004yg.c;
        Unit unit = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            C4811rg c4811rg = C4811rg.f6687a;
            c5004yg.c = 1;
            Context context = AbstractC4674mk.f6581a;
            objWithContext = context == null ? "" : BuildersKt.withContext(Dispatchers.getIO(), new C4755pg(context, null), c5004yg);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        String str = (String) objWithContext;
        X8 x8 = ag.f;
        if (x8 == null) {
            Y9 y9 = ag.g;
            if (y9 != null) {
                Intrinsics.checkNotNullExpressionValue("Ag", "TAG");
                ((Z9) y9).a("Ag", "OmidInfo is null, cannot track ad");
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            Bf bf = ag.e;
            if (bf != null) {
                bf.a(str, x8.f6262a, x8.b, x8.d, x8.c, x8.e);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.inmobi.media.Tp
    public final View b() {
        return this.d.b();
    }

    @Override // com.inmobi.media.Tp
    public final View c() {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ag", "TAG");
            ((Z9) y9).c("Ag", "inflateView called");
        }
        return this.d.c();
    }

    @Override // com.inmobi.media.Tp
    public final boolean d() {
        Bf bf = this.e;
        return !(bf == null || bf.c == null) || this.d.d();
    }

    @Override // com.inmobi.media.Tp
    public final void e() {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ag", "TAG");
            ((Z9) y9).a("Ag", "stopTrackingForImpression");
        }
        this.d.e();
    }

    @Override // com.inmobi.media.Tp
    public final void a(View childView, FriendlyObstructionPurpose friendlyObstruction) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(friendlyObstruction, "obstructionCode");
        Bf bf = this.e;
        if (bf != null) {
            Intrinsics.checkNotNullParameter(childView, "childView");
            Intrinsics.checkNotNullParameter(friendlyObstruction, "friendlyObstruction");
            if (bf.c == null) {
                Y9 y9 = bf.b;
                if (y9 != null) {
                    ((Z9) y9).a(AbstractC4484g1.f, "Failed to addObstruction: adSession is null");
                    return;
                }
                return;
            }
            Y9 y92 = bf.b;
            if (y92 != null) {
                ((Z9) y92).a(AbstractC4484g1.f, "addObstruction");
            }
            AbstractC4772q5.a(bf.f6441a, new Z0(bf, childView, friendlyObstruction, null));
        }
    }

    @Override // com.inmobi.media.Tp
    public final void a(View childView) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Bf bf = this.e;
        if (bf != null) {
            Intrinsics.checkNotNullParameter(childView, "childView");
            if (bf.c == null) {
                return;
            }
            AbstractC4772q5.a(bf.f6441a, new C4372c1(bf, childView, null));
        }
    }

    @Override // com.inmobi.media.Tp
    public final void a(Map map) {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ag", "TAG");
            ((Z9) y9).a("Ag", "startTrackingForImpression");
        }
        this.d.a(map);
    }

    @Override // com.inmobi.media.Tp
    public final void a(Context context, byte b) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.d.a(context, b);
    }

    @Override // com.inmobi.media.Tp
    public final void a() {
        Y9 y9 = this.g;
        if (y9 != null) {
            Intrinsics.checkNotNullExpressionValue("Ag", "TAG");
            ((Z9) y9).c("Ag", "destroy");
        }
        WeakReference weakReference = this.b;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.e = null;
        this.d.a();
    }
}
