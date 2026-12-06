package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W0 f6236a = new W0();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        V0 v0;
        if (continuationImpl instanceof V0) {
            v0 = (V0) continuationImpl;
            int i = v0.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                v0.c = i - Integer.MIN_VALUE;
            } else {
                v0 = new V0(this, continuationImpl);
            }
        }
        Object objCast = v0.f6218a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = v0.c;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objCast);
                String str2 = "parseAdResponseString: " + str;
                Intrinsics.checkNotNullParameter(AdResponse.class, "clazz");
                Intrinsics.checkNotNullParameter(AdResponse.class, "type");
                v0.c = 1;
                JSONObject jsonObject = new JSONObject(str);
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                Intrinsics.checkNotNullParameter(AdResponse.class, "type");
                objCast = AdResponse.class.cast(AbstractC4635lb.a(jsonObject, AdResponse.class, null, null));
                if (objCast == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCast);
            }
            AdResponse adResponse = (AdResponse) objCast;
            if (adResponse != null) {
                return adResponse;
            }
            throw new Z(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C4954wk(MapsKt.mutableMapOf(TuplesKt.to("errorCode", Boxing.boxShort((short) 2232)))));
        } catch (Exception e) {
            int i3 = !(e instanceof JSONException) ? e instanceof ClassCastException ? 2207 : 2204 : 2113;
            e.toString();
            throw new Z(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C4954wk(MapsKt.mutableMapOf(TuplesKt.to("errorCode", Boxing.boxShort((short) i3)))));
        }
    }
}
