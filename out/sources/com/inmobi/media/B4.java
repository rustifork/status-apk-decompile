package com.inmobi.media;

import android.content.ContentValues;
import com.inmobi.media.core.config.models.Config;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S9 f5778a;

    public B4(S9 databaseHelper) {
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.f5778a = databaseHelper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        A4 a4;
        Config config;
        long jLongValue;
        if (continuationImpl instanceof A4) {
            a4 = (A4) continuationImpl;
            int i = a4.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                a4.c = i - Integer.MIN_VALUE;
            } else {
                a4 = new A4(this, continuationImpl);
            }
        }
        Object objA = a4.f5757a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = a4.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            S9 s9 = this.f5778a;
            a4.c = 1;
            s9.getClass();
            objA = s9.a(new O9(s9, "SELECT * FROM config_db", null), a4);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        ((List) objA).toString();
        ArrayList arrayList = new ArrayList();
        for (ContentValues contentValues : (Iterable) objA) {
            Intrinsics.checkNotNullParameter(contentValues, "<this>");
            String asString = contentValues.getAsString("config_value");
            Long asLong = contentValues.getAsLong("update_ts");
            try {
                JSONObject jsonObject = new JSONObject(asString);
                String configType = contentValues.getAsString("config_type");
                Intrinsics.checkNotNullExpressionValue(configType, "getAsString(...)");
                Intrinsics.checkNotNull(asLong);
                jLongValue = asLong.longValue();
                Intrinsics.checkNotNullParameter(configType, "configType");
                Class type = U4.a(configType);
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                Intrinsics.checkNotNullParameter(type, "type");
                config = (Config) type.cast(AbstractC4635lb.a(jsonObject, type, null, null));
            } catch (Exception unused) {
            }
            if (config != null) {
                config.setLastUpdateTimeStamp(jLongValue);
            } else {
                config = null;
            }
            String.valueOf(config);
            if (config != null) {
                arrayList.add(config);
            }
        }
        return arrayList;
    }
}
