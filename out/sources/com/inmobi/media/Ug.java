package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.AdConfig;
import com.squareup.picasso.OkHttp3Downloader;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes13.dex */
public final class Ug {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Picasso f6208a;
    public static final Mutex b = MutexKt.Mutex$default(false, 1, null);
    public static final ArrayList c = new ArrayList();
    public static final Tg d = new Tg();

    public static final Picasso a(Context context) {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        Picasso picassoBuild = new Picasso.Builder(context).downloader(new OkHttp3Downloader(new OkHttpClient.Builder().addInterceptor(new C4520h9(((long) ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getNative().getAssetConfig().getMaxImageSize()) * 1024 * ((long) 1024))).build())).build();
        Intrinsics.checkNotNullExpressionValue(picassoBuild, "build(...)");
        return picassoBuild;
    }

    public static Picasso b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (Picasso) BuildersKt__BuildersKt.runBlocking$default(null, new Qg(context, null), 1, null);
    }
}
