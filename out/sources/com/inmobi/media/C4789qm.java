package com.inmobi.media;

import android.content.ContentValues;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.qm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4789qm extends E6 {
    public final S9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4789qm(S9 databaseHelper) {
        super("telemetry", databaseHelper);
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.c = databaseHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.inmobi.media.E6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, ContinuationImpl continuationImpl) {
        C4761pm c4761pm;
        if (continuationImpl instanceof C4761pm) {
            c4761pm = (C4761pm) continuationImpl;
            int i2 = c4761pm.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4761pm.c = i2 - Integer.MIN_VALUE;
            } else {
                c4761pm = new C4761pm(this, continuationImpl);
            }
        }
        Object objA = c4761pm.f6643a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4761pm.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.c;
            c4761pm.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, "SELECT * FROM telemetry ORDER BY ts ASC LIMIT " + i, null), c4761pm);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        List<ContentValues> list = (List) objA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ContentValues contentValues : list) {
            Intrinsics.checkNotNullParameter(contentValues, "contentValues");
            String asString = contentValues.getAsString("eventType");
            String asString2 = contentValues.getAsString("payload");
            String asString3 = contentValues.getAsString("eventSource");
            String asString4 = contentValues.getAsString(CampaignEx.JSON_KEY_ST_TS);
            Intrinsics.checkNotNullExpressionValue(asString4, "getAsString(...)");
            long j = Long.parseLong(asString4);
            Intrinsics.checkNotNull(asString);
            Intrinsics.checkNotNull(asString3);
            C4817rm c4817rm = new C4817rm(asString, asString2, asString3);
            c4817rm.c = j;
            Integer asInteger = contentValues.getAsInteger("id");
            Intrinsics.checkNotNullExpressionValue(asInteger, "getAsInteger(...)");
            c4817rm.d = asInteger.intValue();
            arrayList.add(c4817rm);
        }
        return arrayList;
    }
}
