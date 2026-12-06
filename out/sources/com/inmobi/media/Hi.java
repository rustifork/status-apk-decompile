package com.inmobi.media;

import android.database.sqlite.SQLiteException;
import com.inmobi.adquality.models.AdQualityResult;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Hi implements O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdQualityResult f5919a;

    public Hi(AdQualityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f5919a = result;
    }

    @Override // com.inmobi.media.O0
    public final Object a() throws InterruptedException {
        boolean z;
        try {
            z = true;
            BuildersKt__BuildersKt.runBlocking$default(null, new Gi(this, null), 1, null);
        } catch (SQLiteException unused) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
