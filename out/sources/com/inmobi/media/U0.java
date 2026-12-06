package com.inmobi.media;

import android.webkit.URLUtil;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.ads.network.common.model.MRC50Params;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.common.model.Trackers;
import com.inmobi.media.ads.network.common.model.TrackingInfo;
import com.inmobi.media.ads.network.common.model.Viewability;
import com.inmobi.media.ads.network.common.model.ViewabilityParams;
import com.inmobi.media.ads.network.inmobiJson.model.Icon;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeImage;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import com.inmobi.media.ads.network.inmobiJson.model.NativeVideo;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class U0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03d9  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C4768q1 adManagerComponent, AdResponse adResponse, Function2 onSuccess, Function1 onFailure) {
        List listEmptyList;
        String creativeType;
        Iterator it;
        short s;
        G g;
        F f;
        String creativeType2;
        F f2;
        MRC50Params mrc50;
        String creativeType3;
        ViewabilityParams inmobi;
        long millis;
        short s2;
        JsonAssetObject assetsObject;
        NativeVideo video;
        ?? required;
        Icon icon;
        String str;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        com.inmobi.media.ads.network.common.model.Ad ad;
        Yh pubContent;
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(adResponse, "adResponse");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        C4796r1 adManagerContext = adManagerComponent.f6648a;
        Intrinsics.checkNotNullParameter(adResponse, "adResponse");
        Intrinsics.checkNotNullParameter(adManagerContext, "adManagerContext");
        AdSet adSet = (AdSet) CollectionsKt.firstOrNull((List) adResponse.getAdSets());
        int i = 10;
        String str2 = "native";
        String str3 = "video";
        short s3 = 0;
        if (adSet == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            AdConfig adConfig = adManagerContext.b;
            adSet.getIsPod();
            E e = new E(adSet.getAdSetId(), adResponse.getRequestId(), adSet.getIsRewarded());
            LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads2 = adSet.getAds();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(ads2, 10));
            Iterator it2 = ads2.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                com.inmobi.media.ads.network.common.model.Ad ad2 = (com.inmobi.media.ads.network.common.model.Ad) next;
                MetaInfo metaInfo = ad2.getMetaInfo();
                String str4 = "unknown";
                if (metaInfo == null || (creativeType = metaInfo.getCreativeType()) == null) {
                    creativeType = "unknown";
                }
                Viewability viewability = (Viewability) CollectionsKt.getOrNull(ad2.getViewability(), s3);
                if (viewability == null || (inmobi = viewability.getInmobi()) == null) {
                    it = it2;
                    s = 0;
                    g = new G(adConfig.getNative().getViewabilityConfig().getImpressionConfig().getImpressionType(), ad2.getImpressionId(), I.b(creativeType, str2, adConfig), I.a(creativeType, str2, adConfig), new int[0]);
                } else {
                    int iA = I.a(inmobi.getTime());
                    int iA2 = I.a(inmobi.getView());
                    I.a(inmobi.getPixel());
                    it = it2;
                    if (iA == -1) {
                        iA = I.b(creativeType, str2, adConfig);
                    }
                    int i4 = iA;
                    if (iA2 == -1) {
                        iA2 = I.a(creativeType, str2, adConfig);
                    }
                    g = new G(inmobi.getType(), ad2.getImpressionId(), i4, iA2, inmobi.getFrame());
                    s = 0;
                }
                Viewability viewability2 = (Viewability) CollectionsKt.getOrNull(ad2.getViewability(), s);
                if (viewability2 == null || (mrc50 = viewability2.getMrc50()) == null) {
                    MetaInfo metaInfo2 = ad2.getMetaInfo();
                    if (metaInfo2 != null && (creativeType2 = metaInfo2.getCreativeType()) != null) {
                        str4 = creativeType2;
                    }
                    f = new F(Intrinsics.areEqual(str4, str3) ? adConfig.getNative().getViewabilityConfig().getMrc50Config().getVideoMinTimeViewed() : adConfig.getNative().getViewabilityConfig().getMrc50Config().getMinTimeViewed(), 50);
                } else {
                    int iA3 = I.a(mrc50.getTime());
                    int iA4 = I.a(mrc50.getView());
                    if (iA3 == -1 || iA4 == -1) {
                        MetaInfo metaInfo3 = ad2.getMetaInfo();
                        if (metaInfo3 != null && (creativeType3 = metaInfo3.getCreativeType()) != null) {
                            str4 = creativeType3;
                        }
                        f = new F(Intrinsics.areEqual(str4, str3) ? adConfig.getNative().getViewabilityConfig().getMrc50Config().getVideoMinTimeViewed() : adConfig.getNative().getViewabilityConfig().getMrc50Config().getMinTimeViewed(), 50);
                    } else {
                        f2 = new F(iA3, iA4);
                        String str5 = str3;
                        String markupType = ad2.getMarkupType();
                        MetaInfo metaInfo4 = ad2.getMetaInfo();
                        AdConfig adConfig2 = adConfig;
                        String creativeId = ad2.getCreativeId();
                        String str6 = str2;
                        E e2 = e;
                        String tracking = ad2.getTracking();
                        ArrayList arrayList2 = arrayList;
                        List<Trackers> trackers$media_release = ad2.getTrackers$media_release();
                        List<TrackingInfo> trackingInfo$media_release = ad2.getTrackingInfo$media_release();
                        ad2.getAllowAutoRedirection();
                        C4796r1 c4796r1 = adManagerContext;
                        arrayList2.add(new H(e2, markupType, metaInfo4, creativeId, tracking, trackers$media_release, trackingInfo$media_release, ad2.getContextData(), ad2.getTelemetryMetadataBlob(), ad2.getInsertionTimestampInMillis(), ad2.getExpiryTimestampInMillis(), ad2.getTransaction(), g, f2, c4796r1));
                        s3 = s;
                        arrayList = arrayList2;
                        i = 10;
                        e = e2;
                        adManagerContext = c4796r1;
                        i2 = i3;
                        it2 = it;
                        adConfig = adConfig2;
                        str2 = str6;
                        str3 = str5;
                    }
                }
                f2 = f;
                String str52 = str3;
                String markupType2 = ad2.getMarkupType();
                MetaInfo metaInfo42 = ad2.getMetaInfo();
                AdConfig adConfig22 = adConfig;
                String creativeId2 = ad2.getCreativeId();
                String str62 = str2;
                E e22 = e;
                String tracking2 = ad2.getTracking();
                ArrayList arrayList22 = arrayList;
                List<Trackers> trackers$media_release2 = ad2.getTrackers$media_release();
                List<TrackingInfo> trackingInfo$media_release2 = ad2.getTrackingInfo$media_release();
                ad2.getAllowAutoRedirection();
                C4796r1 c4796r12 = adManagerContext;
                arrayList22.add(new H(e22, markupType2, metaInfo42, creativeId2, tracking2, trackers$media_release2, trackingInfo$media_release2, ad2.getContextData(), ad2.getTelemetryMetadataBlob(), ad2.getInsertionTimestampInMillis(), ad2.getExpiryTimestampInMillis(), ad2.getTransaction(), g, f2, c4796r12));
                s3 = s;
                arrayList = arrayList22;
                i = 10;
                e = e22;
                adManagerContext = c4796r12;
                i2 = i3;
                it2 = it;
                adConfig = adConfig22;
                str2 = str62;
                str3 = str52;
            }
            listEmptyList = arrayList;
        }
        String str7 = str2;
        String str8 = str3;
        short s4 = s3;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listEmptyList, i));
        Iterator it3 = listEmptyList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(new C4987y(adManagerComponent, (H) it3.next()));
        }
        C4987y c4987y = (C4987y) CollectionsKt.firstOrNull((List) arrayList3);
        AdSet adSet2 = (AdSet) CollectionsKt.firstOrNull((List) adResponse.getAdSets());
        Object objB = (adSet2 == null || (ads = adSet2.getAds()) == null || (ad = (com.inmobi.media.ads.network.common.model.Ad) CollectionsKt.getOrNull(ads, s4)) == null || (pubContent = ad.getPubContent()) == null) ? null : pubContent.b();
        C4399d0 c4399d0 = adManagerComponent.d;
        H h = (H) CollectionsKt.firstOrNull(listEmptyList);
        if (h != null) {
            Intrinsics.checkNotNullParameter(h, "<this>");
            long timeToLive = h.f5902a.b.getCacheConfig(str7).getTimeToLive();
            millis = h.k;
            if (millis == -1) {
                millis = h.j + TimeUnit.SECONDS.toMillis(timeToLive);
            }
        } else {
            millis = 0;
        }
        c4399d0.h = millis;
        if (c4987y == null) {
            onFailure.invoke((short) 55);
            return;
        }
        if (!(objB instanceof InMobiJsonResponse)) {
            onFailure.invoke((short) 56);
            return;
        }
        InMobiJsonResponse inMobiJsonResponse = (InMobiJsonResponse) objB;
        if (inMobiJsonResponse == null || (assetsObject = inMobiJsonResponse.getAssetsObject()) == null) {
            s2 = 2300;
        } else {
            JsonAssetObject assetsObject2 = inMobiJsonResponse.getAssetsObject();
            if (assetsObject2.getIcon() == null && assetsObject2.getMedia() == null) {
                s2 = 2301;
            } else {
                JsonAssetObject assetsObject3 = inMobiJsonResponse.getAssetsObject();
                Icon icon2 = assetsObject3.getIcon();
                ?? required2 = icon2 != null ? icon2.getRequired() : s4;
                NativeMedia media = assetsObject3.getMedia();
                if (Intrinsics.areEqual(media != null ? media.getType() : null, "static")) {
                    NativeImage image = assetsObject3.getMedia().getImage();
                    required = image != null ? image.getRequired() : s4;
                    if (required2 == 0 || required != 0) {
                        icon = assetsObject.getIcon();
                        if (icon != null && icon.getRequired() && !URLUtil.isNetworkUrl(icon.getUrl())) {
                            s2 = 2303;
                        } else {
                            NativeMedia media2 = assetsObject.getMedia();
                            if (media2 != null) {
                                if (media2.getType().length() != 0) {
                                    if (StringsKt.equals(media2.getType(), "static", true)) {
                                        str = str8;
                                    } else {
                                        str = str8;
                                        if (!StringsKt.equals(media2.getType(), str, true)) {
                                            s2 = 2306;
                                        }
                                    }
                                    if (StringsKt.equals(media2.getType(), "static", true)) {
                                        if (media2.getImage() == null) {
                                            s2 = 2304;
                                        } else if (media2.getImage().getRequired() && media2.getImage().getAssets().isEmpty()) {
                                            s2 = 2307;
                                        }
                                    } else if (!StringsKt.equals(media2.getType(), str, true)) {
                                        s2 = s4;
                                    } else if (media2.getVideo() == null) {
                                        s2 = 2305;
                                    } else if (media2.getVideo().getRequired() && media2.getVideo().getVastTag().length() == 0) {
                                        s2 = 2308;
                                    }
                                }
                            }
                        }
                    } else {
                        s2 = 2302;
                    }
                } else {
                    NativeMedia media3 = assetsObject3.getMedia();
                    if (media3 != null && (video = media3.getVideo()) != null) {
                        required = video.getRequired();
                    }
                    if (required2 == 0) {
                        icon = assetsObject.getIcon();
                        if (icon != null) {
                            s2 = 2303;
                        }
                    }
                }
            }
        }
        if (s2 != 0) {
            onFailure.invoke(Short.valueOf(s2));
        } else {
            onSuccess.invoke(c4987y, objB);
        }
    }
}
