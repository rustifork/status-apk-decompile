package io.bidmachine.media3.datasource.cache;

import io.bidmachine.media3.datasource.cache.Cache;

/* JADX INFO: loaded from: classes4.dex */
public interface CacheEvictor extends Cache.Listener {
    void onCacheInitialized();

    void onStartFile(Cache cache, String str, long j, long j2);

    boolean requiresCacheSpanTouches();
}
