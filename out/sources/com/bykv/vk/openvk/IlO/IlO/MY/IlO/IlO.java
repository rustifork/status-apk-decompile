package com.bykv.vk.openvk.IlO.IlO.MY.IlO;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import androidx.collection.SieveCacheKt;
import com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO;
import com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.MY;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends MediaDataSource {
    public static final ConcurrentHashMap<String, IlO> IlO = new ConcurrentHashMap<>();
    private final EO Cc;
    private long EO = SieveCacheKt.NodeMetaAndPreviousMask;
    private final com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.EO MY;
    private final Context tV;

    public IlO(Context context, EO eo) {
        this.tV = context;
        this.Cc = eo;
        this.MY = new MY(context, eo);
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        int iIlO = this.MY.IlO(j, bArr, i, i2);
        new StringBuilder("readAt: position = ").append(j).append("  buffer.length =").append(bArr.length).append("  offset = ").append(i).append(" size =").append(iIlO).append("  current = ").append(Thread.currentThread());
        return iIlO;
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.EO == SieveCacheKt.NodeMetaAndPreviousMask) {
            if (this.tV == null || TextUtils.isEmpty(this.Cc.zPa())) {
                return -1L;
            }
            this.EO = this.MY.EO();
        }
        return this.EO;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        new Object[]{"close: ", this.Cc.zPa()};
        com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.EO eo = this.MY;
        if (eo != null) {
            eo.MY();
        }
        IlO.remove(this.Cc.cl());
    }

    public EO IlO() {
        return this.Cc;
    }

    public static IlO IlO(Context context, EO eo) {
        IlO ilO = new IlO(context, eo);
        IlO.put(eo.cl(), ilO);
        return ilO;
    }
}
