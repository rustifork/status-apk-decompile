package com.inmobi.media;

import com.inmobi.media.ads.nativeAd.MediaView;
import com.inmobi.media.ads.network.common.model.TrackingInfo;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import com.inmobi.media.ads.network.inmobiJson.model.NativeVideo;
import com.inmobi.media.ads.network.inmobiJson.model.VideoExperience;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4591jo extends X6 {
    public final Ed c;
    public final String d;
    public final NativeVideo e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4591jo(Ed nativeAdUnitComponent, AbstractC4484g1 adSessionManager) {
        super(nativeAdUnitComponent, adSessionManager);
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        Intrinsics.checkNotNullParameter(adSessionManager, "adSessionManager");
        this.c = nativeAdUnitComponent;
        JsonAssetObject assetsObject = nativeAdUnitComponent.b.getAssetsObject();
        NativeMedia media = assetsObject != null ? assetsObject.getMedia() : null;
        this.d = media != null ? media.getType() : null;
        this.e = media != null ? media.getVideo() : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021b A[RETURN] */
    @Override // com.inmobi.media.X6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation continuation) {
        C4507go c4507go;
        Cn cn;
        NativeMedia media;
        NativeVideo video;
        if (continuation instanceof C4507go) {
            c4507go = (C4507go) continuation;
            int i = c4507go.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4507go.d = i - Integer.MIN_VALUE;
            } else {
                c4507go = new C4507go(this, (ContinuationImpl) continuation);
            }
        }
        Object objA = c4507go.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4507go.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            Y9 y9A = a();
            if (y9A != null) {
                ((Z9) y9A).a("VideoExperienceLoader", "load called - mediaType: " + this.d);
            }
            if (!Intrinsics.areEqual(this.d, "video")) {
                Y9 y9A2 = a();
                if (y9A2 != null) {
                    ((Z9) y9A2).b("VideoExperienceLoader", "Invalid Media Type - expected VIDEO, got: " + this.d);
                }
                return new C4378c7();
            }
            NativeVideo nativeVideo = this.e;
            if (nativeVideo == null) {
                Y9 y9A3 = a();
                if (y9A3 != null) {
                    ((Z9) y9A3).b("VideoExperienceLoader", "Invalid Native Video - nativeVideo is null");
                }
                return new C4321a7((short) 2361);
            }
            ArrayList arrayListA = AbstractC4319a5.a("error", nativeVideo.getTrackers());
            String vastTag = this.e.getVastTag();
            c4507go.d = 1;
            objA = a(vastTag, arrayListA, c4507go);
            if (objA != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
                return objA;
            }
            cn = c4507go.f6457a;
            ResultKt.throwOnFailure(objA);
            String str = cn.f5811a;
            String str2 = cn.b;
            int iA = Vn.a(cn.e);
            ArrayList arrayList = cn.c;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!(((C4949wf) obj) instanceof Bg)) {
                    arrayList2.add(obj);
                }
            }
            C4957wn vastBeaconData = new C4957wn(str, str2, iA, arrayList2);
            String str3 = cn.e;
            ArrayList arrayList3 = cn.f;
            ArrayList arrayList4 = cn.g;
            AdConfig.VastVideoConfig vastVideo = this.c.f5846a.b.f5902a.b.getVastVideo();
            VideoExperience experience = this.e.getExperience();
            C4796r1 c4796r1 = this.c.f5846a.b.f5902a;
            C4452ep c4452ep = new C4452ep(c4796r1.f6672a.g, experience, c4796r1.b.getNative());
            Ed ed = this.c;
            Intrinsics.checkNotNullParameter(ed, "<this>");
            Intrinsics.checkNotNullParameter(vastBeaconData, "vastBeaconData");
            C4399d0 c4399d0 = ed.f5846a.f6827a.d;
            Intrinsics.checkNotNullParameter(ed, "<this>");
            JsonAssetObject assetsObject = ed.b.getAssetsObject();
            media = assetsObject == null ? assetsObject.getMedia() : null;
            if (media != null || (video = media.getVideo()) == null || (listEmptyList = video.getTrackers()) == null) {
                List<TrackingInfo> listEmptyList = CollectionsKt.emptyList();
            }
            Co co2 = new Co(str3, arrayList3, arrayList4, vastVideo, c4452ep, new Yn(vastBeaconData, c4399d0, new C4905up(listEmptyList)), new Ep(this.c.f5846a.b), new C4938w4(this.c.f5846a.b));
            c4507go.f6457a = null;
            c4507go.d = 3;
            Object objA2 = a(vastBeaconData, co2, c4507go);
            return objA2 != coroutine_suspended ? coroutine_suspended : objA2;
        }
        ResultKt.throwOnFailure(objA);
        cn = (Cn) objA;
        if (cn == null) {
            NativeVideo nativeVideo2 = this.e;
            if (!(nativeVideo2 != null ? nativeVideo2.getRequired() : false)) {
                return new C4378c7();
            }
            Y9 y9A4 = a();
            if (y9A4 != null) {
                ((Z9) y9A4).b("VideoExperienceLoader", "Vast Parse Failure - Video Required");
            }
            return new C4321a7((short) 2360);
        }
        Ed ed2 = this.c;
        String str4 = cn.d;
        ArrayList arrayList5 = cn.c;
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList5) {
            if (Intrinsics.areEqual(((C4949wf) obj2).b, CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                arrayList6.add(obj2);
            }
        }
        ed2.e = new C4984xn(str4, arrayList6);
        ArrayList arrayList7 = cn.c;
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : arrayList7) {
            if (obj3 instanceof Bg) {
                arrayList8.add(obj3);
            }
        }
        c4507go.f6457a = cn;
        c4507go.d = 2;
        if (a(arrayList8, c4507go) != coroutine_suspended) {
            String str5 = cn.f5811a;
            String str22 = cn.b;
            int iA2 = Vn.a(cn.e);
            ArrayList arrayList9 = cn.c;
            ArrayList arrayList22 = new ArrayList();
            while (r8.hasNext()) {
            }
            C4957wn vastBeaconData2 = new C4957wn(str5, str22, iA2, arrayList22);
            String str32 = cn.e;
            ArrayList arrayList32 = cn.f;
            ArrayList arrayList42 = cn.g;
            AdConfig.VastVideoConfig vastVideo2 = this.c.f5846a.b.f5902a.b.getVastVideo();
            VideoExperience experience2 = this.e.getExperience();
            C4796r1 c4796r12 = this.c.f5846a.b.f5902a;
            C4452ep c4452ep2 = new C4452ep(c4796r12.f6672a.g, experience2, c4796r12.b.getNative());
            Ed ed3 = this.c;
            Intrinsics.checkNotNullParameter(ed3, "<this>");
            Intrinsics.checkNotNullParameter(vastBeaconData2, "vastBeaconData");
            C4399d0 c4399d02 = ed3.f5846a.f6827a.d;
            Intrinsics.checkNotNullParameter(ed3, "<this>");
            JsonAssetObject assetsObject2 = ed3.b.getAssetsObject();
            if (assetsObject2 == null) {
            }
            if (media != null) {
                List<TrackingInfo> listEmptyList2 = CollectionsKt.emptyList();
                Co co22 = new Co(str32, arrayList32, arrayList42, vastVideo2, c4452ep2, new Yn(vastBeaconData2, c4399d02, new C4905up(listEmptyList2)), new Ep(this.c.f5846a.b), new C4938w4(this.c.f5846a.b));
                c4507go.f6457a = null;
                c4507go.d = 3;
                Object objA22 = a(vastBeaconData2, co22, c4507go);
                if (objA22 != coroutine_suspended) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, ArrayList arrayList, ContinuationImpl continuationImpl) {
        C4563io c4563io;
        if (continuationImpl instanceof C4563io) {
            c4563io = (C4563io) continuationImpl;
            int i = c4563io.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4563io.c = i - Integer.MIN_VALUE;
            } else {
                c4563io = new C4563io(this, continuationImpl);
            }
        }
        Object objA = c4563io.f6497a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4563io.c;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                Y9 y9A = a();
                if (y9A != null) {
                    ((Z9) y9A).a("VideoExperienceLoader", "parseVastTag - processing VAST tag with " + arrayList.size() + " error URLs");
                }
                Un un = Un.f6214a;
                C4987y c4987y = this.c.f5846a;
                c4563io.c = 1;
                objA = un.a(str, c4987y, arrayList, c4563io);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            return (Cn) objA;
        } catch (Fn e) {
            Y9 y9A2 = a();
            if (y9A2 == null) {
                return null;
            }
            ((Z9) y9A2).b("VideoExperienceLoader", "parseVastTag - VAST parse exception: " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C4957wn c4957wn, Co co2, ContinuationImpl continuationImpl) {
        C4536ho c4536ho;
        if (continuationImpl instanceof C4536ho) {
            c4536ho = (C4536ho) continuationImpl;
            int i = c4536ho.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4536ho.d = i - Integer.MIN_VALUE;
            } else {
                c4536ho = new C4536ho(this, continuationImpl);
            }
        }
        Object objA = c4536ho.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4536ho.d;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                C4637ld c4637ld = (C4637ld) this.c.g.getValue();
                Y9 y9A = a();
                if (y9A != null) {
                    ((Z9) y9A).a("VideoExperienceLoader", "onPrepareExperienceModelSuccess - loading video experience");
                }
                c4536ho.f6479a = c4957wn;
                c4536ho.d = 1;
                objA = c4637ld.a(co2, c4536ho);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4957wn = c4536ho.f6479a;
                ResultKt.throwOnFailure(objA);
            }
            return new C4349b7((MediaView) objA, c4957wn);
        } catch (Exception e) {
            Y9 y9A2 = a();
            if (y9A2 != null) {
                ((Z9) y9A2).b("VideoExperienceLoader", "onPrepareExperienceModelSuccess - exception during media load: " + e.getMessage());
            }
            return a(e, c4957wn);
        }
    }

    public final AbstractC4406d7 a(Exception exc, C4957wn c4957wn) {
        NativeVideo nativeVideo = this.e;
        if (nativeVideo != null ? nativeVideo.getRequired() : false) {
            Y9 y9A = a();
            if (y9A != null) {
                ((Z9) y9A).b("VideoExperienceLoader", "Media Load Failure: " + exc);
            }
            return new C4321a7((short) 2362);
        }
        return new C4378c7(c4957wn);
    }
}
