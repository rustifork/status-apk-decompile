package com.inmobi.media;

import android.content.ContentValues;
import com.google.android.gms.measurement.AppMeasurement;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5026za extends E6 {
    public final S9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5026za(S9 databaseHelper) {
        super(AppMeasurement.CRASH_ORIGIN, databaseHelper);
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.c = databaseHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.inmobi.media.E6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, ContinuationImpl continuationImpl) {
        C4998ya c4998ya;
        if (continuationImpl instanceof C4998ya) {
            c4998ya = (C4998ya) continuationImpl;
            int i2 = c4998ya.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4998ya.c = i2 - Integer.MIN_VALUE;
            } else {
                c4998ya = new C4998ya(this, continuationImpl);
            }
        }
        Object objA = c4998ya.f6836a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4998ya.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.c;
            c4998ya.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, "SELECT * FROM crash ORDER BY ts ASC LIMIT " + i, null), c4998ya);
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
            String asString = contentValues.getAsString("eventId");
            String asString2 = contentValues.getAsString("eventType");
            String asString3 = contentValues.getAsString("componentType");
            String asString4 = contentValues.getAsString("payload");
            String asString5 = contentValues.getAsString(CampaignEx.JSON_KEY_ST_TS);
            Intrinsics.checkNotNullExpressionValue(asString5, "getAsString(...)");
            long j = Long.parseLong(asString5);
            Intrinsics.checkNotNull(asString);
            Intrinsics.checkNotNull(asString3);
            Intrinsics.checkNotNull(asString2);
            Ca ca = new Ca(asString, asString3, asString2, asString4);
            ca.c = j;
            Integer asInteger = contentValues.getAsInteger("id");
            Intrinsics.checkNotNullExpressionValue(asInteger, "getAsInteger(...)");
            ca.d = asInteger.intValue();
            arrayList.add(ca);
        }
        return arrayList;
    }
}
