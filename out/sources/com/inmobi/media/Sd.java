package com.inmobi.media;

import android.webkit.URLUtil;
import com.iab.omid.library.inmobi.adsession.media.InteractionType;
import com.inmobi.media.ads.network.inmobiJson.model.MainLink;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes13.dex */
public final class Sd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4581je f6163a;
    public final InterfaceC4964x3 b;
    public final C4431e5 c;
    public final Nd d;
    public final Rd e;
    public final Y9 f;

    public Sd(C4581je nativeLandingPageHandler, InterfaceC4964x3 clickSession, C4431e5 contextualDataHandler, Nd nativeBeaconProcessor, Rd nativeClickModel, Y9 y9) {
        Intrinsics.checkNotNullParameter(nativeLandingPageHandler, "nativeLandingPageHandler");
        Intrinsics.checkNotNullParameter(clickSession, "clickSession");
        Intrinsics.checkNotNullParameter(contextualDataHandler, "contextualDataHandler");
        Intrinsics.checkNotNullParameter(nativeBeaconProcessor, "nativeBeaconProcessor");
        Intrinsics.checkNotNullParameter(nativeClickModel, "nativeClickModel");
        this.f6163a = nativeLandingPageHandler;
        this.b = clickSession;
        this.c = contextualDataHandler;
        this.d = nativeBeaconProcessor;
        this.e = nativeClickModel;
        this.f = y9;
    }

    public final void a(short s) {
        Y9 y9 = this.f;
        if (y9 != null) {
            ((Z9) y9).a("NativeClickProcessor", "onAssetClickEvent: assetType=" + ((int) s));
        }
        if (s == 7) {
            Y9 y92 = this.f;
            if (y92 != null) {
                ((Z9) y92).a("NativeClickProcessor", "Processing AD_CHOICE asset click");
            }
            a();
            return;
        }
        Y9 y93 = this.f;
        if (y93 != null) {
            ((Z9) y93).a("NativeClickProcessor", "Processing native asset click, tracking user interaction");
        }
        this.c.f();
        ((AbstractC4484g1) this.b).a(InteractionType.CLICK);
        b(s);
    }

    public final void b(short s) {
        List list;
        Rd rd = this.e;
        C4984xn c4984xn = rd.f6139a;
        ArrayList arrayListA = null;
        String str = c4984xn != null ? c4984xn.f6823a : null;
        List listA = Qd.a(rd);
        Y9 y9 = this.f;
        if (y9 != null) {
            ((Z9) y9).a("NativeClickProcessor", "processNativeAssetClick: assetId=" + ((int) s) + ", VAST clickThroughUrl=" + str + ", VAST trackers count=" + listA.size());
        }
        if (!AbstractC4515h4.a(str)) {
            Y9 y92 = this.f;
            if (y92 != null) {
                ((Z9) y92).a("NativeClickProcessor", "VAST URL is not a network URL, using response asset click URL");
            }
            Rd rd2 = this.e;
            Intrinsics.checkNotNullParameter(rd2, "<this>");
            Kd kd = (Kd) rd2.b.f6315a.get(Short.valueOf(s));
            String str2 = kd != null ? kd.f5984a : null;
            Rd rd3 = this.e;
            Intrinsics.checkNotNullParameter(rd3, "<this>");
            Kd kd2 = (Kd) rd3.b.f6315a.get(Short.valueOf(s));
            if (kd2 != null && (list = kd2.b) != null) {
                arrayListA = AbstractC4319a5.a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, list);
            }
            List listEmptyList = arrayListA == null ? CollectionsKt.emptyList() : arrayListA;
            Y9 y93 = this.f;
            if (y93 != null) {
                ((Z9) y93).a("NativeClickProcessor", "Response asset URL=" + str2 + ", trackers count=" + listEmptyList.size());
            }
            str = str2;
            listA = listEmptyList;
        }
        a((short) 0, str, listA);
    }

    public final void a(AbstractC4355bd mediaEvent) {
        Intrinsics.checkNotNullParameter(mediaEvent, "mediaEvent");
        Y9 y9 = this.f;
        if (y9 != null) {
            String simpleName = Reflection.getOrCreateKotlinClass(mediaEvent.getClass()).getSimpleName();
            Intrinsics.checkNotNullParameter(mediaEvent, "<this>");
            ((Z9) y9).a("NativeClickProcessor", "processIfMediaClickEvent: mediaEvent type=" + simpleName + ", isClickEvent=" + ((mediaEvent instanceof Uk) || (mediaEvent instanceof C4338ao) || (mediaEvent instanceof C4799r4)));
        }
        Intrinsics.checkNotNullParameter(mediaEvent, "<this>");
        boolean z = mediaEvent instanceof Uk;
        if (z || (mediaEvent instanceof C4338ao) || (mediaEvent instanceof C4799r4)) {
            Y9 y92 = this.f;
            if (y92 != null) {
                ((Z9) y92).a("NativeClickProcessor", "Media click event detected, tracking user interaction");
            }
            this.c.f();
            ((AbstractC4484g1) this.b).a(InteractionType.CLICK);
            if (z) {
                Y9 y93 = this.f;
                if (y93 != null) {
                    ((Z9) y93).a("NativeClickProcessor", "Processing StaticClick event");
                }
                a((Uk) mediaEvent);
                return;
            }
            if (mediaEvent instanceof C4338ao) {
                Y9 y94 = this.f;
                if (y94 != null) {
                    ((Z9) y94).a("NativeClickProcessor", "Processing VideoClick event");
                }
                b();
                return;
            }
            if (mediaEvent instanceof C4799r4) {
                Y9 y95 = this.f;
                if (y95 != null) {
                    ((Z9) y95).a("NativeClickProcessor", "Processing CompanionClick event");
                }
                a((C4799r4) mediaEvent);
                return;
            }
            Y9 y96 = this.f;
            if (y96 != null) {
                ((Z9) y96).a("NativeClickProcessor", "Unknown media event type, ignoring");
            }
        }
    }

    public final void b() {
        Rd rd = this.e;
        C4984xn c4984xn = rd.f6139a;
        String str = c4984xn != null ? c4984xn.f6823a : null;
        List listA = Qd.a(rd);
        Y9 y9 = this.f;
        if (y9 != null) {
            ((Z9) y9).a("NativeClickProcessor", "processVideoClickEvent: VAST clickThroughUrl=" + str + ", trackers count=" + listA.size());
        }
        a((short) 0, str, listA);
    }

    public final void a() {
        Rd rd = this.e;
        Intrinsics.checkNotNullParameter(rd, "<this>");
        Kd kd = (Kd) rd.b.f6315a.get((short) 7);
        String str = kd != null ? kd.f5984a : null;
        Y9 y9 = this.f;
        if (y9 != null) {
            ((Z9) y9).a("NativeClickProcessor", "processAdChoiceAssetClick: url=" + str + ", isNetworkUrl=" + (str != null ? Boolean.valueOf(URLUtil.isNetworkUrl(str)) : null));
        }
        if (str != null && URLUtil.isNetworkUrl(str)) {
            this.f6163a.b(str, null);
            return;
        }
        Y9 y92 = this.f;
        if (y92 != null) {
            ((Z9) y92).a("NativeClickProcessor", "AdChoice URL is null or not a network URL, skipping");
        }
    }

    public final void a(Uk uk) {
        Rd rd = this.e;
        C4984xn c4984xn = rd.f6139a;
        String str = c4984xn != null ? c4984xn.f6823a : null;
        List listA = Qd.a(rd);
        Y9 y9 = this.f;
        if (y9 != null) {
            ((Z9) y9).a("NativeClickProcessor", "processStaticClickEvent: VAST clickThroughUrl=" + str);
        }
        List list = listA;
        if (!AbstractC4515h4.a(str)) {
            Y9 y92 = this.f;
            if (y92 != null) {
                ((Z9) y92).a("NativeClickProcessor", "VAST URL is not a network URL, using static click URL");
            }
            str = uk.f6212a;
            ArrayList arrayList = uk.b;
            Y9 y93 = this.f;
            list = arrayList;
            if (y93 != null) {
                ((Z9) y93).a("NativeClickProcessor", "Static click URL=" + str + ", trackers count=" + arrayList.size());
                list = arrayList;
            }
        }
        a((short) 0, str, list);
    }

    public final void a(C4799r4 c4799r4) {
        C4984xn c4984xn = this.e.f6139a;
        String str = c4984xn != null ? c4984xn.f6823a : null;
        ArrayList arrayList = c4799r4.f6675a;
        boolean zIsEmpty = arrayList.isEmpty();
        List listA = arrayList;
        if (zIsEmpty) {
            listA = Qd.a(this.e);
        }
        Y9 y9 = this.f;
        if (y9 != null) {
            ((Z9) y9).a("NativeClickProcessor", "processCompanionClick: VAST clickThroughUrl=" + str + ", companion trackers count=" + c4799r4.f6675a.size() + ", using VAST trackers=" + c4799r4.f6675a.isEmpty());
        }
        a((short) 1, str, listA);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(short s, String str, List list) {
        List list2;
        Y9 y9 = this.f;
        if (y9 != null) {
            ((Z9) y9).a("NativeClickProcessor", "processAssetData: assetType=" + ((int) s) + ", url=" + str + ", assetTrackers count=" + list.size());
        }
        Rd rd = this.e;
        Intrinsics.checkNotNullParameter(rd, "<this>");
        ArrayList arrayListA = AbstractC4319a5.a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, rd.b.c);
        List listPlus = CollectionsKt.plus((Collection) list, (Iterable) arrayListA);
        Y9 y92 = this.f;
        if (y92 != null) {
            ((Z9) y92).a("NativeClickProcessor", "Response click trackers count=" + arrayListA.size() + ", combined trackers count=" + listPlus.size());
        }
        if (AbstractC4515h4.a(str)) {
            list2 = listPlus;
        } else {
            Y9 y93 = this.f;
            if (y93 != null) {
                ((Z9) y93).a("NativeClickProcessor", "URL is not a network URL, using main link from response");
            }
            MainLink mainLink = this.e.b.b;
            str = mainLink != null ? mainLink.getUrl() : null;
            MainLink mainLink2 = this.e.b.b;
            fallbackUrl = mainLink2 != null ? mainLink2.getFallbackUrl() : null;
            Y9 y94 = this.f;
            list2 = arrayListA;
            if (y94 != null) {
                ((Z9) y94).a("NativeClickProcessor", "Main link URL=" + str + ", fallbackUrl=" + fallbackUrl);
                list2 = arrayListA;
            }
        }
        if (str == null) {
            Y9 y95 = this.f;
            if (y95 != null) {
                ((Z9) y95).a("NativeClickProcessor", "Final URL is null, skipping click processing");
                return;
            }
            return;
        }
        Y9 y96 = this.f;
        if (y96 != null) {
            ((Z9) y96).a("NativeClickProcessor", "Handling click: finalUrl=" + str + ", fallbackUrl=" + fallbackUrl + ", firing " + list2.size() + " beacons");
        }
        this.f6163a.b(str, fallbackUrl);
        this.d.a(s, list2);
    }
}
