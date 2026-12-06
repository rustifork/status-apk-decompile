package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.common.model.OmSdkInfo;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes13.dex */
public abstract class X6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ed f6260a;
    public final AbstractC4484g1 b;

    public X6(Ed nativeAdUnitComponent, AbstractC4484g1 adSessionManager) {
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        Intrinsics.checkNotNullParameter(adSessionManager, "adSessionManager");
        this.f6260a = nativeAdUnitComponent;
        this.b = adSessionManager;
    }

    public final Y9 a() {
        return this.f6260a.f5846a.f6827a.c;
    }

    public abstract Object a(Continuation continuation);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, ContinuationImpl continuationImpl) {
        W6 w6;
        OmSdkInfo omSdkInfo;
        List list2;
        Map mapEmptyMap;
        String customReferenceData;
        if (continuationImpl instanceof W6) {
            w6 = (W6) continuationImpl;
            int i = w6.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                w6.e = i - Integer.MIN_VALUE;
            } else {
                w6 = new W6(this, continuationImpl);
            }
        }
        Object obj = w6.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = w6.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (list.isEmpty()) {
                Y9 y9A = a();
                if (y9A != null) {
                    ((Z9) y9A).a("ExperienceLoader", "OMID trackers are empty");
                }
                return Unit.INSTANCE;
            }
            MetaInfo metaInfo = this.f6260a.f5846a.b.d;
            OmSdkInfo omsdkInfo = metaInfo != null ? metaInfo.getOmsdkInfo() : null;
            boolean z = omsdkInfo != null && omsdkInfo.getOmidEnabled();
            boolean omidEnabled = this.f6260a.f5846a.b.f5902a.b.getViewability().getOmidConfig().getOmidEnabled();
            if (z && omidEnabled) {
                C4811rg c4811rg = C4811rg.f6687a;
                w6.f6242a = list;
                w6.b = omsdkInfo;
                w6.e = 1;
                Context context = AbstractC4674mk.f6581a;
                Object objWithContext = context == null ? "" : BuildersKt.withContext(Dispatchers.getIO(), new C4755pg(context, null), w6);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omSdkInfo = omsdkInfo;
                obj = objWithContext;
                list2 = list;
            } else {
                Y9 y9A2 = a();
                if (y9A2 != null) {
                    ((Z9) y9A2).a("ExperienceLoader", "OMID is not enabled");
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            omSdkInfo = w6.b;
            List list3 = w6.f6242a;
            ResultKt.throwOnFailure(obj);
            list2 = list3;
        }
        String str = (String) obj;
        String str2 = this.f6260a.f5846a.b.f5902a.f6672a.f;
        Y9 y9A3 = a();
        if (y9A3 != null) {
            ((Z9) y9A3).a("ExperienceLoader", "OM-SDK Session Initialize Called");
        }
        AbstractC4484g1 abstractC4484g1 = this.b;
        if (omSdkInfo == null || (mapEmptyMap = omSdkInfo.getMacros()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        abstractC4484g1.a(str, list2, mapEmptyMap, str2, (omSdkInfo == null || (customReferenceData = omSdkInfo.getCustomReferenceData()) == null) ? "" : customReferenceData, omSdkInfo != null && omSdkInfo.getIsolateVerificationScripts());
        return Unit.INSTANCE;
    }
}
