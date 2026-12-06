package com.inmobi.media;

import android.content.ContentValues;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4937w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S9 f6787a;

    public C4937w3(S9 databaseHelper) {
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.f6787a = databaseHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, int i2, ContinuationImpl continuationImpl) {
        C4854t3 c4854t3;
        if (continuationImpl instanceof C4854t3) {
            c4854t3 = (C4854t3) continuationImpl;
            int i3 = c4854t3.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4854t3.c = i3 - Integer.MIN_VALUE;
            } else {
                c4854t3 = new C4854t3(this, continuationImpl);
            }
        }
        Object objA = c4854t3.f6721a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c4854t3.c;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            String str = "SELECT * FROM click WHERE ts < " + (System.currentTimeMillis() - ((long) i2)) + " ORDER BY ts ASC LIMIT " + i;
            S9 s9 = this.f6787a;
            c4854t3.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, str, null), c4854t3);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Iterable<ContentValues> iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (ContentValues contentValues : iterable) {
            Intrinsics.checkNotNullParameter(contentValues, "<this>");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String asString = contentValues.getAsString("track_extras");
            if (asString != null) {
                try {
                    JSONObject jSONObject = new JSONObject(asString);
                    Intrinsics.checkNotNullParameter(jSONObject, "<this>");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObject.get(next);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        linkedHashMap2.put(next, (String) obj);
                    }
                    linkedHashMap.putAll(linkedHashMap2);
                } catch (Exception unused) {
                }
            }
            Integer asInteger = contentValues.getAsInteger("id");
            Intrinsics.checkNotNullExpressionValue(asInteger, "getAsInteger(...)");
            int iIntValue = asInteger.intValue();
            String asString2 = contentValues.getAsString("url");
            Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
            Boolean asBoolean = contentValues.getAsBoolean("follow_redirect");
            Intrinsics.checkNotNullExpressionValue(asBoolean, "getAsBoolean(...)");
            boolean zBooleanValue = asBoolean.booleanValue();
            Boolean asBoolean2 = contentValues.getAsBoolean("ping_in_webview");
            Intrinsics.checkNotNullExpressionValue(asBoolean2, "getAsBoolean(...)");
            boolean zBooleanValue2 = asBoolean2.booleanValue();
            Integer asInteger2 = contentValues.getAsInteger("pending_attempts");
            Intrinsics.checkNotNullExpressionValue(asInteger2, "getAsInteger(...)");
            int iIntValue2 = asInteger2.intValue();
            Long asLong = contentValues.getAsLong(CampaignEx.JSON_KEY_ST_TS);
            Intrinsics.checkNotNullExpressionValue(asLong, "getAsLong(...)");
            long jLongValue = asLong.longValue();
            Long asLong2 = contentValues.getAsLong("created_ts");
            Intrinsics.checkNotNullExpressionValue(asLong2, "getAsLong(...)");
            arrayList.add(new C4826s3(iIntValue, asString2, linkedHashMap, zBooleanValue, zBooleanValue2, iIntValue2, jLongValue, asLong2.longValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        C4882u3 c4882u3;
        if (continuationImpl instanceof C4882u3) {
            c4882u3 = (C4882u3) continuationImpl;
            int i = c4882u3.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4882u3.c = i - Integer.MIN_VALUE;
            } else {
                c4882u3 = new C4882u3(this, continuationImpl);
            }
        }
        Object objA = c4882u3.f6744a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4882u3.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.f6787a;
            c4882u3.c = 1;
            s9.getClass();
            objA = s9.a(new J9(s9, "SELECT COUNT(*) FROM click", null), c4882u3);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        return Boxing.boxBoolean(((Number) objA).intValue() != 0);
    }
}
