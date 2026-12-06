package com.moloco.sdk.internal.services;

import android.content.Context;
import android.content.pm.PackageInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class l implements InterfaceC5135k {
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9034a;
    public C5134j b;

    public l(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9034a = context;
    }

    @Override // com.moloco.sdk.internal.services.InterfaceC5135k
    public C5134j invoke() {
        Object objM15024constructorimpl;
        C5134j c5134j = this.b;
        if (c5134j != null) {
            return c5134j;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Context context = this.f9034a;
            String string = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
            PackageInfo packageInfoA = m.a(this.f9034a);
            String packageName = packageInfoA.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            String versionName = packageInfoA.versionName;
            Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
            C5134j c5134j2 = new C5134j(string, packageName, versionName);
            this.b = c5134j2;
            objM15024constructorimpl = Result.m15024constructorimpl(c5134j2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = null;
        }
        C5134j c5134j3 = (C5134j) objM15024constructorimpl;
        return c5134j3 == null ? new C5134j("", "", "") : c5134j3;
    }
}
