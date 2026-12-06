package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.d5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4404d5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S9 f6390a;

    public C4404d5(S9 databaseHelper) {
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.f6390a = databaseHelper;
    }

    public final Object a(int i, long j, C4600k5 c4600k5) {
        Object objA = this.f6390a.a("DELETE FROM c_data WHERE id NOT IN (SELECT id FROM (SELECT id FROM c_data WHERE timestamp > " + j + " ORDER BY timestamp DESC LIMIT " + i + ") foo);", c4600k5);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        C4347b5 c4347b5;
        if (continuationImpl instanceof C4347b5) {
            c4347b5 = (C4347b5) continuationImpl;
            int i = c4347b5.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4347b5.c = i - Integer.MIN_VALUE;
            } else {
                c4347b5 = new C4347b5(this, continuationImpl);
            }
        }
        Object objA = c4347b5.f6349a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4347b5.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.f6390a;
            c4347b5.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, "SELECT * FROM c_data", null), c4347b5);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Iterable<ContentValues> iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (ContentValues contentValues : iterable) {
            Intrinsics.checkNotNullParameter(contentValues, "<this>");
            String asString = contentValues.getAsString("e_data");
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            Long asLong = contentValues.getAsLong("timestamp");
            Intrinsics.checkNotNullExpressionValue(asLong, "getAsLong(...)");
            arrayList.add(new C4967x6(asString, asLong.longValue()));
        }
        return arrayList;
    }
}
