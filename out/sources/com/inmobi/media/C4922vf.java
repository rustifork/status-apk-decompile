package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.ads.network.common.model.LandingPageParam;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.inmobiJson.model.CTA;
import com.inmobi.media.ads.network.inmobiJson.model.Description;
import com.inmobi.media.ads.network.inmobiJson.model.Icon;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.Link;
import com.inmobi.media.ads.network.inmobiJson.model.NativeImage;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import com.inmobi.media.ads.network.inmobiJson.model.NativeVideo;
import com.inmobi.media.ads.network.inmobiJson.model.Title;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: renamed from: com.inmobi.media.vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4922vf extends AbstractC5014z {
    public final Uj b;
    public final C4672mi c;
    public final C4431e5 d;
    public final AbstractC4484g1 e;
    public final Nd f;
    public final Ed g;
    public final CoroutineScope h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Lazy f6774n;
    public final Lazy o;
    public final Lazy p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4922vf(Uj renderedStateCache, C4672mi publisherNativeViewData, C4431e5 contextualDataHandler, AbstractC4484g1 adSessionManager, Nd nativeBeaconProcessor, Ed nativeAdUnitComponent) {
        super(nativeAdUnitComponent.f5846a);
        Intrinsics.checkNotNullParameter(renderedStateCache, "renderedStateCache");
        Intrinsics.checkNotNullParameter(publisherNativeViewData, "publisherNativeViewData");
        Intrinsics.checkNotNullParameter(contextualDataHandler, "contextualDataHandler");
        Intrinsics.checkNotNullParameter(adSessionManager, "adSessionManager");
        Intrinsics.checkNotNullParameter(nativeBeaconProcessor, "nativeBeaconProcessor");
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        this.b = renderedStateCache;
        this.c = publisherNativeViewData;
        this.d = contextualDataHandler;
        this.e = adSessionManager;
        this.f = nativeBeaconProcessor;
        this.g = nativeAdUnitComponent;
        this.h = AbstractC4772q5.a(k());
        this.i = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.vf$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4922vf.g(this.f$0);
            }
        });
        this.j = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.vf$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4922vf.c(this.f$0);
            }
        });
        this.k = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.vf$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4922vf.e(this.f$0);
            }
        });
        this.l = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.vf$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4922vf.h(this.f$0);
            }
        });
        this.m = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.vf$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4922vf.b(this.f$0);
            }
        });
        this.f6774n = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.vf$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4922vf.a(this.f$0);
            }
        });
        this.o = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.vf$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4922vf.f(this.f$0);
            }
        });
        this.p = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.vf$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4922vf.d(this.f$0);
            }
        });
    }

    public static final Pj a(C4922vf c4922vf) {
        return new Pj(c4922vf.d, c4922vf.e, c4922vf.g);
    }

    public static final Sd b(C4922vf c4922vf) {
        Ed ed = c4922vf.g;
        AbstractC4484g1 clickSession = c4922vf.e;
        C4431e5 contextualDataHandler = c4922vf.d;
        Nd nativeBeaconProcessor = c4922vf.f;
        C4581je nativeLandingPageHandler = (C4581je) c4922vf.p.getValue();
        Y9 y9L = c4922vf.l();
        Intrinsics.checkNotNullParameter(ed, "<this>");
        Intrinsics.checkNotNullParameter(clickSession, "clickSession");
        Intrinsics.checkNotNullParameter(contextualDataHandler, "contextualDataHandler");
        Intrinsics.checkNotNullParameter(nativeBeaconProcessor, "nativeBeaconProcessor");
        Intrinsics.checkNotNullParameter(nativeLandingPageHandler, "nativeLandingPageHandler");
        Intrinsics.checkNotNullParameter(ed, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonAssetObject assetsObject = ed.b.getAssetsObject();
        if (assetsObject != null) {
            Title title = assetsObject.getTitle();
            if (title != null) {
                Link link2 = title.getLink();
                linkedHashMap.put((short) 3, new Kd(link2 != null ? link2.getUrl() : null, title.getTrackers()));
            }
            Description description = assetsObject.getDescription();
            if (description != null) {
                Link link3 = description.getLink();
                linkedHashMap.put((short) 4, new Kd(link3 != null ? link3.getUrl() : null, description.getTrackers()));
            }
            Icon icon = assetsObject.getIcon();
            if (icon != null) {
                Link link4 = icon.getLink();
                linkedHashMap.put((short) 5, new Kd(link4 != null ? link4.getUrl() : null, icon.getTrackers()));
            }
            CTA cta = assetsObject.getCta();
            if (cta != null) {
                Link link5 = cta.getLink();
                linkedHashMap.put((short) 6, new Kd(link5 != null ? link5.getUrl() : null, cta.getTrackers()));
            }
            Image adChoice = assetsObject.getAdChoice();
            if (adChoice != null) {
                Link link6 = adChoice.getLink();
                linkedHashMap.put((short) 7, new Kd(link6 != null ? link6.getUrl() : null, adChoice.getTrackers()));
            } else {
                linkedHashMap.put((short) 7, new Kd(ed.f5846a.b.f5902a.b.getNative().getAdChoiceConfig().getLink(), CollectionsKt.emptyList()));
            }
        }
        return new Sd(nativeLandingPageHandler, clickSession, contextualDataHandler, nativeBeaconProcessor, new Rd(ed.e, new Zj(linkedHashMap, ed.b.getMainLink(), ed.f5846a.b.g)), y9L);
    }

    public static final C4469fe c(C4922vf c4922vf) {
        CoroutineScope coroutineScope = c4922vf.h;
        Ip ip = (Ip) c4922vf.i.getValue();
        Ed ed = c4922vf.g;
        Intrinsics.checkNotNullParameter(ed, "<this>");
        AdConfig.NativeViewabilityConfig viewabilityConfig = ed.f5846a.b.f5902a.b.getNative().getViewabilityConfig();
        G g = ed.f5846a.b.m;
        Lp lp = new Lp(viewabilityConfig.getImpressionConfig().getPollInterval(), g.d, AbstractC4874tn.a(viewabilityConfig.getParentMinDimension().getDimensions()), g.c);
        MutableStateFlow mutableStateFlow = ((Mq) c4922vf.l.getValue()).b;
        c4922vf.l();
        return new C4469fe(coroutineScope, ip, lp, mutableStateFlow);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C4581je d(C4922vf c4922vf) {
        boolean z;
        String creativeType;
        String openMode;
        List<LandingPageParam> landingPageParams;
        LandingPageParam landingPageParam;
        List<LandingPageParam> landingPageParams2;
        LandingPageParam landingPageParam2;
        Context context = c4922vf.g.f5846a.f6827a.b;
        H h = c4922vf.f6852a.b;
        MetaInfo metaInfo = h.d;
        if (metaInfo == null || (landingPageParams2 = metaInfo.getLandingPageParams()) == null || (landingPageParam2 = (LandingPageParam) CollectionsKt.getOrNull(landingPageParams2, 0)) == null) {
            z = false;
        } else {
            z = true;
            if (!landingPageParam2.getSupportLockScreen()) {
            }
        }
        H h2 = c4922vf.f6852a.b;
        C4360bi c4360bi = h2.f5902a.f6672a;
        long j = c4360bi.f6357a;
        String str = h2.m.b;
        String str2 = c4360bi.h;
        String str3 = h2.c;
        MetaInfo metaInfo2 = h2.d;
        if (metaInfo2 == null || (creativeType = metaInfo2.getCreativeType()) == null) {
            creativeType = "unknown";
        }
        String str4 = creativeType;
        String str5 = c4922vf.g.f5846a.b.i;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = str5;
        H h3 = c4922vf.f6852a.b;
        boolean z2 = h3.b.f5833a;
        MetaInfo metaInfo3 = h3.d;
        if (metaInfo3 == null || (landingPageParams = metaInfo3.getLandingPageParams()) == null || (landingPageParam = (LandingPageParam) CollectionsKt.getOrNull(landingPageParams, 0)) == null || (openMode = landingPageParam.getOpenMode()) == null) {
            openMode = "DEFAULT";
        }
        return new C4581je(new C4610ke(context, h, z, new Zb(j, str, str2, "native", str3, str4, str6, z2, openMode), (Dd) c4922vf.g.f.getValue(), c4922vf.g.c, c4922vf.l()));
    }

    public static final Fe e(C4922vf c4922vf) {
        Vc c4630l6;
        NativeMedia media;
        NativeVideo video;
        CoroutineScope coroutineScope = c4922vf.h;
        Ed ed = c4922vf.g;
        Ip viewHolderConfig = (Ip) c4922vf.i.getValue();
        Intrinsics.checkNotNullParameter(ed, "<this>");
        Intrinsics.checkNotNullParameter(viewHolderConfig, "viewHolderConfig");
        F f = ed.f5846a.b.f5903n;
        InMobiJsonResponse inMobiJsonResponse = ed.b;
        Intrinsics.checkNotNullParameter(inMobiJsonResponse, "<this>");
        JsonAssetObject assetsObject = inMobiJsonResponse.getAssetsObject();
        if ((assetsObject == null || (media = assetsObject.getMedia()) == null || (video = media.getVideo()) == null) ? false : video.getRequired()) {
            c4630l6 = new C4368bp(((C4637ld) ed.g.getValue()).e, f.f5855a);
        } else {
            AdConfig.NativeViewabilityConfig viewabilityConfig = ed.f5846a.b.f5902a.b.getNative().getViewabilityConfig();
            c4630l6 = new C4630l6(viewHolderConfig, new Lp(viewabilityConfig.getImpressionConfig().getPollInterval(), f.b, AbstractC4874tn.a(viewabilityConfig.getParentMinDimension().getDimensions()), f.f5855a));
        }
        return new Fe(coroutineScope, c4630l6, ((Mq) c4922vf.l.getValue()).b);
    }

    public static final C4729oi f(C4922vf c4922vf) {
        c4922vf.getClass();
        return new C4729oi();
    }

    public static final Ip g(C4922vf c4922vf) {
        NativeMedia media;
        NativeImage image;
        Icon icon;
        NativeMedia media2;
        NativeVideo video;
        NativeMedia media3;
        NativeMedia media4;
        Ed ed = c4922vf.g;
        C4672mi publisherNativeViewData = c4922vf.c;
        Intrinsics.checkNotNullParameter(ed, "<this>");
        Intrinsics.checkNotNullParameter(publisherNativeViewData, "publisherNativeViewData");
        AdConfig.NativeConfig nativeConfig = ed.f5846a.b.f5902a.b.getNative();
        JsonAssetObject assetsObject = ed.b.getAssetsObject();
        Boolean boolValueOf = null;
        String type = (assetsObject == null || (media4 = assetsObject.getMedia()) == null) ? null : media4.getType();
        InMobiJsonResponse inMobiJsonResponse = ed.b;
        Intrinsics.checkNotNullParameter(inMobiJsonResponse, "<this>");
        JsonAssetObject assetsObject2 = inMobiJsonResponse.getAssetsObject();
        if (Intrinsics.areEqual((assetsObject2 == null || (media3 = assetsObject2.getMedia()) == null) ? null : media3.getType(), "video")) {
            JsonAssetObject assetsObject3 = inMobiJsonResponse.getAssetsObject();
            if (assetsObject3 != null && (media2 = assetsObject3.getMedia()) != null && (video = media2.getVideo()) != null) {
                boolValueOf = Boolean.valueOf(video.getRequired());
            }
        } else {
            JsonAssetObject assetsObject4 = inMobiJsonResponse.getAssetsObject();
            if (assetsObject4 != null && (media = assetsObject4.getMedia()) != null && (image = media.getImage()) != null) {
                boolValueOf = Boolean.valueOf(image.getRequired());
            }
        }
        boolean required = false;
        boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
        if (Intrinsics.areEqual(type, "video")) {
            if (!zBooleanValue) {
                required = true;
            }
        } else if (assetsObject != null && (icon = assetsObject.getIcon()) != null) {
            required = icon.getRequired();
        }
        return new Ip(required, zBooleanValue, AbstractC4874tn.a(nativeConfig.getViewabilityConfig().getIconMinDimension().getDimensions()), AbstractC4874tn.a(nativeConfig.getViewabilityConfig().getMediaMinDimension().getDimensions()), publisherNativeViewData);
    }

    public static final Mq h(C4922vf c4922vf) {
        return new Mq(c4922vf.f6852a.b.f5902a.b.getViewability().getWindowPollingInterval(), c4922vf.h, c4922vf.c.f6579a.getParentView(), c4922vf.l());
    }
}
