package com.moloco.sdk.internal.services;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.moloco.sdk.internal.services.AbstractC5127c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.internal.services.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5129e implements InterfaceC5128d {
    public static final int b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8992a;

    public C5129e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8992a = context;
    }

    @Override // com.moloco.sdk.internal.services.InterfaceC5128d
    public AbstractC5127c a() {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(AdvertisingIdClient.getAdvertisingIdInfo(this.f8992a));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        AbstractC5127c aVar = null;
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = null;
        }
        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) objM15024constructorimpl;
        if (info != null) {
            if (info.isLimitAdTrackingEnabled()) {
                aVar = AbstractC5127c.b.b;
            } else {
                String id = info.getId();
                if (id != null) {
                    aVar = new AbstractC5127c.a(id);
                }
            }
            if (aVar != null) {
                return aVar;
            }
        }
        return AbstractC5127c.b.b;
    }
}
