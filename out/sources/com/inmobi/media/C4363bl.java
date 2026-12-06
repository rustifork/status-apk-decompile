package com.inmobi.media;

import com.inmobi.media.ads.nativeAd.MediaView;
import com.inmobi.media.ads.network.common.model.AdVerification;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.common.model.OmSdkInfo;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeImage;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4363bl extends X6 {
    public final Ed c;
    public final String d;
    public final NativeImage e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4363bl(Ed nativeAdUnitComponent, AbstractC4484g1 adSessionManager) {
        NativeMedia media;
        NativeMedia media2;
        super(nativeAdUnitComponent, adSessionManager);
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        Intrinsics.checkNotNullParameter(adSessionManager, "adSessionManager");
        this.c = nativeAdUnitComponent;
        JsonAssetObject assetsObject = nativeAdUnitComponent.b.getAssetsObject();
        NativeImage image = null;
        this.d = (assetsObject == null || (media2 = assetsObject.getMedia()) == null) ? null : media2.getType();
        JsonAssetObject assetsObject2 = nativeAdUnitComponent.b.getAssetsObject();
        if (assetsObject2 != null && (media = assetsObject2.getMedia()) != null) {
            image = media.getImage();
        }
        this.e = image;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0138, code lost:
    
        if (r11 == r1) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    @Override // com.inmobi.media.X6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation continuation) {
        C4335al c4335al;
        List listEmptyList;
        OmSdkInfo omsdkInfo;
        List<AdVerification> adVerifications;
        if (continuation instanceof C4335al) {
            c4335al = (C4335al) continuation;
            int i = c4335al.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4335al.c = i - Integer.MIN_VALUE;
            } else {
                c4335al = new C4335al(this, (ContinuationImpl) continuation);
            }
        }
        Object objA = c4335al.f6340a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4335al.c;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                Y9 y9A = a();
                if (y9A != null) {
                    ((Z9) y9A).a("StaticExperienceLoader", "load called - mediaType: " + this.d);
                }
                if (!Intrinsics.areEqual(this.d, "static")) {
                    Y9 y9A2 = a();
                    if (y9A2 != null) {
                        ((Z9) y9A2).b("StaticExperienceLoader", "Invalid Media Type - expected STATIC, got: " + this.d);
                    }
                    return new C4378c7();
                }
                if (this.e == null) {
                    Y9 y9A3 = a();
                    if (y9A3 != null) {
                        ((Z9) y9A3).b("StaticExperienceLoader", "Invalid Native Image - nativeImage is null");
                    }
                    return new C4321a7((short) 2361);
                }
                c4335al.c = 1;
                MetaInfo metaInfo = this.c.f5846a.b.d;
                if (metaInfo == null || (omsdkInfo = metaInfo.getOmsdkInfo()) == null || (adVerifications = omsdkInfo.getAdVerifications()) == null) {
                    listEmptyList = 0;
                } else {
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(adVerifications, 10));
                    for (AdVerification adVerification : adVerifications) {
                        listEmptyList.add(new Bg(adVerification.getVendor(), adVerification.getVerificationParams(), adVerification.getJavascriptResource()));
                    }
                }
                if (listEmptyList == 0) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                Object objA2 = a(listEmptyList, c4335al);
                if (objA2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA2 = Unit.INSTANCE;
                }
                if (objA2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
                return new C4349b7((MediaView) objA, null);
            }
            ResultKt.throwOnFailure(objA);
            C4588jl c4588jl = new C4588jl(this.e.getAssets(), new C4760pl(this.c.f5846a.b));
            C4637ld c4637ld = (C4637ld) this.c.g.getValue();
            Y9 y9A4 = a();
            if (y9A4 != null) {
                ((Z9) y9A4).a("StaticExperienceLoader", "load - loading static experience via MediaViewManager");
            }
            c4335al.c = 2;
            objA = c4637ld.a(c4588jl, c4335al);
        } catch (Exception e) {
            Y9 y9A5 = a();
            if (y9A5 != null) {
                ((Z9) y9A5).b("StaticExperienceLoader", "load - exception during media view load: " + e.getMessage());
            }
            return a(e);
        }
    }

    public final AbstractC4406d7 a(Exception exc) {
        NativeImage nativeImage = this.e;
        if (nativeImage != null && nativeImage.getRequired()) {
            Y9 y9A = a();
            if (y9A != null) {
                ((Z9) y9A).b("StaticExperienceLoader", "Static Load Failure: " + exc);
            }
            return new C4321a7((short) 2362);
        }
        return new C4378c7();
    }
}
