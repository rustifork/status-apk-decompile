package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.AdConfig;
import io.ktor.http.ContentDisposition;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.qq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4793qq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4546i6 f6669a;
    public final C4765pq b;

    public C4793qq(final Context context, final AdConfig.WebAssetCacheConfig webAssetCacheConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webAssetCacheConfig, "webAssetCacheConfig");
        this.b = new C4765pq();
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.qq$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C4793qq.a(webAssetCacheConfig, this, context);
            }
        };
        Context context2 = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042 A[Catch: Exception -> 0x0056, TRY_LEAVE, TryCatch #0 {Exception -> 0x0056, blocks: (B:5:0x0010, B:6:0x0016, B:8:0x0024, B:10:0x003a, B:13:0x0042), top: B:22:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputStream a(String url, Y9 y9) {
        C4517h6 c4517h6B;
        Intrinsics.checkNotNullParameter(url, "url");
        C4546i6 c4546i6 = this.f6669a;
        if (c4546i6 == null) {
            if (y9 != null) {
                ((Z9) y9).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed readFromCache: " + url);
            }
            return null;
        }
        if (c4546i6 == null) {
            try {
                Intrinsics.throwUninitializedPropertyAccessException("diskLruCache");
                c4546i6 = null;
                c4517h6B = c4546i6.b(String.valueOf(url.hashCode()));
                if (c4517h6B == null && Intrinsics.areEqual(url, AbstractC4705nn.a(new InputStreamReader(c4517h6B.f6462a[0], AbstractC4705nn.b)))) {
                    return c4517h6B.f6462a[1];
                }
                if (y9 != null) {
                    ((Z9) y9).a("WebAssetLRUCacheHelper", "did not find any valid cache entry for " + url);
                }
            } catch (Exception e) {
                if (y9 != null) {
                    ((Z9) y9).a("WebAssetLRUCacheHelper", "Failed to read from cache with: " + e.getMessage() + " for " + url);
                }
            }
        } else {
            c4517h6B = c4546i6.b(String.valueOf(url.hashCode()));
            if (c4517h6B == null) {
            }
            if (y9 != null) {
            }
        }
        return null;
    }

    public final boolean a(String url, String data, Y9 y9) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        C4432e6 c4432e6A;
        OutputStreamWriter outputStreamWriter2;
        Charset charset;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.f6669a == null) {
            if (y9 != null) {
                ((Z9) y9).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed writeToCache: " + url);
            }
            return false;
        }
        try {
            String strValueOf = String.valueOf(url.hashCode());
            C4546i6 c4546i6 = this.f6669a;
            outputStreamWriter = null;
            if (c4546i6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diskLruCache");
                c4546i6 = null;
            }
            c4432e6A = c4546i6.a(strValueOf);
        } catch (Exception e) {
            if (y9 != null) {
                ((Z9) y9).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: " + e.getMessage() + " for " + url);
            }
        }
        if (c4432e6A == null) {
            if (y9 != null) {
                ((Z9) y9).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: diskLruCache.editor is null for " + url);
            }
            return false;
        }
        try {
            OutputStream outputStreamA = c4432e6A.a(0);
            charset = AbstractC4705nn.b;
            outputStreamWriter2 = new OutputStreamWriter(outputStreamA, charset);
        } catch (Throwable th) {
            th = th;
        }
        try {
            outputStreamWriter2.write(url);
            AbstractC4705nn.a(outputStreamWriter2);
            try {
                OutputStreamWriter outputStreamWriter3 = new OutputStreamWriter(c4432e6A.a(1), charset);
                try {
                    outputStreamWriter3.write(data);
                    AbstractC4705nn.a(outputStreamWriter3);
                    if (c4432e6A.c) {
                        c4432e6A.d.a(c4432e6A, false);
                        c4432e6A.d.d(c4432e6A.f6408a.f6427a);
                    } else {
                        c4432e6A.d.a(c4432e6A, true);
                    }
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter3;
                    AbstractC4705nn.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            outputStreamWriter = outputStreamWriter2;
            AbstractC4705nn.a(outputStreamWriter);
            throw th;
        }
    }

    public static final void a(AdConfig.WebAssetCacheConfig webAssetCacheConfig, C4793qq c4793qq, Context context) {
        try {
            Y5.f6284a.getClass();
            long j = Y5.c;
            if (j < webAssetCacheConfig.getMinAvailableDiskSpace()) {
                c4793qq.getClass();
                a(context, j);
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db.a(Cb.a(context, "web_asset_file_key"), "cache_enabled", false);
                return;
            }
            c4793qq.a(context, webAssetCacheConfig, j);
            ConcurrentHashMap concurrentHashMap2 = Db.b;
            Db.a(Cb.a(context, "web_asset_file_key"), "cache_enabled", true);
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
            String str = "Failed to initialize diskLruCache with: " + e.getMessage();
        }
    }

    public final void a(Context context, AdConfig.WebAssetCacheConfig webAssetCacheConfig, long j) throws IOException {
        File file = new File(context.getFilesDir(), "inmobiwebassetcache");
        Intrinsics.checkNotNullParameter(webAssetCacheConfig, "webAssetCacheConfig");
        long jMin = ((long) (j == -1 ? 0 : Math.min(webAssetCacheConfig.getCacheSize(), (int) ((j * ((long) webAssetCacheConfig.getCacheSizeToDiskSpaceMaxPercent())) / ((long) 100))))) * 1024 * ((long) 1024);
        C4765pq c4765pq = this.b;
        Pattern pattern = C4546i6.p;
        if (jMin > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else if (!file2.renameTo(file3)) {
                    throw new IOException();
                }
            }
            C4546i6 c4546i6 = new C4546i6(file, jMin, c4765pq);
            if (c4546i6.c.exists()) {
                try {
                    c4546i6.b();
                    c4546i6.a();
                    c4546i6.l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(c4546i6.c, true), AbstractC4705nn.f6603a));
                } catch (IOException e) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    c4546i6.close();
                    AbstractC4705nn.a(c4546i6.b);
                    file.mkdirs();
                    c4546i6 = new C4546i6(file, jMin, c4765pq);
                    c4546i6.c();
                }
            } else {
                file.mkdirs();
                c4546i6 = new C4546i6(file, jMin, c4765pq);
                c4546i6.c();
            }
            this.f6669a = c4546i6;
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void a(Context context, long j) {
        Pair pair = TuplesKt.to(ContentDisposition.Parameters.Size, Long.valueOf(j));
        ConcurrentHashMap concurrentHashMap = Db.b;
        Db dbA = Cb.a(context, "web_asset_file_key");
        Intrinsics.checkNotNullParameter("cache_enabled", "key");
        Map mapMutableMapOf = MapsKt.mutableMapOf(pair, TuplesKt.to("state", Boolean.valueOf(dbA.f5821a.getBoolean("cache_enabled", false))));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("LowAvailableSpaceForCache", mapMutableMapOf, EnumC4704nm.f6602a);
    }
}
