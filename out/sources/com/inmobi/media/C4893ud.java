package com.inmobi.media;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: renamed from: com.inmobi.media.ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4893ud extends ContentObserver implements Zc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6750a;
    public final Context b;
    public int c;
    public final /* synthetic */ C4947wd d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4893ud(C4947wd c4947wd, String mJsCallbackNamespace, Context context, Handler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(mJsCallbackNamespace, "mJsCallbackNamespace");
        this.d = c4947wd;
        this.f6750a = mJsCallbackNamespace;
        this.b = context;
        this.c = -1;
    }

    @Override // com.inmobi.media.Zc
    public final void a() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return;
        }
        context.getContentResolver().unregisterContentObserver(this);
    }

    @Override // com.inmobi.media.Zc
    public final void b() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4864td(this, this.d, z, null), 3, null);
    }
}
