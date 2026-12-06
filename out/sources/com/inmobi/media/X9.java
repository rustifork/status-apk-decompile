package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class X9 implements Yh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6263a;
    public InMobiJsonResponse b;

    public X9(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f6263a = content;
        String str = "InMobiJsonPubContent: " + content;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // com.inmobi.media.Yh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation continuation) {
        W9 w9;
        X9 x9;
        if (continuation instanceof W9) {
            w9 = (W9) continuation;
            int i = w9.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                w9.d = i - Integer.MIN_VALUE;
            } else {
                w9 = new W9(this, (ContinuationImpl) continuation);
            }
        }
        Object objCast = w9.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = w9.d;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objCast);
                String str = "[AdFlow] parseContent: " + this.f6263a;
                Intrinsics.checkNotNullParameter(InMobiJsonResponse.class, "clazz");
                Intrinsics.checkNotNullParameter(InMobiJsonResponse.class, "type");
                String str2 = this.f6263a;
                w9.f6245a = this;
                w9.d = 1;
                JSONObject jsonObject = new JSONObject(str2);
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                Intrinsics.checkNotNullParameter(InMobiJsonResponse.class, "type");
                objCast = InMobiJsonResponse.class.cast(AbstractC4635lb.a(jsonObject, InMobiJsonResponse.class, null, null));
                if (objCast == coroutine_suspended) {
                    return coroutine_suspended;
                }
                x9 = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x9 = w9.f6245a;
                ResultKt.throwOnFailure(objCast);
            }
            x9.b = (InMobiJsonResponse) objCast;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            String str3 = "[AdFlow] parseFailed with exception: " + ExceptionsKt.stackTraceToString(th);
            throw new Z(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C4954wk(MapsKt.mutableMapOf(TuplesKt.to("errorCode", Boxing.boxShort((short) (!(th instanceof JSONException) ? th instanceof ClassCastException ? 2310 : 2311 : 2309))))));
        }
    }

    @Override // com.inmobi.media.Yh
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InMobiJsonResponse b() {
        String str = "getContent: " + this.b;
        return this.b;
    }

    @Override // com.inmobi.media.Yh
    public final void a() {
        String str = "validateOrThrow: " + this.f6263a;
        if (this.b == null || this.f6263a.length() == 0) {
            throw new C4332ai(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C4954wk(MapsKt.mutableMapOf(TuplesKt.to("errorCode", (short) 3))));
        }
    }
}
