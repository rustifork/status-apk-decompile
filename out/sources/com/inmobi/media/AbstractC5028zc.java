package com.inmobi.media;

import android.content.ContentValues;
import io.ktor.http.ContentDisposition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC5028zc {
    public static final ContentValues a(C4779qc c4779qc) {
        Intrinsics.checkNotNullParameter(c4779qc, "<this>");
        ContentValues contentValues = new ContentValues();
        contentValues.put(ContentDisposition.Parameters.FileName, c4779qc.f6657a);
        contentValues.put("saveTimestamp", Long.valueOf(c4779qc.b));
        contentValues.put("retryCount", Integer.valueOf(c4779qc.c));
        contentValues.put("lastRetryTimestamp", Long.valueOf(c4779qc.d));
        contentValues.put("checkpoints", Integer.valueOf(c4779qc.f));
        contentValues.put("hasLoggerFinished", Integer.valueOf(c4779qc.e ? 1 : 0));
        return contentValues;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C4779qc a(ContentValues contentValues) {
        boolean z;
        Intrinsics.checkNotNullParameter(contentValues, "<this>");
        String asString = contentValues.getAsString(ContentDisposition.Parameters.FileName);
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        Long asLong = contentValues.getAsLong("saveTimestamp");
        Intrinsics.checkNotNullExpressionValue(asLong, "getAsLong(...)");
        long jLongValue = asLong.longValue();
        Integer asInteger = contentValues.getAsInteger("retryCount");
        Intrinsics.checkNotNullExpressionValue(asInteger, "getAsInteger(...)");
        int iIntValue = asInteger.intValue();
        Long asLong2 = contentValues.getAsLong("lastRetryTimestamp");
        Intrinsics.checkNotNullExpressionValue(asLong2, "getAsLong(...)");
        long jLongValue2 = asLong2.longValue();
        Integer asInteger2 = contentValues.getAsInteger("checkpoints");
        Intrinsics.checkNotNullExpressionValue(asInteger2, "getAsInteger(...)");
        int iIntValue2 = asInteger2.intValue();
        Integer asInteger3 = contentValues.getAsInteger("hasLoggerFinished");
        if (asInteger3 == null) {
            z = false;
        } else {
            z = true;
            if (asInteger3.intValue() != 1) {
            }
        }
        return new C4779qc(asString, jLongValue, iIntValue, jLongValue2, z, iIntValue2);
    }
}
