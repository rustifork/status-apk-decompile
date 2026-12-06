package com.inmobi.media;

import android.content.ContentValues;
import com.inmobi.adquality.models.AdQualityResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S9 f5950a;
    public WeakReference b;

    public J0(S9 databaseHelper) {
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.f5950a = databaseHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdQualityResult adQualityResult, ContinuationImpl continuationImpl) {
        I0 i0;
        B0 b0;
        if (continuationImpl instanceof I0) {
            i0 = (I0) continuationImpl;
            int i = i0.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                i0.c = i - Integer.MIN_VALUE;
            } else {
                i0 = new I0(this, continuationImpl);
            }
        }
        Object obj = i0.f5926a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = i0.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            S9 s9 = this.f5950a;
            Intrinsics.checkNotNullParameter(adQualityResult, "<this>");
            ContentValues contentValues = new ContentValues();
            contentValues.put("image_location", adQualityResult.getImageLocation());
            String sdkModelResult = adQualityResult.getSdkModelResult();
            if (sdkModelResult == null) {
                sdkModelResult = "";
            }
            contentValues.put("sdk_model_result", sdkModelResult);
            contentValues.put("beacon_url", adQualityResult.getBeaconUrl());
            contentValues.put("extras", adQualityResult.getExtras());
            i0.c = 1;
            if (s9.a("ad_quality_db", contentValues, 4, i0) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        WeakReference weakReference = this.b;
        if (weakReference != null && (b0 = (B0) weakReference.get()) != null && b0.f5775a.b.get()) {
            b0.f5775a.b.set(false);
            b0.f5775a.a();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        H0 h0;
        if (continuationImpl instanceof H0) {
            h0 = (H0) continuationImpl;
            int i = h0.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                h0.c = i - Integer.MIN_VALUE;
            } else {
                h0 = new H0(this, continuationImpl);
            }
        }
        Object objA = h0.f5904a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = h0.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.f5950a;
            h0.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, "SELECT * FROM ad_quality_db", null), h0);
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
            String asString = contentValues.getAsString("image_location");
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            String asString2 = contentValues.getAsString("sdk_model_result");
            String asString3 = contentValues.getAsString("beacon_url");
            Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
            arrayList.add(new AdQualityResult(asString, asString2, asString3, contentValues.getAsString("extras")));
        }
        return arrayList;
    }
}
