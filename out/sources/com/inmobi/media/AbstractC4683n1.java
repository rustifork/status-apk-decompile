package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.TextView;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.Partner;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.media.ads.network.common.model.AdQualityControl;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.ads.network.common.model.InlineParams;
import com.inmobi.media.ads.network.common.model.LandingPageParam;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.common.model.OmSdkInfo;
import com.inmobi.media.ads.network.common.model.Viewability;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.media.core.config.models.TelemetryConfig;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.iab.vast.tags.VastAttributes;
import io.bidmachine.unified.UnifiedMediationParams;
import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4683n1 extends Gj implements InterfaceC4345b3, InterfaceC5038zm, InterfaceC4988y0, Fq {
    public static final /* synthetic */ int F = 0;
    public WatermarkData A;
    public final Lazy B;
    public boolean C;
    public boolean D;
    public final Lazy E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6586a;
    public volatile byte b;
    public final AdConfig c;
    public WeakReference d;
    public TimeoutConfigurations e;
    public WeakReference f;
    public final C4972xb g;
    public CopyOnWriteArrayList h;
    public Z9 i;
    public Handler j;
    public boolean k;
    public C4961x0 l;
    public AdResponse m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Bm f6587n;
    public int o;
    public int p;
    public long q;
    public final TreeSet r;
    public boolean s;
    public String t;
    public C4371c0 u;
    public C4437eb v;
    public C4695nd w;
    public final Handler x;
    public final LinkedHashMap y;
    public final C4852t1 z;

    public AbstractC4683n1(Context context, C4961x0 adPlacement, Qm qm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adPlacement, "adPlacement");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f6586a = string;
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        this.c = (AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class);
        this.g = (C4972xb) AbstractC4999yb.f6837a.getValue();
        this.h = new CopyOnWriteArrayList();
        this.l = adPlacement;
        this.q = -1L;
        this.r = new TreeSet();
        this.x = new Handler(Looper.getMainLooper());
        this.y = new LinkedHashMap();
        this.z = new C4852t1(this);
        this.B = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC4683n1.d(this.f$0);
            }
        });
        this.d = new WeakReference(context);
        this.f = new WeakReference(qm);
        Ac ac = AbstractC4531hj.f6474a;
        AbstractC4531hj.a(qm, this.i);
        WeakReference weakReference = this.f;
        String strM = m();
        AdSet adSetS = s();
        this.u = new C4371c0(weakReference, strM, adSetS != null ? adSetS.getIsRewarded() : false);
        N();
        this.E = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC4683n1.e(this.f$0);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[Catch: Exception -> 0x0037, TryCatch #0 {Exception -> 0x0037, blocks: (B:8:0x0017, B:10:0x001d, B:13:0x0028, B:12:0x0023), top: B:21:0x0017, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(AbstractC4683n1 abstractC4683n1) {
        AdConfig.OmidConfig omidConfig;
        Gg gg = Fg.f5871a;
        Context contextO = abstractC4683n1.o();
        AdConfig adConfig = abstractC4683n1.c;
        gg.getClass();
        try {
            if (!Omid.isActive()) {
                Omid.activate(contextO);
                return;
            }
            if (adConfig != null) {
                try {
                    AdConfig.ViewabilityConfig viewability = adConfig.getViewability();
                    if (viewability == null || (omidConfig = viewability.getOmidConfig()) == null) {
                        omidConfig = new AdConfig.OmidConfig();
                    }
                } catch (Exception e) {
                    Lazy lazy = Ba.f5784a;
                    Ba.a(new C4570j3(e));
                    return;
                }
            }
            gg.b = Partner.createPartner(omidConfig.getPartnerKey(), gg.a());
        } catch (Exception e2) {
            Lazy lazy2 = Ba.f5784a;
            U9.a(e2);
        }
    }

    public static final yq d(AbstractC4683n1 abstractC4683n1) {
        return new yq(abstractC4683n1.i);
    }

    public final boolean A() {
        AdConfig.CacheConfig cacheConfig;
        Z9 z9;
        com.inmobi.media.ads.network.common.model.Ad adB = b(0);
        if (adB == null) {
            return false;
        }
        AdConfig adConfig = this.c;
        if (adConfig != null && (cacheConfig = adConfig.getCacheConfig(m())) != null) {
            z = ((adB.getExpiryTimestampInMillis() > (-1L) ? 1 : (adB.getExpiryTimestampInMillis() == (-1L) ? 0 : -1)) == 0 ? TimeUnit.SECONDS.toMillis(cacheConfig.getTimeToLive()) + adB.getInsertionTimestampInMillis() : adB.getExpiryTimestampInMillis()) - System.currentTimeMillis() < 0;
            if (z && (z9 = this.i) != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z9.b("n1", "Top ad has expired, failing show of ad.");
            }
        }
        return z;
    }

    public final void B() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "initTelemetry " + this);
        }
        this.y.put("AdImpressionSuccessful", this.z);
    }

    public final boolean C() throws JSONException {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "isBlockingStateForLoadWithResponse getter " + this + " state=" + ((int) this.b));
        }
        if (!AbstractC5023z7.a()) {
            d();
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), true, (short) 2141);
            return true;
        }
        if (F()) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.b("n1", "Some of the dependency libraries for " + m() + " not found");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return true;
        }
        byte b = this.b;
        if (b == 1) {
            Z9 z93 = this.i;
            if (z93 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z93.b("n1", "load with reasponse called while loading");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING), false, (short) 2001);
            return true;
        }
        if (b != 7) {
            return false;
        }
        Z9 z94 = this.i;
        if (z94 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z94.b("n1", "ad active before load");
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2003);
        return true;
    }

    public void D() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "load  " + this);
        }
        C4852t1 c4852t1 = this.z;
        c4852t1.getClass();
        c4852t1.c = SystemClock.elapsedRealtime();
        a(new Function0() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC4683n1.a(this.f$0);
            }
        }, new Function1() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC4683n1.a(this.f$0, (B6) obj);
            }
        });
    }

    public final void E() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "makeUnitActive " + this);
        }
        this.k = false;
    }

    public boolean F() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "missingPrerequisitesForAd " + this);
        }
        try {
            Reflection.getOrCreateKotlinClass(CustomTabsClient.class).getSimpleName();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public void G() {
        MetaInfo metaInfo;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onDidParseAfterFetch " + this);
        }
        if (this.l.j) {
            int crH = 0;
            com.inmobi.media.ads.network.common.model.Ad adB = b(0);
            if (adB != null && (metaInfo = adB.getMetaInfo()) != null) {
                crH = metaInfo.getCrH();
            }
            Pair pairB = b(this.l.i);
            Pair pairB2 = b(this.l.h);
            if (crH > 0 && pairB != null) {
                C4961x0 c4961x0 = this.l;
                String str = pairB.getFirst() + VastAttributes.HORIZONTAL_POSITION + Math.min(((Number) pairB.getSecond()).intValue(), crH);
                c4961x0.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c4961x0.i = str;
            } else if (pairB2 != null) {
                C4961x0 c4961x02 = this.l;
                String str2 = pairB2.getFirst() + VastAttributes.HORIZONTAL_POSITION + pairB2.getSecond();
                c4961x02.getClass();
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c4961x02.i = str2;
            }
        }
        c((byte) 2);
        Handler handler = this.j;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4683n1.c(this.f$0);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Mf H() {
        boolean z;
        Integer num;
        Integer num2;
        Integer num3;
        AdConfig.RenderingConfig rendering;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "prepareAdRequest " + this);
        }
        Context contextO = o();
        C4528hg c4528hg = contextO != null ? new C4528hg(contextO, this.i) : null;
        String str = this.l.g;
        Intrinsics.checkNotNull(str);
        this.l.getClass();
        C4961x0 c4961x0 = this.l;
        Map map = c4961x0.c;
        long j = c4961x0.f6808a;
        String str2 = c4961x0.k;
        String strM = m();
        HashMap mapL = l();
        String str3 = this.l.d;
        AdConfig adConfig = this.c;
        if (adConfig == null || (rendering = adConfig.getRendering()) == null) {
            z = false;
        } else {
            z = true;
            if (!rendering.getEnablePubMuteControl() || !AbstractC4674mk.g) {
            }
        }
        C4710o0 c4710o0 = new C4710o0(str, map, j, str2, strM, mapL, str3, z);
        C4695nd c4695nd = this.w;
        int iIntValue = 15000;
        long jIntValue = (c4695nd == null || (num3 = c4695nd.d) == null) ? 15000 : num3.intValue();
        C4695nd c4695nd2 = this.w;
        long jIntValue2 = (c4695nd2 == null || (num2 = c4695nd2.d) == null) ? 15000 : num2.intValue();
        C4695nd c4695nd3 = this.w;
        if (c4695nd3 != null && (num = c4695nd3.d) != null) {
            iIntValue = num.intValue();
        }
        Cm cm = new Cm(jIntValue, jIntValue2, iIntValue);
        AdConfig adConfig2 = this.c;
        String url = adConfig2 != null ? adConfig2.getUrl() : null;
        AdConfig adConfig3 = this.c;
        Intrinsics.checkNotNull(adConfig3);
        Nm nm = new Nm(adConfig3.getIncludeIds());
        C4471fg c4471fgA = c4528hg != null ? c4528hg.a() : null;
        Z9 z92 = this.i;
        AdConfig adConfig4 = this.c;
        return new C4767q0(url, nm, c4710o0, cm, c4471fgA, z92, adConfig4 != null ? adConfig4.getApplyGzipReq() : false).a();
    }

    public final void I() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "printPublisherTestId " + this);
        }
        Mm.b();
    }

    public final void J() {
        Tp viewableAd;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "releaseTrackingOnAbandon " + this);
        }
        Iterator it = this.h.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Ej ej = (Ej) it.next();
            if (ej != null && (viewableAd = ej.getViewableAd()) != null) {
                viewableAd.e();
            }
        }
    }

    public void K() throws JSONException {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "resetContainersForNextAd " + this);
        }
        int size = this.h.size();
        int i = this.p;
        if (size <= i || this.h.get(i) == null) {
            return;
        }
        a(this.p, false);
    }

    public final void L() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.d("n1", "AdUnit " + this + " state - FAILED");
        }
        c((byte) 3);
        b((byte) 1);
    }

    public void M() {
        Intrinsics.checkNotNullParameter("activity", "monetizationContext");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "setMonetizationContext " + this);
        }
        C4961x0 c4961x0 = this.l;
        c4961x0.getClass();
        Intrinsics.checkNotNullParameter("activity", "<set-?>");
        c4961x0.k = "activity";
    }

    public final void N() {
        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
        String str = "setup " + this;
        this.e = z();
        c((byte) 0);
        this.j = new Handler(Looper.getMainLooper());
        this.f6587n = new Bm(this);
    }

    public final boolean O() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "shouldBlockLoadAd " + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(0);
        if (adB != null && 4 == this.b && !A()) {
            AbstractC4541i1 abstractC4541i1N = n();
            if (abstractC4541i1N != null) {
                Z9 z92 = this.i;
                if (z92 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z92.a("n1", "ad is ready - load success");
                }
                d(abstractC4541i1N);
            } else {
                c((short) 2188);
            }
            return true;
        }
        if (adB == null) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2131);
            Z9 z93 = this.i;
            if (z93 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z93.b("n1", "ad no longer available");
            }
            return true;
        }
        if (2 != this.b) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2132);
            Z9 z94 = this.i;
            if (z94 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z94.b("n1", "ad no longer available. state - " + ((int) this.b));
            }
            return true;
        }
        if (!A()) {
            return false;
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2133);
        Z9 z95 = this.i;
        if (z95 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z95.b("n1", "ad is expired");
        }
        return true;
    }

    public final void P() {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        com.inmobi.media.ads.network.common.model.Ad ad;
        int i;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "startLoadingHTMLAd " + this);
        }
        Ej ej = null;
        try {
            AdSet adSetS = s();
            com.inmobi.media.ads.network.common.model.Ad ad2 = (adSetS == null || (i = this.o) < 0 || i >= adSetS.getAds().size()) ? null : adSetS.getAds().get(this.o);
            d(this.o);
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                AdSet adSetS2 = s();
                z92.a("n1", "Loading ad with impressionId : " + ((adSetS2 == null || (ads = adSetS2.getAds()) == null || (ad = ads.get(this.o)) == null) ? null : ad.getImpressionId()));
            }
            Ej ej2 = (Ej) this.h.get(this.o);
            if (ad2 != null) {
                Yh pubContent = ad2.getPubContent();
                if (pubContent instanceof C4996y8) {
                    Z9 z93 = this.i;
                    if (z93 != null) {
                        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                        z93.a("n1", "Loading HTML content into WebView");
                    }
                    if (ej2 != null) {
                        ej2.i(((C4996y8) pubContent).f6834a);
                    }
                } else if (pubContent instanceof C5024z8) {
                    String string = StringsKt.trim((CharSequence) ((C5024z8) pubContent).f6858a).toString();
                    Z9 z94 = this.i;
                    if (z94 != null) {
                        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                        z94.a("n1", "Loading HTML URL into WebView");
                    }
                    if (ej2 != null) {
                        ej2.a(string, this.c.getRendering().getEnableHtmlUrlPrefetch());
                    }
                }
            }
            if (ej2 == null || !Intrinsics.areEqual(t(), "htmlUrl")) {
                return;
            }
            k(ej2);
        } catch (Exception e) {
            Z9 z95 = this.i;
            if (z95 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z95.a("n1", "Loading ad markup into container encountered an unexpected error: " + e.getMessage());
            }
            Lazy lazy = Ba.f5784a;
            U9.a(e);
            int i2 = this.o;
            if (i2 >= 0 && i2 < this.h.size()) {
                ej = (Ej) this.h.get(this.o);
            }
            a(ej, (short) 2135, e((short) 2135));
        }
    }

    public final void Q() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitAdLoadCalled " + this);
        }
        HashMap map = new HashMap();
        b(map);
        c("AdLoadCalled", map);
    }

    public final void R() {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitAdLoadSuccessfulEvent ADunit markuptype : " + t() + ServerSentEventKt.SPACE + this);
        }
        HashMap map = new HashMap();
        long j = this.z.c;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adP = p();
        if (adP == null || (impressionId = adP.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adP2 = p();
        if (adP2 != null && (metaInfo = adP2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        C4437eb c4437eb = this.v;
        if (c4437eb != null) {
            map.put("retryCount", Integer.valueOf(c4437eb.b));
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        b(map);
        c("AdLoadSuccessful", map);
    }

    public final void S() {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitAdShowCalled " + this);
        }
        C4852t1 c4852t1 = this.z;
        c4852t1.getClass();
        c4852t1.f = SystemClock.elapsedRealtime();
        HashMap map = new HashMap();
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        if (adQ == null || (impressionId = adQ.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        long j = this.z.i;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        com.inmobi.media.ads.network.common.model.Ad adQ2 = q();
        if (adQ2 != null && (metaInfo = adQ2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        b(map);
        c("AdShowCalled", map);
    }

    public final void T() {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitAdShowSuccess " + this);
        }
        HashMap map = new HashMap();
        long j = this.z.f;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        if (adQ == null || (impressionId = adQ.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adQ2 = q();
        if (adQ2 != null && (metaInfo = adQ2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        b(map);
        c("AdShowSuccessful", map);
    }

    public final void U() {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitRenderSuccessEvent ADunit markuptype : " + t() + ServerSentEventKt.SPACE + this);
        }
        HashMap map = new HashMap();
        long j = this.z.g;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        if (adQ == null || (impressionId = adQ.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adQ2 = q();
        if (adQ2 != null && (metaInfo = adQ2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        C4437eb c4437eb = this.v;
        if (c4437eb != null) {
            map.put("retryCount", Integer.valueOf(c4437eb.b));
        }
        map.put("plType", Byte.valueOf(u()));
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        b(map);
        a(q(), map);
        c("RenderSuccess", map);
    }

    public final long V() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "timeSincePodShow " + this);
        }
        if (this.s) {
            return System.currentTimeMillis() - this.q;
        }
        return -1L;
    }

    public final void W() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.b("n1", "ad unloaded with current state - " + ((int) this.b));
        }
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.d("n1", "AdUnit " + this + " state - UNLOADED");
        }
        c((byte) 8);
    }

    @Override // com.inmobi.media.Gj
    public void a(Ej renderView, boolean z) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onRenderProcessGone didCrash=" + z + " state=" + ((int) this.b));
        }
        byte b = this.b;
        if (b == 0) {
            short s = z ? (short) 2214 : (short) 2213;
            L();
            renderView.a(z, s);
            return;
        }
        if (b == 1) {
            short s2 = z ? (short) 2216 : (short) 2215;
            L();
            c(s2);
            AbstractC4541i1 abstractC4541i1N = n();
            if (abstractC4541i1N != null) {
                abstractC4541i1N.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            }
            return;
        }
        if (b == 3) {
            renderView.a(z, z ? (short) 2226 : (short) 2225);
            return;
        }
        if (b == 2) {
            L();
            c(z ? (short) 2218 : (short) 2217);
            AbstractC4541i1 abstractC4541i1N2 = n();
            if (abstractC4541i1N2 != null) {
                abstractC4541i1N2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            }
            return;
        }
        if (b == 4 || b == 6 || b == 7 || b != 8) {
            return;
        }
        renderView.a(z, z ? (short) 2240 : (short) 2241);
    }

    public final com.inmobi.media.ads.network.common.model.Ad b(int i) {
        Iterable iterableEmptyList;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads2;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads3;
        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
        String str = "getAdObject " + i + ServerSentEventKt.SPACE + this;
        AdSet adSetS = s();
        if (adSetS == null || (ads3 = adSetS.getAds()) == null || (iterableEmptyList = CollectionsKt.getIndices(ads3)) == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        if (CollectionsKt.contains(iterableEmptyList, Integer.valueOf(i))) {
            AdSet adSetS2 = s();
            if (adSetS2 == null || (ads2 = adSetS2.getAds()) == null) {
                return null;
            }
            return ads2.get(i);
        }
        AdSet adSetS3 = s();
        if (adSetS3 == null || (ads = adSetS3.getAds()) == null) {
            return null;
        }
        return ads.peekFirst();
    }

    public final void e(AbstractC4541i1 abstractC4541i1) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "adUnitEventListener setter " + this);
        }
        WeakReference weakReference = new WeakReference(abstractC4541i1);
        this.f = weakReference;
        AdSet adSetS = s();
        C4371c0 c4371c0 = new C4371c0(weakReference, "int", adSetS != null ? adSetS.getIsRewarded() : false);
        this.u = c4371c0;
        Z9 logger = this.i;
        if (logger != null) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            c4371c0.f = logger;
        }
    }

    public final void f() throws JSONException {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "destroyAllContainer " + this);
        }
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            a(i, true);
        }
    }

    public final void g() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "doAdLoadWork " + this);
        }
        try {
            c((byte) 1);
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.d("n1", "AdUnit " + this + " state - LOADING");
            }
            I();
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(RootConfig.class, "clazz");
            if (((RootConfig) AbstractC5020z4.f6856a.a(RootConfig.class)).getMonetizationDisabled()) {
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), (short) 2012);
                Z9 z93 = this.i;
                if (z93 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z93.b("n1", "Monetization is Disabled");
                    return;
                }
                return;
            }
            if (d((byte) 0)) {
                this.g.a(this.f6586a, new C4568j1(this, null));
                Z9 z94 = this.i;
                if (z94 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z94.a("n1", "Fresh ad requested");
                }
            }
        } catch (Exception e) {
            Z9 z95 = this.i;
            if (z95 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z95.b("n1", "Load failed with unexpected error: " + e.getMessage());
            }
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2000);
        }
    }

    public final void h() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "fireAdServedBeacon " + this);
        }
        Ej ejJ = j();
        if (ejJ == null) {
            return;
        }
        ejJ.u();
    }

    public abstract void i();

    @Override // com.inmobi.media.Gj
    public void i(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "RenderView visible, for index " + this.h.indexOf(renderView) + ServerSentEventKt.SPACE + this);
        }
    }

    public final Ej j() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "adMarkupContainer getter " + this);
        }
        byte b = this.b;
        String strT = t();
        if (Intrinsics.areEqual(strT, "html")) {
            if (b == 0 || 1 == b || 3 == b || 8 == b) {
                return null;
            }
            return r();
        }
        if (!Intrinsics.areEqual(strT, "htmlUrl") || b == 0 || 1 == b || 3 == b || 8 == b) {
            return null;
        }
        return r();
    }

    public final AdMetaInfo k() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "adMetaInfo getter " + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(0);
        if (adB != null) {
            return new AdMetaInfo(adB.getCreativeId(), adB.getTransaction());
        }
        return null;
    }

    public HashMap l() {
        return new HashMap();
    }

    public abstract String m();

    public void m(Ej ej) {
        C4445ej c4445ej;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "Render view signaled ad ready, for index " + this.h.indexOf(ej) + ServerSentEventKt.SPACE + this);
        }
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.a("n1", "==== CHECKPOINT REACHED - LOAD SUCCESS ====");
        }
        Z9 z93 = this.i;
        if (z93 == null || (c4445ej = z93.f6308a) == null) {
            return;
        }
        c4445ej.a();
    }

    public final AbstractC4541i1 n() {
        Z9 z9;
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.c("n1", "adUnitEventListener getter " + this);
        }
        AbstractC4541i1 abstractC4541i1 = (AbstractC4541i1) this.f.get();
        if (abstractC4541i1 == null && (z9 = this.i) != null) {
            z9.b("InMobi", "Listener was garbage collected. Unable to give callback");
        }
        return abstractC4541i1;
    }

    public final Context o() {
        WeakReference weakReference = this.d;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public final com.inmobi.media.ads.network.common.model.Ad p() {
        return this.s ? b(this.o) : b(0);
    }

    public final com.inmobi.media.ads.network.common.model.Ad q() {
        return this.s ? b(this.p) : b(0);
    }

    public abstract Ej r();

    public final AdSet s() {
        List<AdSet> adSets;
        AdResponse adResponse = this.m;
        if (adResponse == null || (adSets = adResponse.getAdSets()) == null) {
            return null;
        }
        return (AdSet) CollectionsKt.firstOrNull((List) adSets);
    }

    public final String t() {
        String markupType;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "markupType getter " + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(0);
        return (adB == null || (markupType = adB.getMarkupType()) == null) ? "unknown" : markupType;
    }

    public abstract byte u();

    public final String v() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "getPodAdContext " + this);
        }
        if (this.s) {
            return this.t;
        }
        return null;
    }

    public final JSONArray w() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "getRenderableAdIndexes " + this);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.r.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            jSONArray.put(((Number) next).intValue());
        }
        return jSONArray;
    }

    public final long x() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "getShowTimeStamp " + this);
        }
        if (this.s) {
            return this.q;
        }
        return -1L;
    }

    public final String y() {
        String telemetryMetadataBlob;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        AdSet adSetS = s();
        com.inmobi.media.ads.network.common.model.Ad ad = (adSetS == null || (ads = adSetS.getAds()) == null) ? null : (com.inmobi.media.ads.network.common.model.Ad) CollectionsKt.firstOrNull((List) ads);
        return (ad == null || (telemetryMetadataBlob = ad.getTelemetryMetadataBlob()) == null) ? "" : telemetryMetadataBlob;
    }

    public final TimeoutConfigurations z() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "timeOutConfiguration getter " + this);
        }
        AdConfig adConfig = this.c;
        Intrinsics.checkNotNull(adConfig);
        return adConfig.getTimeouts();
    }

    public final int l(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "getCurrentRenderingPodAdIndex " + this);
        }
        if (!this.s) {
            return -1;
        }
        int iIndexOf = this.h.indexOf(renderView);
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.c("n1", "getCurrentRenderingPodAdIndex " + iIndexOf);
        }
        return iIndexOf;
    }

    public void o(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onAdUnloadedAfterShowSuccess");
        }
        renderView.o();
        b((byte) 4);
    }

    public final void d(int i) {
        Ej ej;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "initializeHtmlAdContainer " + this);
        }
        Context contextO = o();
        if (contextO == null) {
            return;
        }
        try {
            if (this.h.get(i) != null && ((ej = (Ej) this.h.get(i)) == null || !ej.O.get())) {
                return;
            }
            com.inmobi.media.ads.network.common.model.Ad adB = b(i);
            C4739p0 c4739p0A = a(i);
            Ej ejA = ((yq) this.B.getValue()).a(new C4475fk("adUnit-" + i, "default"), contextO, (short) 0, c4739p0A, this.c);
            a(ejA, c4739p0A.p);
            this.h.set(i, ejA);
            ejA.a(this);
            ejA.a(adB);
        } catch (Exception e) {
            a((Ej) this.h.get(this.o), (short) 2136, e((short) 2136));
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.a("n1", "Exception while initializing WebView", e);
            }
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
    }

    public static String p(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Job job = renderView.A;
        return e((job == null || !job.isActive()) ? (short) 3103 : (short) 3102);
    }

    @Override // com.inmobi.media.Gj
    public final void h(final Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "onRenderViewSignaledAdReady " + this);
        }
        if (!this.k && o() != null) {
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4683n1.a(this.f$0, renderView);
                    }
                });
                return;
            } else {
                c((short) 2187);
                return;
            }
        }
        c((short) 2186);
    }

    public final void k(Ej ej) {
        int iIndexOf = this.h.indexOf(ej);
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "fireLoadAdTokenUrlSuccessful : " + iIndexOf + ServerSentEventKt.SPACE + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(iIndexOf);
        if (adB != null) {
            for (String url : AbstractC4334ak.a(adB, "load_ad_token_url")) {
                X3 x3 = X3.f6258a;
                Z9 z92 = this.i;
                Intrinsics.checkNotNullParameter(url, "url");
                X3.a(url, true, z92);
            }
        }
    }

    public void n(Ej renderView) {
        int iL;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onAdUnloadedAfterLoadSuccess");
        }
        if (this.s && (iL = l(renderView)) > this.p) {
            this.r.remove(Integer.valueOf(iL));
        } else {
            W();
        }
    }

    public final void b(AbstractC4541i1 abstractC4541i1) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "onAdShowFailed " + this);
        }
        d((short) 85);
        abstractC4541i1.b();
    }

    public static Pair b(String str) {
        List listSplit$default;
        if (str != null && (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{VastAttributes.HORIZONTAL_POSITION}, false, 2, 2, (Object) null)) != null) {
            String str2 = (String) CollectionsKt.getOrNull(listSplit$default, 0);
            Integer intOrNull = str2 != null ? StringsKt.toIntOrNull(str2) : null;
            String str3 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
            Integer intOrNull2 = str3 != null ? StringsKt.toIntOrNull(str3) : null;
            if (intOrNull != null && intOrNull2 != null) {
                return TuplesKt.to(intOrNull, intOrNull2);
            }
        }
        return null;
    }

    public final void b(InMobiAdRequestStatus requestStatus, short s) {
        Intrinsics.checkNotNullParameter(requestStatus, "requestStatus");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "onAdFetchFailed " + this);
        }
        if (!this.k && o() != null && this.b != 3) {
            a(requestStatus, s);
            return;
        }
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.b("n1", "callback ignored - isDestroyed - " + this.k + " context - " + o() + " state- " + ((int) this.b));
        }
    }

    public final void c(byte b) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.d("n1", "STATE UPDATE: from " + ((int) this.b) + " to " + ((int) b));
        }
        this.b = b;
    }

    public final boolean c(int i) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "getAllowAutoRedirectionForIndex " + this + " index - " + i);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(i);
        return adB != null && adB.getAllowAutoRedirection();
    }

    public final void c(AbstractC4541i1 listener) {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onFetchSuccess " + this);
        }
        HashMap map = new HashMap();
        b(map);
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adP = p();
        if (adP == null || (impressionId = adP.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        long j = this.z.h;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("metadataBlob", y());
        C4437eb c4437eb = this.v;
        if (c4437eb != null) {
            map.put("retryCount", Integer.valueOf(c4437eb.b));
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        com.inmobi.media.ads.network.common.model.Ad adP2 = p();
        if (adP2 != null && (metaInfo = adP2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        c("ParseSuccess", map);
        AdMetaInfo adMetaInfoK = k();
        if (adMetaInfoK == null) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.b("n1", "ad meta info null. fail");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2106);
            return;
        }
        Z9 z93 = this.i;
        if (z93 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z93.a("n1", "callback - onAdFetchSuccess");
        }
        listener.b(adMetaInfoK);
    }

    @Override // com.inmobi.media.Gj
    public final void j(Ej renderView) throws JSONException {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        byte b = this.b;
        if (b == 2) {
            W();
            b((byte) 1);
            AbstractC4541i1 abstractC4541i1N = n();
            InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
            if (abstractC4541i1N != null) {
                abstractC4541i1N.a(this, inMobiAdRequestStatus);
            } else {
                Z9 z9 = this.i;
                if (z9 != null) {
                    z9.a();
                }
            }
            c((short) 2238);
            renderView.b();
            return;
        }
        if (b == 4) {
            n(renderView);
            renderView.b();
            b((byte) 4);
        } else {
            if (b != 6 && b != 7) {
                Z9 z92 = this.i;
                if (z92 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z92.b("n1", "onUnloadCalled - invalid state - " + ((int) this.b));
                    return;
                }
                return;
            }
            o(renderView);
        }
    }

    public final void b(InMobiAdRequestStatus requestStatus, boolean z, short s) {
        Intrinsics.checkNotNullParameter(requestStatus, "requestStatus");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.b("n1", "handleAdLoadFailure " + this + " errorCode - " + ((int) s));
        }
        if (this.b == 1 && z) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.b("n1", "load failed - " + ((int) s));
            }
            Z9 z93 = this.i;
            if (z93 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z93.d("n1", "AdUnit " + this + " state - FAILED");
            }
            c((byte) 3);
            b((byte) 1);
        }
        AbstractC4541i1 abstractC4541i1N = n();
        if (abstractC4541i1N != null) {
            abstractC4541i1N.a(this, requestStatus);
        } else {
            Z9 z94 = this.i;
            if (z94 != null) {
                z94.a();
            }
        }
        if (s != 0) {
            c(s);
        }
    }

    public final void e() throws JSONException {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "clearAdPods " + this);
        }
        if (this.s) {
            f();
            this.h.clear();
            this.o = 0;
            this.p = 0;
            this.r.clear();
        }
    }

    public static final void b(AbstractC4683n1 abstractC4683n1) {
        if (6 == abstractC4683n1.b) {
            abstractC4683n1.a((short) 2158);
        }
    }

    public final void b(HashMap map) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "constructTelemetryPayload " + this);
        }
        map.put("adType", m());
        map.put("networkType", Y5.g());
        map.put("plId", Long.valueOf(this.l.f6808a));
        String str = this.l.f;
        if (str != null) {
            map.put("plType", str);
        }
    }

    public final void e(int i) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "resetCurrentRenderingIndex " + this);
        }
        this.p = i;
    }

    public static String e(short s) {
        return "SDK_" + ((int) s);
    }

    public static final Dq e(AbstractC4683n1 abstractC4683n1) {
        com.inmobi.media.ads.network.common.model.Ad adB = abstractC4683n1.b(0);
        if (adB == null || abstractC4683n1.A()) {
            adB = null;
        }
        Z9 z9 = abstractC4683n1.i;
        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
        return new Dq(adB, z9);
    }

    public final void b(short s) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitAdLoadDroppedAtSDK " + this);
        }
        HashMap map = new HashMap();
        map.put("errorCode", Short.valueOf(s));
        b(map);
        c("AdLoadDroppedAtSDK", map);
    }

    public final void b(Map map) {
        MetaInfo metaInfo;
        String creativeType;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.z.d));
        map.put("networkType", Y5.g());
        map.put("plId", Long.valueOf(this.l.f6808a));
        AdSet adSetS = s();
        map.put("isRewarded", Boolean.valueOf(adSetS != null ? adSetS.getIsRewarded() : false));
        String str = this.l.e;
        if (str != null) {
            map.put("adType", str);
        }
        String str2 = this.l.f;
        if (str2 != null) {
            map.put("plType", str2);
        }
        C4437eb c4437eb = this.v;
        if (c4437eb != null) {
            map.put("retryCount", Integer.valueOf(c4437eb.b));
        }
        com.inmobi.media.ads.network.common.model.Ad adP = p();
        if (adP != null && (metaInfo = adP.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        a(p(), map);
        b("ServerError", map);
    }

    public final void b(String str, Map map) {
        com.inmobi.media.ads.network.common.model.Ad adP;
        MetaInfo metaInfo;
        String creativeType;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onTelemetryEvent " + this + " adState=" + ((int) this.b));
        }
        if (this.b != 3) {
            a(str, map);
            if ((Intrinsics.areEqual(str, "ServerFill") || Intrinsics.areEqual(str, "ServerError")) && (adP = p()) != null && (metaInfo = adP.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
                map.put("creativeType", creativeType);
            }
            c(str, map);
        }
    }

    public final void b(com.inmobi.media.ads.network.common.model.Ad ad) {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "updateAd " + this);
        }
        AdSet adSetS = s();
        if (adSetS == null || (ads = adSetS.getAds()) == null) {
            return;
        }
        ads.set(0, ad);
    }

    public final void b(byte b) {
        Bm bm;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "cancelTimer " + this);
        }
        if (b == 1 && (bm = this.f6587n) != null) {
            bm.a((byte) 2);
        }
        Bm bm2 = this.f6587n;
        if (bm2 != null) {
            bm2.a(b);
        }
    }

    public final void b(int i, boolean z) {
        Ej ej;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "fireAdPodShowResult " + this);
        }
        CopyOnWriteArrayList list = this.h;
        Intrinsics.checkNotNullParameter(list, "list");
        if (i < 0 || i >= list.size() || (ej = (Ej) this.h.get(i)) == null) {
            return;
        }
        ej.b(z);
    }

    public static final void a(AbstractC4683n1 abstractC4683n1, X x) {
        abstractC4683n1.getClass();
        if (x instanceof C4495gc) {
            C4852t1 c4852t1 = abstractC4683n1.z;
            c4852t1.getClass();
            c4852t1.d = SystemClock.elapsedRealtime();
            return;
        }
        if (x instanceof Mg) {
            C4852t1 c4852t12 = abstractC4683n1.z;
            c4852t12.getClass();
            c4852t12.h = SystemClock.elapsedRealtime();
        } else {
            if (x instanceof C4981xk) {
                Map map = ((C4981xk) x).f6820a;
                Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("latency", Long.valueOf(SystemClock.elapsedRealtime() - abstractC4683n1.z.d)), TuplesKt.to("networkType", Y5.g()), TuplesKt.to("plId", Long.valueOf(abstractC4683n1.l.f6808a)));
                mapMutableMapOf.putAll(map);
                String str = abstractC4683n1.l.f;
                if (str != null) {
                    mapMutableMapOf.put("plType", str);
                }
                String str2 = abstractC4683n1.l.e;
                if (str2 != null) {
                    mapMutableMapOf.put("adType", str2);
                }
                abstractC4683n1.b("ServerFill", mapMutableMapOf);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.inmobi.media.Gj
    public final void b(Ej renderView) {
        MetaInfo metaInfo;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "fireClickTracker " + this);
        }
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        com.inmobi.media.ads.network.common.model.Ad adB = b(this.h.indexOf(renderView));
        if (Intrinsics.areEqual((adB == null || (metaInfo = adB.getMetaInfo()) == null) ? null : metaInfo.getCreativeType(), "video") || adB == null) {
            return;
        }
        for (String url : AbstractC4334ak.a(adB, CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
            X3 x3 = X3.f6258a;
            Z9 z92 = this.i;
            Intrinsics.checkNotNullParameter(url, "url");
            X3.a(url, true, z92);
        }
    }

    public final void a(Context context, C4961x0 adPlacement, Qm qm) {
        C4961x0 c4961x0;
        String str;
        String str2;
        Z9 z9;
        Z9 z92;
        Z9 z93;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adPlacement, "adPlacement");
        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
        String str3 = "initAdUnit " + this;
        a(context);
        this.f = new WeakReference(qm);
        Ac ac = AbstractC4531hj.f6474a;
        AbstractC4531hj.a(qm, this.i);
        WeakReference weakReference = this.f;
        String strM = m();
        AdSet adSetS = s();
        this.u = new C4371c0(weakReference, strM, adSetS != null ? adSetS.getIsRewarded() : false);
        this.l = adPlacement;
        B();
        Z9 z94 = this.i;
        if (z94 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z94.c("n1", "initInternetAvailabilityAdRetry");
        }
        if (this.c == null && (z93 = this.i) != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z93.c("n1", "adConfig is null");
            Unit unit = Unit.INSTANCE;
        }
        if (this.l.f == null && (z92 = this.i) != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.c("n1", "placement.placementType is null");
            Unit unit2 = Unit.INSTANCE;
        }
        if (this.l.e == null && (z9 = this.i) != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "placement.adType is null");
            Unit unit3 = Unit.INSTANCE;
        }
        AdConfig adConfig = this.c;
        if (adConfig != null && (str = (c4961x0 = this.l).f) != null && (str2 = c4961x0.e) != null) {
            C4695nd c4695ndA = AbstractC4667md.a(adConfig.getTimeouts().a0(), str, str2, AbstractC4702nk.b);
            this.v = new C4437eb(c4695ndA);
            this.w = c4695ndA;
        }
        if (AbstractC4601k6.h != null) {
            Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        } else {
            AbstractC4601k6.h = Float.valueOf(new TextView(context).getTextSize());
            Intrinsics.checkNotNullExpressionValue("k6", "TAG");
        }
        N();
    }

    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "setContext " + this);
        }
        this.d = new WeakReference(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b5  */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [int] */
    /* JADX WARN: Type inference failed for: r37v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4739p0 a(int i) {
        String str;
        String str2;
        String markupType;
        long j;
        boolean z;
        boolean z2;
        int i2;
        String openMode;
        boolean z3;
        String creativeId;
        MetaInfo metaInfo;
        String creativeType;
        List<LandingPageParam> landingPageParams;
        List<LandingPageParam> landingPageParams2;
        LandingPageParam landingPageParam;
        HashMap mapHashMapOf;
        AdConfig.ViewabilityConfig viewability;
        AdConfig.OmidConfig omidConfig;
        MetaInfo metaInfo2;
        com.inmobi.media.ads.network.common.model.Ad ad = b(i);
        String str3 = "audio";
        if (Intrinsics.areEqual(this.l.e, "banner") || Intrinsics.areEqual(this.l.e, "audio")) {
            C4961x0 c4961x0 = this.l;
            if (c4961x0.j && c4961x0.i.length() > 0) {
                str = this.l.i;
            } else {
                str = this.l.h;
            }
            str2 = str;
        } else {
            str2 = null;
        }
        if (ad == null || (markupType = ad.getMarkupType()) == null) {
            markupType = "html";
        }
        String str4 = markupType;
        String str5 = this.l.e;
        boolean zA = a(ad);
        long j2 = this.l.f6808a;
        boolean zC = c(i);
        String str6 = this.l.m;
        String creativeType2 = (ad == null || (metaInfo2 = ad.getMetaInfo()) == null) ? null : metaInfo2.getCreativeType();
        AdMetaInfo adMetaInfoK = k();
        String creativeID = adMetaInfoK != null ? adMetaInfoK.getCreativeID() : null;
        boolean z4 = this.l.l;
        String str7 = creativeType2;
        LinkedHashMap linkedHashMap = this.y;
        WatermarkData watermarkData = this.A;
        AdQualityControl adQualityControl = ad != null ? ad.getAdQualityControl() : null;
        byte bU = u();
        Intrinsics.checkNotNull(ad);
        AdConfig adConfig = this.c;
        Intrinsics.checkNotNullParameter(ad, "ad");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        MetaInfo metaInfo3 = ad.getMetaInfo();
        if (!Intrinsics.areEqual((adConfig == null || (viewability = adConfig.getViewability()) == null || (omidConfig = viewability.getOmidConfig()) == null) ? null : Boolean.valueOf(omidConfig.isOmidEnabled()), Boolean.TRUE)) {
            j = j2;
            z = zC;
            z2 = zA;
            i2 = 0;
        } else if ((metaInfo3 != null ? metaInfo3.getOmsdkInfo() : null) != null) {
            OmSdkInfo omsdkInfo = metaInfo3.getOmsdkInfo();
            if (omsdkInfo.getOmidEnabled()) {
                i2 = 0;
                Jm jm = new Jm((byte) 3);
                boolean isolateVerificationScripts = omsdkInfo.getIsolateVerificationScripts();
                String customReferenceData = omsdkInfo.getCustomReferenceData();
                j = j2;
                HashMap<String, String> obj = omsdkInfo.getMacros();
                Intrinsics.checkNotNullParameter(obj, "obj");
                JSONObject jSONObjectA = AbstractC4635lb.a(obj, obj.getClass());
                byte impressionType = omsdkInfo.getImpressionType();
                String creativeType3 = metaInfo3.getCreativeType();
                z = zC;
                int iHashCode = creativeType3.hashCode();
                z2 = zA;
                if (iHashCode == 93166550) {
                    if (!creativeType3.equals("audio")) {
                    }
                    HashMap map = new HashMap();
                    if (jSONObjectA != null) {
                    }
                    mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("creativeType", str3), TuplesKt.to("customReferenceData", customReferenceData), TuplesKt.to("impressionType", Byte.valueOf(impressionType)), TuplesKt.to("macros", map), TuplesKt.to("isolateVerificationScripts", Boolean.valueOf(isolateVerificationScripts)));
                    if (!(mapHashMapOf instanceof HashMap)) {
                    }
                    if (mapHashMapOf == null) {
                    }
                    jm.b = mapHashMapOf;
                    linkedHashSet.add(jm);
                } else if (iHashCode == 112202875) {
                    str3 = "video";
                    if (!creativeType3.equals("video")) {
                    }
                    HashMap map2 = new HashMap();
                    if (jSONObjectA != null) {
                    }
                    mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("creativeType", str3), TuplesKt.to("customReferenceData", customReferenceData), TuplesKt.to("impressionType", Byte.valueOf(impressionType)), TuplesKt.to("macros", map2), TuplesKt.to("isolateVerificationScripts", Boolean.valueOf(isolateVerificationScripts)));
                    if (!(mapHashMapOf instanceof HashMap)) {
                    }
                    if (mapHashMapOf == null) {
                    }
                    jm.b = mapHashMapOf;
                    linkedHashSet.add(jm);
                } else if (iHashCode != 1425678798) {
                    str3 = "unknown";
                    HashMap map22 = new HashMap();
                    if (jSONObjectA != null) {
                        for (Iterator<String> itKeys = jSONObjectA.keys(); itKeys.hasNext(); itKeys = itKeys) {
                            String next = itKeys.next();
                            map22.put(next, jSONObjectA.optString(next));
                        }
                    }
                    mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("creativeType", str3), TuplesKt.to("customReferenceData", customReferenceData), TuplesKt.to("impressionType", Byte.valueOf(impressionType)), TuplesKt.to("macros", map22), TuplesKt.to("isolateVerificationScripts", Boolean.valueOf(isolateVerificationScripts)));
                    if (!(mapHashMapOf instanceof HashMap)) {
                        mapHashMapOf = null;
                    }
                    if (mapHashMapOf == null) {
                        mapHashMapOf = new HashMap();
                    }
                    jm.b = mapHashMapOf;
                    linkedHashSet.add(jm);
                } else {
                    str3 = "nonvideo";
                    if (!creativeType3.equals("nonvideo")) {
                    }
                    HashMap map222 = new HashMap();
                    if (jSONObjectA != null) {
                    }
                    mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("creativeType", str3), TuplesKt.to("customReferenceData", customReferenceData), TuplesKt.to("impressionType", Byte.valueOf(impressionType)), TuplesKt.to("macros", map222), TuplesKt.to("isolateVerificationScripts", Boolean.valueOf(isolateVerificationScripts)));
                    if (!(mapHashMapOf instanceof HashMap)) {
                    }
                    if (mapHashMapOf == null) {
                    }
                    jm.b = mapHashMapOf;
                    linkedHashSet.add(jm);
                }
            }
        }
        Iterator<Viewability> it = ad.getViewability().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Viewability next2 = it.next();
            if (next2.getInmobi() != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                int iA = Km.a(next2.getInmobi().getTime());
                if (iA != -1) {
                    linkedHashMap2.put(com.amazon.a.a.h.a.b, Integer.valueOf(iA));
                }
                int iA2 = Km.a(next2.getInmobi().getView());
                if (iA2 != -1) {
                    linkedHashMap2.put("view", Integer.valueOf(iA2));
                }
                int iA3 = Km.a(next2.getInmobi().getPixel());
                if (iA3 != -1) {
                    linkedHashMap2.put("pixel", Integer.valueOf(iA3));
                }
                byte type = next2.getInmobi().getType();
                linkedHashMap2.put("type", Integer.valueOf(type));
                if (type == 2) {
                    if (next2.getInmobi().getFrame().length == 4) {
                        linkedHashMap2.put(TypedValues.AttributesType.S_FRAME, next2.getInmobi().getFrame());
                    } else {
                        linkedHashMap2.put(TypedValues.AttributesType.S_FRAME, new JSONArray("[0,0,0,0]"));
                    }
                }
                Jm jm2 = new Jm((byte) 2);
                jm2.b = linkedHashMap2;
                linkedHashSet.add(jm2);
            }
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(i);
        String impressionId = adB != null ? adB.getImpressionId() : null;
        MetaInfo metaInfo4 = ad.getMetaInfo();
        if (metaInfo4 == null || (landingPageParams2 = metaInfo4.getLandingPageParams()) == null || (landingPageParam = (LandingPageParam) CollectionsKt.getOrNull(landingPageParams2, i2)) == null || (openMode = landingPageParam.getOpenMode()) == null) {
            openMode = "DEFAULT";
        }
        String str8 = openMode;
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(TelemetryConfig.class, "clazz");
        Nj nj = new Nj(((TelemetryConfig) AbstractC5020z4.f6856a.a(TelemetryConfig.class)).getMaxTemplateEvents());
        MetaInfo metaInfo5 = ad.getMetaInfo();
        if (metaInfo5 != null && (landingPageParams = metaInfo5.getLandingPageParams()) != null) {
            z3 = false;
            LandingPageParam landingPageParam2 = (LandingPageParam) CollectionsKt.getOrNull(landingPageParams, 0);
            if (landingPageParam2 == null || (inlineParams = landingPageParam2.getAParams()) == null) {
            }
            inlineParams.setTargetBundleId(ad.getBidBundle());
            inlineParams.setPingMode(this.c.getInlineInstaller().getEffectivePingMode());
            C4961x0 c4961x02 = this.l;
            String strT = t();
            String impressionId2 = ad.getImpressionId();
            String str9 = impressionId2 != null ? "" : impressionId2;
            String telemetryMetadataBlob = ad.getTelemetryMetadataBlob();
            String str10 = telemetryMetadataBlob != null ? "" : telemetryMetadataBlob;
            C4437eb c4437eb = this.v;
            ?? r37 = c4437eb == null ? c4437eb.b : z3;
            com.inmobi.media.ads.network.common.model.Ad adP = p();
            String str11 = (adP != null || (metaInfo = adP.getMetaInfo()) == null || (creativeType = metaInfo.getCreativeType()) == null) ? "" : creativeType;
            com.inmobi.media.ads.network.common.model.Ad adP2 = p();
            String str12 = (adP2 != null || (creativeId = adP2.getCreativeId()) == null) ? "" : creativeId;
            AdSet adSetS = s();
            return new C4739p0(str5, z2, j, z, creativeID, str7, str4, str2, this, str6, linkedHashMap, Boolean.valueOf(z4), watermarkData, adQualityControl, bU, linkedHashSet, impressionId, str8, new Ij(c4961x02, strT, str9, str10, r37, str11, str12, adSetS == null ? adSetS.getIsRewarded() : z3, i, this.z.k, nj, "default", inlineParams), this.i);
        }
        z3 = false;
        InlineParams inlineParams = new InlineParams(null, null, 0, 7, null);
        inlineParams.setTargetBundleId(ad.getBidBundle());
        inlineParams.setPingMode(this.c.getInlineInstaller().getEffectivePingMode());
        C4961x0 c4961x022 = this.l;
        String strT2 = t();
        String impressionId22 = ad.getImpressionId();
        if (impressionId22 != null) {
        }
        String telemetryMetadataBlob2 = ad.getTelemetryMetadataBlob();
        if (telemetryMetadataBlob2 != null) {
        }
        C4437eb c4437eb2 = this.v;
        if (c4437eb2 == null) {
        }
        com.inmobi.media.ads.network.common.model.Ad adP3 = p();
        if (adP3 != null) {
        }
        com.inmobi.media.ads.network.common.model.Ad adP22 = p();
        if (adP22 != null) {
        }
        AdSet adSetS2 = s();
        return new C4739p0(str5, z2, j, z, creativeID, str7, str4, str2, this, str6, linkedHashMap, Boolean.valueOf(z4), watermarkData, adQualityControl, bU, linkedHashSet, impressionId, str8, new Ij(c4961x022, strT2, str9, str10, r37, str11, str12, adSetS2 == null ? adSetS2.getIsRewarded() : z3, i, this.z.k, nj, "default", inlineParams), this.i);
    }

    public final void b(Ej renderView, String errorCode) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        int iIndexOf = this.h.indexOf(renderView);
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.b("n1", "fireLoadAdTokenUrlFailed : " + iIndexOf + ServerSentEventKt.SPACE + this + " errorCode: " + errorCode);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(iIndexOf);
        if (adB != null) {
            List<String> listA = AbstractC4334ak.a(adB, "load_ad_token_url_failure");
            boolean zContains = this.c.getDisableAppendingKeysForBeacons().contains("load_ad_token_url_failure");
            for (String url : listA) {
                if (!zContains) {
                    Uri uri = Uri.parse(url);
                    Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(this)");
                    url = uri.buildUpon().appendQueryParameter("error", errorCode).build().toString();
                    Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
                }
                X3 x3 = X3.f6258a;
                Z9 z92 = this.i;
                Intrinsics.checkNotNullParameter(url, "url");
                X3.a(url, true, z92);
            }
        }
    }

    public final void d(AbstractC4541i1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "onLoadSuccess " + this);
        }
        AdMetaInfo adMetaInfoK = k();
        if (adMetaInfoK == null) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.b("n1", "load success - ad unit null");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2107);
            return;
        }
        b((byte) 1);
        Z9 z93 = this.i;
        if (z93 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z93.a("n1", "callback - onAdLoadSucceeded");
        }
        listener.c(adMetaInfoK);
    }

    public void d() throws JSONException {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "clear " + this);
        }
        if (this.k) {
            return;
        }
        this.k = true;
        Handler handler = this.j;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        e();
        C4437eb c4437eb = this.v;
        if (c4437eb != null) {
            c4437eb.b = 0;
        }
        K();
        c((byte) 0);
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.d("n1", "AdUnit " + this + " state - CREATED");
        }
        C4972xb c4972xb = this.g;
        String id = this.f6586a;
        c4972xb.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            List list = (List) c4972xb.c.get(id);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
                }
            }
            List list2 = (List) c4972xb.c.remove(id);
            if (list2 != null) {
                list2.clear();
            }
        } catch (Exception unused) {
        }
        this.m = null;
        this.s = false;
    }

    @Override // com.inmobi.media.Gj
    public final void d(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        if (this.C) {
            return;
        }
        this.C = true;
        Oj oj = renderView.f0;
        if (oj != null) {
            Map mapA = oj.a();
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("AttachedToWindow", mapA, EnumC4704nm.f6602a);
        }
    }

    public final void d(short s) {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitAdShowFailed " + this);
        }
        HashMap map = new HashMap();
        long j = this.z.f;
        CoroutineScope coroutineScope = AbstractC4903un.f6756a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("errorCode", Short.valueOf(s));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        if (adQ == null || (impressionId = adQ.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adQ2 = q();
        if (adQ2 != null && (metaInfo = adQ2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        b(map);
        a(q(), map);
        c("AdShowFailed", map);
    }

    public final void c(String podAdContext) {
        Intrinsics.checkNotNullParameter(podAdContext, "podAdContext");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "setPodAdContext " + this);
        }
        if (this.s) {
            this.t = podAdContext;
        }
    }

    @Override // com.inmobi.media.Gj
    public final void c() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onAdScreenDisplayFailed " + this);
        }
        if (this.k || o() == null) {
            return;
        }
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.b("n1", "Ad failed to display");
        }
        Handler handler = this.j;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4683n1.b(this.f$0);
                }
            });
        }
    }

    public final void c(short s) {
        long j;
        long jElapsedRealtime;
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitAdLoadFailedEvent " + this);
        }
        HashMap map = new HashMap();
        if (s == 2138 || s == 2109) {
            j = this.z.e;
            CoroutineScope coroutineScope = AbstractC4903un.f6756a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else if (s == 2139) {
            j = this.z.g;
            CoroutineScope coroutineScope2 = AbstractC4903un.f6756a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            j = this.z.c;
            CoroutineScope coroutineScope3 = AbstractC4903un.f6756a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        map.put("latency", Long.valueOf(jElapsedRealtime - j));
        map.put("errorCode", Short.valueOf(s));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adP = p();
        if (adP == null || (impressionId = adP.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adP2 = p();
        if (adP2 != null && (metaInfo = adP2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        C4437eb c4437eb = this.v;
        if (c4437eb != null) {
            map.put("retryCount", Integer.valueOf(c4437eb.b));
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        b(map);
        a(p(), map);
        c("AdLoadFailed", map);
    }

    @Override // com.inmobi.media.Gj
    public final void g(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "RenderView completed loading ad content, for index " + this.h.indexOf(renderView) + ServerSentEventKt.SPACE + this);
        }
    }

    public final boolean d(byte b) {
        int iB0;
        Integer num;
        long j;
        Integer num2;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "startTimer " + this);
        }
        if (b == 0) {
            C4695nd c4695nd = this.w;
            if (c4695nd != null && (num2 = c4695nd.d) != null) {
                iB0 = num2.intValue();
                j = iB0;
            }
            j = 15000;
        } else if (b == 1) {
            C4695nd c4695nd2 = this.w;
            if (c4695nd2 != null) {
                iB0 = c4695nd2.c;
                j = iB0;
            }
            j = 15000;
        } else {
            if (b == 2) {
                C4695nd c4695nd3 = this.w;
                if (c4695nd3 != null && (num = c4695nd3.e) != null) {
                    iB0 = num.intValue();
                }
                j = 15000;
            } else if (b == 4) {
                TimeoutConfigurations timeoutConfigurations = this.e;
                Intrinsics.checkNotNull(timeoutConfigurations);
                iB0 = timeoutConfigurations.b0();
            } else {
                Z9 z92 = this.i;
                if (z92 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z92.b("n1", "Invalid value for timeOutScenario passed!. Please pass a valid value");
                }
                return false;
            }
            j = iB0;
        }
        Bm bm = this.f6587n;
        return bm != null && bm.a(b, j);
    }

    public final void c(String eventType, Map kv) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(kv, "kv");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitTelemetryEvent " + this);
        }
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b(eventType, kv, EnumC4704nm.f6602a);
    }

    @Override // com.inmobi.media.Gj
    public final void c(Ej renderView) {
        MetaInfo metaInfo;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "fireImpressionTracker " + this);
        }
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        com.inmobi.media.ads.network.common.model.Ad adB = b(this.h.indexOf(renderView));
        if (Intrinsics.areEqual((adB == null || (metaInfo = adB.getMetaInfo()) == null) ? null : metaInfo.getCreativeType(), "video") || adB == null) {
            return;
        }
        for (String url : AbstractC4334ak.a(adB, "impression")) {
            C4873tm telemetryOnAdImpression = renderView.getTelemetryOnAdImpression();
            telemetryOnAdImpression.getClass();
            Intrinsics.checkNotNullParameter("adResponseTracker", "<set-?>");
            telemetryOnAdImpression.f = "adResponseTracker";
            X3 x3 = X3.f6258a;
            C4342b0 c4342b0 = new C4342b0(this.u, telemetryOnAdImpression);
            Z9 z92 = this.i;
            Intrinsics.checkNotNullParameter(url, "url");
            Vh.a(Sh.f6166a, new P3(url, z92, c4342b0, null));
        }
    }

    public final boolean a(com.inmobi.media.ads.network.common.model.Ad ad) {
        Short sh;
        Pair pair;
        Q0 features;
        boolean enableImmersive = this.c.getRendering().getEnableImmersive();
        boolean z = AbstractC4601k6.i;
        boolean zA = (ad == null || (features = ad.getFeatures()) == null) ? false : features.a(false);
        boolean z2 = enableImmersive && z && zA;
        if (!z2) {
            StringBuilder sb = new StringBuilder("Immersive not supported on");
            BitSet bitSet = new BitSet(3);
            ArrayList arrayList = new ArrayList();
            if (!enableImmersive) {
                arrayList.add(" config");
                bitSet.set(0);
            }
            if (!z) {
                arrayList.add(" device");
                bitSet.set(1);
            }
            if (!zA) {
                arrayList.add(" ad");
                bitSet.set(2);
            }
            sb.append(CollectionsKt.joinToString$default(arrayList, com.amazon.a.a.o.b.f.f4369a, null, null, 0, null, null, 62, null));
            Intrinsics.checkNotNullParameter(bitSet, "bitSet");
            if (bitSet.get(0) && bitSet.get(1) && bitSet.get(2)) {
                sh = (short) 2202;
            } else if (bitSet.get(0) && bitSet.get(1)) {
                sh = (short) 2200;
            } else if (bitSet.get(0) && bitSet.get(2)) {
                sh = (short) 2199;
            } else if (bitSet.get(1) && bitSet.get(2)) {
                sh = (short) 2201;
            } else if (bitSet.get(0)) {
                sh = (short) 2196;
            } else if (bitSet.get(1)) {
                sh = (short) 2197;
            } else {
                sh = bitSet.get(2) ? (short) 2198 : null;
            }
            short sShortValue = sh != null ? sh.shortValue() : (short) -1;
            if (sShortValue == -1) {
                pair = new Pair("Invalid Reason", (short) -1);
            } else {
                pair = new Pair(sb.toString(), Short.valueOf(sShortValue));
            }
            String str = (String) pair.component1();
            short sShortValue2 = ((Number) pair.component2()).shortValue();
            HashMap map = new HashMap();
            map.put("reason", str);
            map.put("errorCode", Short.valueOf(sShortValue2));
            c("ImmersiveNotSupported", map);
        }
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "Immersive support - config, device, adResponse - (" + enableImmersive + ServerSentEventKt.SPACE + z + ServerSentEventKt.SPACE + zA + ")");
        }
        return z2;
    }

    public final void a(AbstractC4541i1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onAdDisplayed " + this);
        }
        AdMetaInfo adMetaInfoK = k();
        if (adMetaInfoK == null) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.b("n1", "callback onAdDisplayed failed. ad meta info is null");
            }
            b(listener);
            return;
        }
        Z9 z93 = this.i;
        if (z93 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z93.a("n1", "callback - onAdDisplayed");
        }
        listener.a(adMetaInfoK);
    }

    public final void a(AdResponse adResponse) {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        Intrinsics.checkNotNullParameter(adResponse, "adResponse");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "handleAdFetchSuccessful " + this);
        }
        if (!this.k && o() != null) {
            if (this.b == 1) {
                this.m = adResponse;
                AdSet adSetS = s();
                this.s = adSetS != null ? adSetS.getIsPod() : false;
                this.h = new CopyOnWriteArrayList();
                AdSet adSetS2 = s();
                if (adSetS2 != null && (ads = adSetS2.getAds()) != null) {
                    for (com.inmobi.media.ads.network.common.model.Ad ad : ads) {
                        this.h.add(null);
                    }
                }
                G();
                return;
            }
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.b("n1", "incorrect state - " + ((int) this.b));
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2118);
            return;
        }
        c((short) 2185);
        Z9 z93 = this.i;
        if (z93 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z93.b("n1", "adUnit is destroyed");
        }
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "handleMarkupFetchFailure " + this);
        }
        try {
            if (this.b == 1) {
                Z9 z92 = this.i;
                if (z92 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z92.b("n1", "Failed to fetch ad for placement id: " + this.l + ", reason - " + inMobiAdRequestStatus.getMessage());
                }
                String str = "MarkupFetch failed reason is: " + inMobiAdRequestStatus.getMessage();
                Z9 z93 = this.i;
                if (z93 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z93.b("n1", str);
                }
                Z9 z94 = this.i;
                if (z94 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z94.d("n1", "AdUnit " + this + " state - FAILED");
                }
                c((byte) 3);
                b((byte) 1);
                if (s != 0) {
                    b(s);
                }
                AbstractC4541i1 abstractC4541i1N = n();
                if (abstractC4541i1N != null) {
                    abstractC4541i1N.a(inMobiAdRequestStatus);
                    return;
                }
                Z9 z95 = this.i;
                if (z95 != null) {
                    z95.a();
                }
            }
        } catch (Exception e) {
            Z9 z96 = this.i;
            if (z96 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z96.a("n1", "onAdFetchFailed with error: ", e);
            }
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
    }

    public final void a(short s) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.b("n1", "handleAdShowFailure " + this + " errorCode - " + ((int) s));
        }
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.d("n1", "AdUnit " + this + " state - FAILED");
        }
        c((byte) 3);
        b((byte) 4);
        AbstractC4541i1 abstractC4541i1N = n();
        if (abstractC4541i1N != null) {
            abstractC4541i1N.b();
        }
        if (s != 0) {
            d(s);
        }
    }

    public final void a(InMobiAdRequestStatus requestStatus, boolean z, short s) {
        Intrinsics.checkNotNullParameter(requestStatus, "requestStatus");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.b("n1", "handleAdFetchFailure " + this + " errorCode - " + ((int) s));
        }
        if (this.b == 3 && z) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.d("n1", "AdUnit " + this + " state - FAILED");
            }
            c((byte) 3);
            b((byte) 1);
        }
        AbstractC4541i1 abstractC4541i1N = n();
        if (abstractC4541i1N != null) {
            abstractC4541i1N.a(this, requestStatus);
        }
        if (s != 0) {
            b(s);
        }
    }

    public final void a(Map map) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "setPublisherSuppliedExtras " + this + " - " + map);
        }
        this.l.c = map;
    }

    public static final Unit a(AbstractC4683n1 abstractC4683n1) {
        C4852t1 c4852t1 = abstractC4683n1.z;
        c4852t1.getClass();
        c4852t1.e = SystemClock.elapsedRealtime();
        abstractC4683n1.g();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit a(AbstractC4683n1 abstractC4683n1, B6 errorCode) {
        short s;
        Intrinsics.checkNotNullParameter(errorCode, "it");
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        int iOrdinal = errorCode.ordinal();
        if (iOrdinal == 0) {
            s = 2100;
        } else if (iOrdinal != 21) {
            switch (iOrdinal) {
                case 12:
                    s = 2101;
                    break;
                case 13:
                    s = 2102;
                    break;
                case 14:
                    s = 2103;
                    break;
                case 15:
                    s = 2104;
                    break;
                case 16:
                    s = 2105;
                    break;
            }
        } else {
            s = 2228;
        }
        abstractC4683n1.a(inMobiAdRequestStatus, true, s);
        return Unit.INSTANCE;
    }

    public final void a(final Function0 onSuccess, final Function1 onMaxRetryReached) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onMaxRetryReached, "onMaxRetryReached");
        Z9 z9 = this.i;
        Object uc = null;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            C4437eb c4437eb = this.v;
            z9.c("n1", "loadWithRetry " + (c4437eb != null ? Integer.valueOf(c4437eb.b) : null));
        }
        C4437eb c4437eb2 = this.v;
        if (c4437eb2 != null) {
            B6 b6A = Sf.a();
            if (b6A == null) {
                uc = Lg.f6009a;
            } else {
                int i = c4437eb2.b + 1;
                c4437eb2.b = i;
                if (i >= c4437eb2.f6410a.b) {
                    uc = new Uc(b6A);
                } else {
                    uc = Ii.f5942a;
                }
            }
        }
        if (uc instanceof Uc) {
            onMaxRetryReached.invoke(((Uc) uc).f6204a);
            return;
        }
        if (uc instanceof Lg) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.c("n1", "load with retry success");
            }
            onSuccess.invoke();
            return;
        }
        if (!(uc instanceof Ii)) {
            if (uc == null) {
                Z9 z93 = this.i;
                if (z93 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z93.c("n1", "shouldProceedToLoad result null. starting as if we have internet.");
                }
                onSuccess.invoke();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Z9 z94 = this.i;
        if (z94 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z94.c("n1", "load failed, retrying");
        }
        this.x.postDelayed(new Runnable() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4683n1.a(this.f$0, onSuccess, onMaxRetryReached);
            }
        }, this.w != null ? r8.f6595a : 1000L);
    }

    public static final void a(AbstractC4683n1 abstractC4683n1, Function0 function0, Function1 function1) {
        Z9 z9 = abstractC4683n1.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            C4437eb c4437eb = abstractC4683n1.v;
            z9.c("n1", "Loading from retry Handler " + (c4437eb != null ? Integer.valueOf(c4437eb.b) : null));
        }
        abstractC4683n1.a(function0, function1);
    }

    public void a(byte[] bArr) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "load response " + this);
        }
        C4852t1 c4852t1 = this.z;
        c4852t1.getClass();
        c4852t1.c = SystemClock.elapsedRealtime();
        if (C()) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.a("n1", "isBlockingStateForLoadWithResponse - blocking");
                return;
            }
            return;
        }
        if (bArr != null && bArr.length != 0) {
            c((byte) 1);
            Z9 z93 = this.i;
            if (z93 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z93.d("n1", "AdUnit " + this + " state - LOADING");
            }
            this.g.a(this.f6586a, new C4625l1(bArr, this, null));
            return;
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD), true, (short) 2143);
        Z9 z94 = this.i;
        if (z94 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z94.a("n1", "null response. failing");
        }
    }

    public static final void a(AbstractC4683n1 abstractC4683n1, Z z) {
        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
        String str = "handleAdLoadFailureExceptionInWaterfall: " + z;
        W w = z.b;
        if (w instanceof C5008yk) {
            abstractC4683n1.getClass();
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("latency", Long.valueOf(SystemClock.elapsedRealtime() - abstractC4683n1.z.d)), TuplesKt.to("networkType", Y5.g()), TuplesKt.to("plId", Long.valueOf(abstractC4683n1.l.f6808a)));
            String str2 = abstractC4683n1.l.f;
            if (str2 != null) {
                mapMutableMapOf.put("plType", str2);
            }
            String str3 = abstractC4683n1.l.e;
            if (str3 != null) {
                mapMutableMapOf.put("adType", str3);
            }
            abstractC4683n1.b("ServerNoFill", mapMutableMapOf);
            abstractC4683n1.b(z.f6303a, (short) 0);
            return;
        }
        if (w instanceof C4602k7) {
            abstractC4683n1.b(z.f6303a, ((C4602k7) w).f6526a);
            return;
        }
        if (w instanceof C4631l7) {
            abstractC4683n1.b(MapsKt.mutableMapOf(TuplesKt.to("errorCode", Integer.valueOf(((C4631l7) w).f6547a))));
            abstractC4683n1.b(z.f6303a, (short) 2205);
        } else {
            if (w instanceof C4954wk) {
                abstractC4683n1.b(((C4954wk) w).f6800a);
                abstractC4683n1.b(z.f6303a, (short) 0);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final void a(AbstractC4683n1 abstractC4683n1, Ej ej) {
        abstractC4683n1.m(ej);
    }

    @Override // com.inmobi.media.Gj
    public final void a(final Ej renderView, final String errorCode) {
        Handler handler;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "onRenderViewSignaledAdFailed " + this);
        }
        if (this.k || o() == null || (handler = this.j) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4683n1.a(this.f$0, renderView, errorCode);
            }
        });
    }

    public static final void a(AbstractC4683n1 abstractC4683n1, Ej ej, String str) {
        abstractC4683n1.a(ej, (short) 2137, str);
    }

    public void a(Ej ej, short s, String failureErrorCode) {
        Intrinsics.checkNotNullParameter(failureErrorCode, "failureErrorCode");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.b("n1", "Render view signaled ad failed, for index " + this.h.indexOf(ej) + ServerSentEventKt.SPACE + this);
        }
        if (ej == null || !Intrinsics.areEqual(ej.getMarkupType(), "htmlUrl")) {
            return;
        }
        b(ej, failureErrorCode);
    }

    @Override // com.inmobi.media.Gj
    public final void a(HashMap rewards, Oj oj) {
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onAdRewardActionCompleted " + this);
        }
        C4852t1 c4852t1 = this.z;
        c4852t1.getClass();
        c4852t1.j = SystemClock.elapsedRealtime();
        if (this.k) {
            if (oj != null) {
                oj.a((short) 2425);
            }
        } else {
            if (o() == null) {
                if (oj != null) {
                    oj.a((short) 2428);
                    return;
                }
                return;
            }
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.a("n1", "Ad reward action completed. Params:" + rewards);
            }
            AbstractC4541i1 abstractC4541i1N = n();
            if (abstractC4541i1N != null) {
                abstractC4541i1N.a(rewards, oj);
            }
        }
    }

    @Override // com.inmobi.media.Gj
    public final void a(HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onAdInteraction " + this);
        }
        if (this.k || o() == null) {
            return;
        }
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.a("n1", "Ad interaction. Params: " + params);
        }
        AbstractC4541i1 abstractC4541i1N = n();
        if (abstractC4541i1N != null) {
            abstractC4541i1N.a(params);
        }
    }

    @Override // com.inmobi.media.Gj
    public final void a(final C4873tm telemetryOnAdImpression) {
        C4902um c4902um;
        AtomicBoolean atomicBoolean;
        Intrinsics.checkNotNullParameter(telemetryOnAdImpression, "telemetryOnAdImpression");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onImpressionFiredFromTemplate " + this);
        }
        telemetryOnAdImpression.getClass();
        Intrinsics.checkNotNullParameter("imraid_impressionFired", "<set-?>");
        telemetryOnAdImpression.f = "imraid_impressionFired";
        if (!this.k && o() != null) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.a("n1", "onImpressionFiredFromTemplate");
            }
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.inmobi.media.n1$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4683n1.a(this.f$0, telemetryOnAdImpression);
                    }
                });
                return;
            }
            return;
        }
        C4852t1 c4852t1 = telemetryOnAdImpression.f6736a;
        if (c4852t1 == null || (c4902um = c4852t1.b) == null || (atomicBoolean = c4902um.f6755a) == null || !atomicBoolean.getAndSet(true)) {
            LinkedHashMap linkedHashMapA = telemetryOnAdImpression.a();
            linkedHashMapA.put("networkType", Y5.g());
            linkedHashMapA.put("errorCode", (short) 2180);
            String str = telemetryOnAdImpression.d;
            if (str == null) {
                str = "";
            }
            linkedHashMapA.put("impressionId", str);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("AdImpressionSuccessful", linkedHashMapA, EnumC4704nm.f6602a);
        }
    }

    public static final void a(AbstractC4683n1 abstractC4683n1, C4873tm c4873tm) {
        abstractC4683n1.u.a(c4873tm);
    }

    @Override // com.inmobi.media.Gj, com.inmobi.media.InterfaceC4677mn
    public final void a() {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onUserLeaveApplication " + this);
        }
        if (this.k || o() == null) {
            return;
        }
        Z9 z92 = this.i;
        if (z92 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z92.a("n1", "User left application");
        }
        AbstractC4541i1 abstractC4541i1N = n();
        if (abstractC4541i1N != null) {
            abstractC4541i1N.e();
        }
    }

    public final void a(com.inmobi.media.ads.network.common.model.Ad ad, Map map) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "updateIdsInTelemetryPayload " + this);
        }
        if (ad != null) {
            map.put(UnifiedMediationParams.KEY_CREATIVE_ID, ad.getCreativeId());
        }
    }

    @Override // com.inmobi.media.Gj
    public final void a(String eventType, HashMap kv) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(kv, "kv");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "onRenderViewRequestedAction " + this);
        }
        c(eventType, kv);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(String str, Map map) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "addRetryCountToTelemetryEvent event - " + str);
        }
        switch (str.hashCode()) {
            case -1959333523:
                if (!str.equals("RenderSuccess")) {
                    return;
                }
                break;
            case 167123846:
                if (!str.equals("ServerFill")) {
                    return;
                }
                break;
            case 885222501:
                if (!str.equals("ServerError")) {
                    return;
                }
                break;
            case 925075267:
                if (!str.equals("AdLoadSuccessful")) {
                    return;
                }
                break;
            case 1881615718:
                if (!str.equals("AdLoadFailed")) {
                    return;
                }
                break;
            case 1925668903:
                if (!str.equals("ServerNoFill")) {
                    return;
                }
                break;
            default:
                return;
        }
        C4437eb c4437eb = this.v;
        if (c4437eb != null) {
            map.put("retryCount", Integer.valueOf(c4437eb.b));
        }
    }

    public final void a(Ej ej, LinkedHashSet linkedHashSet) {
        Ej ej2;
        C4640lg c4640lgA;
        AdConfig.ViewabilityConfig viewability;
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "omidSessionForHtmlMarkup " + this);
        }
        AdConfig adConfig = this.c;
        AdConfig.OmidConfig omidConfig = (adConfig == null || (viewability = adConfig.getViewability()) == null) ? null : viewability.getOmidConfig();
        if (omidConfig == null || omidConfig.isOmidEnabled()) {
            Fg.f5871a.getClass();
            if (Omid.isActive()) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    Jm jm = (Jm) it.next();
                    if (3 == jm.f5969a) {
                        try {
                            Intrinsics.checkNotNullParameter("creativeType", "key");
                            Intrinsics.checkNotNullParameter(String.class, "classType");
                            Object obj = jm.b.get("creativeType");
                            String str = (String) (String.class.isInstance(obj) ? String.class.cast(obj) : null);
                            Intrinsics.checkNotNullParameter("customReferenceData", "key");
                            Intrinsics.checkNotNullParameter(String.class, "classType");
                            Object obj2 = jm.b.get("customReferenceData");
                            String str2 = (String) (String.class.isInstance(obj2) ? String.class.cast(obj2) : null);
                            Intrinsics.checkNotNullParameter("isolateVerificationScripts", "key");
                            Intrinsics.checkNotNullParameter(Boolean.class, "classType");
                            Object obj3 = jm.b.get("isolateVerificationScripts");
                            Boolean bool = (Boolean) (Boolean.class.isInstance(obj3) ? Boolean.class.cast(obj3) : null);
                            Intrinsics.checkNotNullParameter("impressionType", "key");
                            Intrinsics.checkNotNullParameter(Byte.class, "classType");
                            Object obj4 = jm.b.get("impressionType");
                            Byte b = (Byte) (Byte.class.isInstance(obj4) ? Byte.class.cast(obj4) : null);
                            if (str == null || bool == null || b == null) {
                                ej2 = ej;
                                c4640lgA = null;
                            } else {
                                boolean zBooleanValue = bool.booleanValue();
                                String str3 = this.l.m;
                                byte bByteValue = b.byteValue();
                                ej2 = ej;
                                try {
                                    c4640lgA = AbstractC4950wg.a(str, ej2, zBooleanValue, str3, bByteValue, str2);
                                } catch (Exception e) {
                                    e = e;
                                    Z9 z92 = this.i;
                                    if (z92 != null) {
                                        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                                        z92.b("n1", "Setting up impression tracking for IAB encountered an unexpected error: " + e.getMessage());
                                    }
                                    Lazy lazy = Ba.f5784a;
                                    U9.a(e);
                                }
                            }
                            if (c4640lgA != null) {
                                jm.b.put("omidAdSession", c4640lgA);
                                jm.b.put("deferred", Boolean.TRUE);
                                Z9 z93 = this.i;
                                if (z93 != null) {
                                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                                    z93.a("n1", "OMID ad session created and WebView container registered with OMID");
                                }
                            } else {
                                Z9 z94 = this.i;
                                if (z94 != null) {
                                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                                    z94.a("n1", "Ignoring IAB meta data for this ad markup");
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            ej2 = ej;
                        }
                        ej = ej2;
                    }
                }
            }
        }
    }

    public final void a(com.inmobi.media.ads.network.common.model.Ad ad, String str) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "updateAdForBlob " + this);
        }
        ad.setWebVast(str);
        b(ad);
    }

    public final void a(String blob, String str) {
        Intrinsics.checkNotNullParameter(blob, "blob");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "saveBlob " + this);
        }
        this.g.a(this.f6586a, new C4655m1(this, str, blob, null));
    }

    public final void a(String jsCallbackNamespace, String callback, InterfaceC4374c3 receiver, String str) {
        Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "getBlob " + this);
        }
        this.g.a(this.f6586a, new C4596k1(this, str, receiver, jsCallbackNamespace, callback, null));
    }

    public void a(int i, Ej renderView, Context context) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "Show pod ad with index : " + i + " from creative: " + this.h.indexOf(renderView) + ServerSentEventKt.SPACE + this);
        }
        if (i >= 0) {
            this.p = i;
        } else {
            this.p++;
        }
    }

    public void a(Ej renderView, Activity activity) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "closeCurrentPodAd " + this);
        }
    }

    public boolean a(Ej renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Z9 z9 = this.i;
        if (z9 == null) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
        z9.c("n1", "hasNextAdInAdPod " + this);
        return false;
    }

    public void a(byte b) {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "onTimeOut " + this);
        }
        if (b == 0) {
            Z9 z92 = this.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z92.a("n1", "AdRequestTimeOut by timer, Adstate=" + ((int) this.b));
            }
            if (this.b != 3) {
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), (short) 2109);
                return;
            }
            return;
        }
        if (b != 2 && b != 1) {
            if (b == 4) {
                Z9 z93 = this.i;
                if (z93 != null) {
                    Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                    z93.a("n1", "Show RequestTimeOut by show timer");
                }
                AbstractC4541i1 abstractC4541i1N = n();
                if (abstractC4541i1N != null) {
                    abstractC4541i1N.d();
                    return;
                }
                return;
            }
            Z9 z94 = this.i;
            if (z94 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z94.a("n1", "Unknown TimeOut ignored");
                return;
            }
            return;
        }
        Z9 z95 = this.i;
        if (z95 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z95.a("n1", "Internal LoadTimeOut by timer, Adstate=" + ((int) this.b));
        }
        if (this.b != 3) {
            this.x.removeCallbacksAndMessages(null);
            Z9 z96 = this.i;
            if (z96 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "TAG");
                z96.a("n1", "adUnitEventListener=" + n() + ", Adstate=" + ((int) this.b));
            }
            if (2 == this.b) {
                L();
                i();
                c(Sf.a() == null ? (short) 2139 : (short) 2203);
                AbstractC4541i1 abstractC4541i1N2 = n();
                if (abstractC4541i1N2 != null) {
                    abstractC4541i1N2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    return;
                }
                return;
            }
            if (1 == this.b) {
                L();
                c((short) 2138);
                AbstractC4541i1 abstractC4541i1N3 = n();
                if (abstractC4541i1N3 != null) {
                    abstractC4541i1N3.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT));
                }
            }
        }
    }

    public final void a(EnumC4909v2 mode, long j) {
        Tp viewableAd;
        String str;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "onDetachAbandon " + mode + ServerSentEventKt.SPACE + this);
        }
        CopyOnWriteArrayList<Ej> copyOnWriteArrayList = this.h;
        if ((copyOnWriteArrayList instanceof Collection) && copyOnWriteArrayList.isEmpty()) {
            return;
        }
        for (Ej ej : copyOnWriteArrayList) {
            if (ej != null && (viewableAd = ej.getViewableAd()) != null && viewableAd.d()) {
                EnumC4909v2 enumC4909v2 = EnumC4909v2.c;
                if (mode == enumC4909v2) {
                    J();
                }
                if (this.D) {
                    return;
                }
                this.D = true;
                if (mode == enumC4909v2) {
                    str = "BannerDetachReleased";
                } else {
                    str = "BannerDetachObserved";
                }
                a(str, j);
                return;
            }
        }
    }

    public final void a(String eventType, long j) {
        String impressionId;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.c("n1", "submitBannerDetachEvent " + eventType + ServerSentEventKt.SPACE + this);
        }
        HashMap map = new HashMap();
        map.put("latency", Long.valueOf(j));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        if (adQ == null || (impressionId = adQ.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        b(map);
        a(q(), map);
        c(eventType, map);
    }

    public final void a(int i, boolean z) throws JSONException {
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "Destroying container for index " + i + ServerSentEventKt.SPACE + this);
        }
        CopyOnWriteArrayList list = this.h;
        Intrinsics.checkNotNullParameter(list, "list");
        if (i < 0 || i >= list.size()) {
            return;
        }
        Ej ej = (Ej) this.h.get(i);
        if (ej != null) {
            ej.K0.set(z);
            ej.stopLoading();
            ej.b();
        }
        this.h.set(i, null);
    }

    public final void a(Ej ej, Integer num, int i) {
        int iIntValue;
        if (ej != null) {
            iIntValue = this.h.indexOf(ej);
        } else if (num == null) {
            return;
        } else {
            iIntValue = num.intValue();
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(iIntValue);
        if (adB != null) {
            Iterator it = AbstractC4334ak.a(adB, "pod_abort").iterator();
            while (it.hasNext()) {
                String url = StringsKt.replace$default(StringsKt.replace$default((String) it.next(), "$PODINDEX", String.valueOf(iIntValue), false, 4, (Object) null), "$REASON", String.valueOf(i), false, 4, (Object) null);
                X3 x3 = X3.f6258a;
                Z9 z9 = this.i;
                Intrinsics.checkNotNullParameter(url, "url");
                X3.a(url, true, z9);
            }
        }
    }

    @Override // com.inmobi.media.Gj
    public final void a(Ej renderView, String trackerName, Map macros) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(macros, "macros");
        Z9 z9 = this.i;
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z9.a("n1", "fireLandingPageTracker " + trackerName + ServerSentEventKt.SPACE + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(this.h.indexOf(renderView));
        if (adB != null) {
            for (String str : AbstractC4334ak.a(adB, trackerName)) {
                String url = str;
                for (Map.Entry entry : macros.entrySet()) {
                    url = StringsKt.replace$default(url, (String) entry.getKey(), (String) entry.getValue(), false, 4, (Object) null);
                }
                X3 x3 = X3.f6258a;
                Z9 z92 = this.i;
                Intrinsics.checkNotNullParameter(url, "url");
                X3.a(url, true, z92);
            }
            return;
        }
        Z9 z93 = this.i;
        if (z93 != null) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            z93.a("n1", "fireLandingPageTracker failed");
        }
    }

    @Override // com.inmobi.media.Gj
    public final void a(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        AbstractC4541i1 abstractC4541i1N = n();
        if (abstractC4541i1N != null) {
            abstractC4541i1N.a(log);
        }
    }

    @Override // com.inmobi.media.Fq
    public final String a(int i, double d) {
        return ((Fq) this.E.getValue()).a(i, d);
    }

    @Override // com.inmobi.media.Fq
    public final String a(double d) {
        return ((Fq) this.E.getValue()).a(d);
    }
}
