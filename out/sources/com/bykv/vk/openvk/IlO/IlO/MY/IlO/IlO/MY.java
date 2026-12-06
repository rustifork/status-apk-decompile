package com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO;

import android.content.Context;
import androidx.collection.SieveCacheKt;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.ea;
import com.bytedance.sdk.component.MY.IlO.rp;
import com.bytedance.sdk.component.utils.oeT;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements EO {
    private long Cc;
    private File EO;
    private final com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO EV;
    private RandomAccessFile NV;
    private File tV;
    private volatile long IlO = SieveCacheKt.NodeMetaAndPreviousMask;
    private final Object MY = new Object();
    private volatile long vCE = -1;
    private volatile int Bc = -100;
    private volatile boolean lEW = false;
    private volatile boolean DmF = false;

    public MY(Context context, com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        this.Cc = 0L;
        this.NV = null;
        this.EV = eo;
        try {
            this.EO = com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.MY(eo.Cc(), eo.cl());
            this.tV = com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.EO(eo.Cc(), eo.cl());
            if (tV()) {
                this.NV = new RandomAccessFile(this.tV, "r");
            } else {
                this.NV = new RandomAccessFile(this.EO, "rw");
            }
            if (tV()) {
                return;
            }
            this.Cc = this.EO.length();
            IlO();
        } catch (Throwable unused) {
            new Object[]{"Error using file ", eo.zPa(), " as disc cache"};
        }
    }

    private boolean tV() {
        return this.tV.exists();
    }

    public void IlO() {
        EV.IlO ilO;
        if (com.bykv.vk.openvk.IlO.IlO.IlO.EO.tV() != null) {
            ilO = com.bykv.vk.openvk.IlO.IlO.IlO.EO.tV().MY();
        } else {
            ilO = new EV.IlO("v_cache");
        }
        ilO.IlO(this.EV.es(), TimeUnit.MILLISECONDS).MY(this.EV.xF(), TimeUnit.MILLISECONDS).EO(this.EV.AXM(), TimeUnit.MILLISECONDS);
        EV evIlO = ilO.IlO();
        new Object[]{"RANGE, bytes=", Long.valueOf(this.Cc), " file hash=", this.EV.cl()};
        evIlO.IlO(new rp.IlO().IlO(HlsMediaPlaylist.Interstitial.TIMELINE_OCCUPIES_RANGE, "bytes=" + this.Cc + "-").MY(this.EV.zPa()).IlO().IlO("videoLoadWhenPlaying").IlO(9).MY()).IlO(new com.bytedance.sdk.component.MY.IlO.EO() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.MY.1
            @Override // com.bytedance.sdk.component.MY.IlO.EO
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, IOException iOException) {
                MY.this.IlO(30000, iOException.getMessage());
            }

            @Override // com.bytedance.sdk.component.MY.IlO.EO
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, bWL bwl) throws IOException {
                ea eaVarVCE;
                boolean z;
                if (bwl == null) {
                    MY.this.IlO(30002, "response is empty");
                    return;
                }
                InputStream inputStreamEO = null;
                try {
                    try {
                        MY.this.DmF = bwl.tV();
                        if (MY.this.DmF) {
                            eaVarVCE = bwl.vCE();
                            try {
                                if (MY.this.DmF && eaVarVCE != null) {
                                    MY.this.IlO = eaVarVCE.IlO() + MY.this.Cc;
                                    inputStreamEO = eaVarVCE.EO();
                                }
                                if (inputStreamEO == null) {
                                    MY.this.IlO(30003, "input_stream is empty");
                                    if (inputStreamEO != null) {
                                        inputStreamEO.close();
                                    }
                                    if (eaVarVCE != null) {
                                        eaVarVCE.close();
                                    }
                                    if (bwl != null) {
                                        bwl.close();
                                    }
                                    if (!MY.this.DmF || MY.this.EO.length() != MY.this.IlO) {
                                        return;
                                    }
                                    MY.this.vCE();
                                }
                                byte[] bArr = new byte[8192];
                                long j = MY.this.Cc;
                                long j2 = 0;
                                loop0: while (true) {
                                    int i = 0;
                                    do {
                                        int i2 = inputStreamEO.read(bArr, i, 8192 - i);
                                        z = true;
                                        if (i2 == -1) {
                                            break loop0;
                                        }
                                        i += i2;
                                        j2 += (long) i2;
                                        if (j2 % 8192 != 0 && j2 != MY.this.IlO - MY.this.Cc) {
                                            z = false;
                                        }
                                        new Object[]{"Write segment,execAppend =", Boolean.valueOf(z), " offset=", Integer.valueOf(i), " totalLength = ", Long.valueOf(MY.this.IlO), " saveSize =", Long.valueOf(j2), " startSaved=", Long.valueOf(MY.this.Cc), " fileHash=", MY.this.EV.cl(), " url=", MY.this.EV.zPa()};
                                    } while (!z);
                                    synchronized (MY.this.MY) {
                                        com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.IlO(MY.this.NV, bArr, Long.valueOf(j).intValue(), i, MY.this.EV.cl());
                                    }
                                    j += (long) i;
                                }
                                Long lValueOf = Long.valueOf(MY.this.Cc);
                                Long lValueOf2 = Long.valueOf(MY.this.IlO);
                                Long lValueOf3 = Long.valueOf(j2);
                                if (j2 != MY.this.IlO - MY.this.Cc) {
                                    z = false;
                                }
                                new Object[]{"Write segment,Write over, startIndex =", lValueOf, " totalLength = ", lValueOf2, " saveSize = ", lValueOf3, " writeEndSegment =", Boolean.valueOf(z), " url=", MY.this.EV.zPa()};
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    MY.this.IlO(30001, th.getMessage());
                                    if (inputStreamEO != null) {
                                        inputStreamEO.close();
                                    }
                                    if (eaVarVCE != null) {
                                        eaVarVCE.close();
                                    }
                                    if (bwl != null) {
                                        bwl.close();
                                    }
                                    if (MY.this.DmF && MY.this.EO.length() == MY.this.IlO) {
                                        MY.this.vCE();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    if (inputStreamEO != null) {
                                        try {
                                            inputStreamEO.close();
                                        } catch (Throwable unused) {
                                            throw th2;
                                        }
                                    }
                                    if (eaVarVCE != null) {
                                        eaVarVCE.close();
                                    }
                                    if (bwl != null) {
                                        bwl.close();
                                    }
                                    if (MY.this.DmF && MY.this.EO.length() == MY.this.IlO) {
                                        MY.this.vCE();
                                    }
                                    throw th2;
                                }
                            }
                        } else {
                            MY.this.IlO(bwl.EO(), bwl.Cc());
                            eaVarVCE = null;
                        }
                        if (inputStreamEO != null) {
                            inputStreamEO.close();
                        }
                        if (eaVarVCE != null) {
                            eaVarVCE.close();
                        }
                        if (bwl != null) {
                            bwl.close();
                        }
                        if (!MY.this.DmF || MY.this.EO.length() != MY.this.IlO) {
                            return;
                        }
                        MY.this.vCE();
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    eaVarVCE = null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(int i, String str) {
        JSONObject jSONObjectEO;
        this.DmF = false;
        this.Bc = i;
        this.IlO = this.vCE;
        oeT.MY("CSJ_MediaDLPlay", "handleFailResponse: ", Integer.valueOf(i), ServerSentEventKt.SPACE, str);
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo = this.EV;
        if (eo == null || !eo.IlO() || (jSONObjectEO = this.EV.EO()) == null) {
            return;
        }
        try {
            jSONObjectEO.put("error_real_code", i);
            jSONObjectEO.put("error_real_msg", str);
        } catch (Throwable th) {
            oeT.IlO("CSJ_MediaDLPlay", "handleFailResponse: ", th);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.EO
    public int IlO(long j, byte[] bArr, int i, int i2) throws IOException {
        try {
            if (j == this.IlO) {
                return -1;
            }
            int i3 = 0;
            int i4 = 0;
            while (!this.lEW) {
                synchronized (this.MY) {
                    long jCc = Cc();
                    if (j < jCc) {
                        new StringBuilder("read:  read ").append(j);
                        this.NV.seek(j);
                        i4 = this.NV.read(bArr, i, i2);
                    } else {
                        new Object[]{"read: wait at ", Long.valueOf(j), "  file size = ", Long.valueOf(jCc)};
                        i3 += 33;
                        this.MY.wait(33L);
                    }
                }
                if (i4 > 0) {
                    return i4;
                }
                com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo = this.EV;
                if (eo != null && eo.IlO() && this.Bc != -100 && (!this.DmF || this.IlO == this.vCE)) {
                    throw new IOException();
                }
                if (i3 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.EO
    public void MY() {
        try {
            if (!this.lEW) {
                this.NV.close();
            }
            File file = this.EO;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.tV;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.lEW = true;
    }

    private long Cc() {
        if (tV()) {
            return this.tV.length();
        }
        return this.EO.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vCE() throws IOException {
        synchronized (this.MY) {
            if (tV()) {
                new Object[]{"complete: isCompleted ", this.EV.zPa(), this.EV.cl()};
                return;
            }
            try {
            } finally {
            }
            if (!this.EO.renameTo(this.tV)) {
                throw new IOException("Error renaming file " + this.EO + " to " + this.tV + " for completion!");
            }
            RandomAccessFile randomAccessFile = this.NV;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.NV = new RandomAccessFile(this.tV, "rw");
            new Object[]{"complete: rename ", this.EV.cl(), this.EV.zPa()};
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.EO
    public long EO() throws IOException {
        if (tV()) {
            this.IlO = this.tV.length();
        } else {
            synchronized (this.MY) {
                int i = 0;
                while (this.IlO == SieveCacheKt.NodeMetaAndPreviousMask) {
                    i += 15;
                    try {
                        this.MY.wait(5L);
                        if (i > 20000) {
                            return -1L;
                        }
                    } catch (InterruptedException unused) {
                        throw new IOException("total length InterruptException");
                    }
                }
            }
        }
        new Object[]{"totalLength= ", Long.valueOf(this.IlO)};
        return this.IlO;
    }
}
