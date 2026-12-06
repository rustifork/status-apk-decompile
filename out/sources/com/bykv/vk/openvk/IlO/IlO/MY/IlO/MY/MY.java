package com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY;

import android.content.Context;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.ea;
import com.bytedance.sdk.component.MY.IlO.rp;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private File Cc;
    private Context IlO;
    private com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO MY;
    private File tV;
    private volatile boolean EO = false;
    private final List<IlO.InterfaceC0202IlO> vCE = new ArrayList();
    private volatile boolean Bc = false;

    public MY(Context context, com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        this.tV = null;
        this.Cc = null;
        this.IlO = context;
        this.MY = eo;
        this.tV = com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.MY(eo.Cc(), eo.cl());
        this.Cc = com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.EO(eo.Cc(), eo.cl());
    }

    public void IlO(IlO.InterfaceC0202IlO interfaceC0202IlO) {
        if (this.Bc) {
            synchronized (IlO.InterfaceC0202IlO.class) {
                this.vCE.add(interfaceC0202IlO);
            }
            return;
        }
        this.vCE.add(interfaceC0202IlO);
        if (MY()) {
            this.MY.lEW(1);
            IlO(this.MY, 200);
            EO.IlO(this.MY);
        } else {
            this.Bc = true;
            this.MY.lEW(0);
            EO();
        }
    }

    private boolean MY() {
        if (this.Cc.exists()) {
            return true;
        }
        if (!this.MY.hp()) {
            if (this.tV.length() >= this.MY.vCE()) {
                return true;
            }
            if (this.MY.tV() > 0 && this.tV.length() >= this.MY.tV()) {
                return true;
            }
        }
        return false;
    }

    private void EO() {
        EV.IlO ilO;
        if (com.bykv.vk.openvk.IlO.IlO.IlO.EO.tV() != null) {
            ilO = com.bykv.vk.openvk.IlO.IlO.IlO.EO.tV().MY();
        } else {
            ilO = new EV.IlO("v_preload");
        }
        ilO.IlO(this.MY.es(), TimeUnit.MILLISECONDS).MY(this.MY.xF(), TimeUnit.MILLISECONDS).EO(this.MY.AXM(), TimeUnit.MILLISECONDS);
        EV evIlO = ilO.IlO();
        rp.IlO ilO2 = new rp.IlO();
        final long length = this.tV.length();
        int iVCE = this.MY.vCE();
        boolean zHp = this.MY.hp();
        int iTV = this.MY.tV();
        if (iTV > 0) {
            if (iTV >= this.MY.rp()) {
                zHp = true;
            } else {
                iVCE = iTV;
            }
        }
        ilO2.IlO("videoPreload").IlO(6);
        if (zHp) {
            ilO2.IlO(HlsMediaPlaylist.Interstitial.TIMELINE_OCCUPIES_RANGE, "bytes=" + length + "-").MY(this.MY.zPa()).IlO().MY();
        } else {
            ilO2.IlO(HlsMediaPlaylist.Interstitial.TIMELINE_OCCUPIES_RANGE, "bytes=" + length + "-" + iVCE).MY(this.MY.zPa()).IlO().MY();
        }
        evIlO.IlO(ilO2.MY()).IlO(new com.bytedance.sdk.component.MY.IlO.EO() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY.MY.1
            @Override // com.bytedance.sdk.component.MY.IlO.EO
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, IOException iOException) {
                MY my2 = MY.this;
                my2.IlO(my2.MY, 601, iOException.getMessage());
                EO.IlO(MY.this.MY);
            }

            /* JADX WARN: Removed duplicated region for block: B:65:0x016d A[Catch: all -> 0x0184, TryCatch #1 {all -> 0x0184, blocks: (B:63:0x0160, B:65:0x016d, B:66:0x0171), top: B:72:0x0160 }] */
            @Override // com.bytedance.sdk.component.MY.IlO.EO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, bWL bwl) throws IOException {
                InputStream inputStreamEO;
                RandomAccessFile randomAccessFile;
                ea eaVarVCE;
                long jIlO;
                long j = length;
                Closeable closeable = null;
                try {
                } catch (Throwable th) {
                    th = th;
                    closeable = null;
                }
                if (bwl != null) {
                    boolean zTV = bwl.tV();
                    try {
                        if (!zTV) {
                            try {
                                MY my2 = MY.this;
                                my2.IlO(my2.MY, bwl.EO(), bwl.Cc());
                                MY.this.IlO((Closeable) null);
                                MY.this.IlO((Closeable) null);
                            } catch (Throwable th2) {
                                th = th2;
                                inputStreamEO = null;
                                randomAccessFile = null;
                                MY.this.tV();
                                MY my3 = MY.this;
                                my3.IlO(my3.MY, bwl != null ? bwl.EO() : 601, th.getMessage());
                                MY.this.IlO(randomAccessFile);
                                MY.this.IlO(inputStreamEO);
                            }
                            MY.this.IlO(closeable);
                            MY.this.IlO(bwl);
                            new Object[]{"Pre finally ", MY.this.MY.zPa(), " Preload size=", Integer.valueOf(MY.this.MY.vCE())};
                            EO.IlO(MY.this.MY);
                        }
                        ea eaVarVCE2 = bwl.vCE();
                        try {
                            eaVarVCE = bwl.vCE();
                            if (!zTV || eaVarVCE == null) {
                                inputStreamEO = null;
                                jIlO = 0;
                            } else {
                                try {
                                    jIlO = length + eaVarVCE.IlO();
                                    inputStreamEO = eaVarVCE.EO();
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStreamEO = null;
                                    randomAccessFile = null;
                                    closeable = eaVarVCE;
                                    MY.this.tV();
                                    MY my32 = MY.this;
                                    my32.IlO(my32.MY, bwl != null ? bwl.EO() : 601, th.getMessage());
                                    MY.this.IlO(randomAccessFile);
                                    MY.this.IlO(inputStreamEO);
                                    MY.this.IlO(closeable);
                                    MY.this.IlO(bwl);
                                    new Object[]{"Pre finally ", MY.this.MY.zPa(), " Preload size=", Integer.valueOf(MY.this.MY.vCE())};
                                    EO.IlO(MY.this.MY);
                                }
                            }
                            if (inputStreamEO == null) {
                                try {
                                    MY my4 = MY.this;
                                    my4.IlO(my4.MY, bwl.EO(), bwl.Cc());
                                } catch (Throwable th4) {
                                    th = th4;
                                    randomAccessFile = null;
                                    closeable = eaVarVCE;
                                    MY.this.tV();
                                    MY my322 = MY.this;
                                    my322.IlO(my322.MY, bwl != null ? bwl.EO() : 601, th.getMessage());
                                    MY.this.IlO(randomAccessFile);
                                    MY.this.IlO(inputStreamEO);
                                    MY.this.IlO(closeable);
                                }
                            } else {
                                try {
                                    randomAccessFile = new RandomAccessFile(MY.this.tV, "rw");
                                    try {
                                        byte[] bArr = new byte[8192];
                                        int i = 0;
                                        long j2 = 0;
                                        while (true) {
                                            int i2 = inputStreamEO.read(bArr, i, 8192 - i);
                                            if (i2 == -1) {
                                                if (MY.this.MY.hp() && jIlO == MY.this.tV.length()) {
                                                    MY.this.Cc();
                                                }
                                                MY my5 = MY.this;
                                                my5.IlO(my5.MY, bwl.EO());
                                                closeable = randomAccessFile;
                                            } else if (MY.this.EO) {
                                                MY my6 = MY.this;
                                                my6.MY(my6.MY, bwl.EO());
                                                MY.this.IlO(randomAccessFile);
                                                break;
                                            } else {
                                                i += i2;
                                                j2 += (long) i2;
                                                if (j2 % 8192 == 0 || j2 == jIlO - length) {
                                                    com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.IlO(randomAccessFile, bArr, Long.valueOf(j).intValue(), i, MY.this.MY.cl());
                                                    j += (long) i;
                                                    i = 0;
                                                }
                                            }
                                        }
                                        MY.this.IlO(inputStreamEO);
                                        MY.this.IlO(eaVarVCE);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        closeable = eaVarVCE;
                                        MY.this.tV();
                                        MY my3222 = MY.this;
                                        my3222.IlO(my3222.MY, bwl != null ? bwl.EO() : 601, th.getMessage());
                                        MY.this.IlO(randomAccessFile);
                                        MY.this.IlO(inputStreamEO);
                                        MY.this.IlO(closeable);
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    closeable = eaVarVCE;
                                    randomAccessFile = null;
                                    MY.this.tV();
                                    MY my32222 = MY.this;
                                    my32222.IlO(my32222.MY, bwl != null ? bwl.EO() : 601, th.getMessage());
                                    MY.this.IlO(randomAccessFile);
                                    MY.this.IlO(inputStreamEO);
                                    MY.this.IlO(closeable);
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            closeable = eaVarVCE2;
                            inputStreamEO = null;
                            randomAccessFile = null;
                            MY.this.tV();
                            MY my322222 = MY.this;
                            my322222.IlO(my322222.MY, bwl != null ? bwl.EO() : 601, th.getMessage());
                            MY.this.IlO(randomAccessFile);
                            MY.this.IlO(inputStreamEO);
                            MY.this.IlO(closeable);
                            MY.this.IlO(bwl);
                            new Object[]{"Pre finally ", MY.this.MY.zPa(), " Preload size=", Integer.valueOf(MY.this.MY.vCE())};
                            EO.IlO(MY.this.MY);
                        }
                        MY.this.IlO(bwl);
                        new Object[]{"Pre finally ", MY.this.MY.zPa(), " Preload size=", Integer.valueOf(MY.this.MY.vCE())};
                        EO.IlO(MY.this.MY);
                        MY.this.tV();
                        MY my3222222 = MY.this;
                        my3222222.IlO(my3222222.MY, bwl != null ? bwl.EO() : 601, th.getMessage());
                        MY.this.IlO(randomAccessFile);
                        MY.this.IlO(inputStreamEO);
                        MY.this.IlO(closeable);
                        MY.this.IlO(bwl);
                        new Object[]{"Pre finally ", MY.this.MY.zPa(), " Preload size=", Integer.valueOf(MY.this.MY.vCE())};
                        EO.IlO(MY.this.MY);
                    } catch (Throwable th8) {
                        MY.this.IlO(randomAccessFile);
                        MY.this.IlO(inputStreamEO);
                        MY.this.IlO(closeable);
                        MY.this.IlO(bwl);
                        new Object[]{"Pre finally ", MY.this.MY.zPa(), " Preload size=", Integer.valueOf(MY.this.MY.vCE())};
                        EO.IlO(MY.this.MY);
                        throw th8;
                    }
                }
                MY my7 = MY.this;
                my7.IlO(my7.MY, 601, "Network link failed.");
                closeable = null;
                eaVarVCE = null;
                inputStreamEO = null;
                MY.this.IlO(closeable);
                MY.this.IlO(inputStreamEO);
                MY.this.IlO(eaVarVCE);
                MY.this.IlO(bwl);
                new Object[]{"Pre finally ", MY.this.MY.zPa(), " Preload size=", Integer.valueOf(MY.this.MY.vCE())};
                EO.IlO(MY.this.MY);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO IlO() {
        return this.MY;
    }

    public void IlO(boolean z) {
        this.EO = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i) {
        synchronized (IlO.InterfaceC0202IlO.class) {
            for (IlO.InterfaceC0202IlO interfaceC0202IlO : this.vCE) {
                if (interfaceC0202IlO != null) {
                    interfaceC0202IlO.IlO(eo, i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i, String str) {
        synchronized (IlO.InterfaceC0202IlO.class) {
            for (IlO.InterfaceC0202IlO interfaceC0202IlO : this.vCE) {
                if (interfaceC0202IlO != null) {
                    interfaceC0202IlO.IlO(eo, i, str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i) {
        synchronized (IlO.InterfaceC0202IlO.class) {
            for (IlO.InterfaceC0202IlO interfaceC0202IlO : this.vCE) {
                if (interfaceC0202IlO != null) {
                    interfaceC0202IlO.MY(eo, i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tV() {
        try {
            this.Cc.delete();
            this.tV.delete();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cc() {
        try {
            if (this.tV.renameTo(this.Cc)) {
            } else {
                throw new IOException("Error renaming file " + this.tV + " to " + this.Cc + " for completion!");
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
