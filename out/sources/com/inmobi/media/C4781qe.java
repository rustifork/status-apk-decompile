package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import com.inmobi.ads.InMobiNative;
import com.inmobi.media.ads.nativeAd.InMobiNativeImage;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import com.inmobi.media.ads.nativeAd.MediaView;
import com.inmobi.media.ads.network.inmobiJson.model.AppMetrics;
import com.inmobi.media.ads.network.inmobiJson.model.CTA;
import com.inmobi.media.ads.network.inmobiJson.model.Description;
import com.inmobi.media.ads.network.inmobiJson.model.Icon;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import com.inmobi.media.ads.network.inmobiJson.model.Sponsored;
import com.inmobi.media.ads.network.inmobiJson.model.Title;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.qe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4781qe extends AbstractC5014z implements Ok, Pi, InterfaceC4454f {
    public final MediaView b;
    public final View c;
    public final AbstractC4484g1 d;
    public final Nd e;
    public final Ed f;
    public final Jd g;
    public final C4431e5 h;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4781qe(MediaView mediaView, View view, AbstractC4484g1 adSessionManager, Nd nativeBeaconProcessor, Ed nativeAdUnitComponent, Jd stateMachine) {
        Intrinsics.checkNotNullParameter(adSessionManager, "adSessionManager");
        Intrinsics.checkNotNullParameter(nativeBeaconProcessor, "nativeBeaconProcessor");
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        C4987y c4987y = nativeAdUnitComponent.f5846a;
        super(c4987y);
        this.b = mediaView;
        this.c = view;
        this.d = adSessionManager;
        this.e = nativeBeaconProcessor;
        this.f = nativeAdUnitComponent;
        this.g = stateMachine;
        H h = c4987y.b;
        this.h = new C4431e5(h.h, h.f5902a.f6672a.f6357a);
    }

    @Override // com.inmobi.media.Ok
    public final void a() throws JSONException {
        NativeMedia media;
        AppMetrics appMetrics;
        Sponsored sponsored;
        CTA cta;
        Description description;
        Title title;
        Icon icon;
        AppMetrics appMetrics2;
        AppMetrics appMetrics3;
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeLoadedState", "Initialize Called");
        }
        Dd dd = (Dd) this.f.f.getValue();
        Map mapA = AbstractC4929vm.a(dd.f5823a);
        long j = dd.b.f6385a;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("AdLoadSuccessful", mapA, EnumC4704nm.f6602a);
        this.e.b.b.a(Uf.f6207a);
        JsonAssetObject assetsObject = this.f.b.getAssetsObject();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(InMobiNative.APP_INSTALLS, (assetsObject == null || (appMetrics3 = assetsObject.getAppMetrics()) == null) ? null : appMetrics3.getDownloads());
        jSONObject.put(InMobiNative.LIKES, (assetsObject == null || (appMetrics2 = assetsObject.getAppMetrics()) == null) ? null : appMetrics2.getLikes());
        C4386cf pubData = new C4386cf((assetsObject == null || (title = assetsObject.getTitle()) == null) ? null : title.getText(), (assetsObject == null || (description = assetsObject.getDescription()) == null) ? null : description.getText(), new InMobiNativeImage((assetsObject == null || (icon = assetsObject.getIcon()) == null) ? null : icon.getUrl()), (assetsObject == null || (cta = assetsObject.getCta()) == null) ? null : cta.getText(), jSONObject, (assetsObject == null || (sponsored = assetsObject.getSponsored()) == null) ? null : sponsored.getText(), (assetsObject == null || (appMetrics = assetsObject.getAppMetrics()) == null) ? null : appMetrics.getRating(), Intrinsics.areEqual((assetsObject == null || (media = assetsObject.getMedia()) == null) ? null : media.getType(), "video"), this.b, this.c);
        Ad ad = this.f.c;
        ad.getClass();
        Intrinsics.checkNotNullParameter(pubData, "pubData");
        Ok ok = ad.c;
        Ce ce = ok instanceof Ce ? (Ce) ok : null;
        if (ce != null) {
            ce.a(pubData);
        }
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    @Override // com.inmobi.media.Pi
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        Intrinsics.checkNotNullParameter(inMobiNativeViewData, "inMobiNativeViewData");
        Y9 y9L = l();
        if (y9L != null) {
            Z9 z9 = (Z9) y9L;
            z9.a("NativeLoadedState", "registerViewForTracking - parentView: " + inMobiNativeViewData.getParentView() + ", isAttachedToWindow: " + inMobiNativeViewData.getParentView().isAttachedToWindow());
        }
        H h = this.f6852a.b;
        Intrinsics.checkNotNullParameter(h, "<this>");
        Intrinsics.checkNotNullParameter(h, "<this>");
        long timeToLive = h.f5902a.b.getCacheConfig("native").getTimeToLive();
        long millis = h.k;
        if (millis == -1) {
            millis = h.j + TimeUnit.SECONDS.toMillis(timeToLive);
        }
        if (millis - System.currentTimeMillis() < 0) {
            Y9 y9L2 = l();
            if (y9L2 != null) {
                ((Z9) y9L2).a("NativeLoadedState", "Ad-Expired");
            }
            Map mapA = AbstractC4929vm.a(((Dd) this.f.f.getValue()).f5823a);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("AdExpired", mapA, EnumC4704nm.f6602a);
        }
        this.h.a();
        C4399d0 c4399d0 = this.f6852a.f6827a.d;
        c4399d0.getClass();
        c4399d0.d = SystemClock.elapsedRealtime();
        this.e.b.d.a(Uf.f6207a);
        Map mapA2 = AbstractC4929vm.a(((Dd) this.f.f.getValue()).f5823a);
        C4589jm c4589jm2 = C4589jm.f6516a;
        C4589jm.b("StartTracking", mapA2, EnumC4704nm.f6602a);
        this.g.a(new C4895uf(new C4922vf(new Uj(), new C4672mi(inMobiNativeViewData, this.b, this.c), this.h, this.d, this.e, this.f), this.g), this);
    }

    @Override // com.inmobi.media.InterfaceC4454f
    public final Object a(Continuation continuation) {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("NativeLoadedState", "onDestroy");
        }
        Object objA = this.g.a(new Vd(), this, (ContinuationImpl) continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
