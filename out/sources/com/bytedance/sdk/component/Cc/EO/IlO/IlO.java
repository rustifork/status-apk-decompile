package com.bytedance.sdk.component.Cc.EO.IlO;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import androidx.media3.exoplayer.DefaultLoadControl;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class IlO implements com.bytedance.sdk.component.Cc.MY, Cloneable {
    private static volatile com.bytedance.sdk.component.Cc.MY vCE;
    private File Cc;
    private boolean EO;
    private long IlO;
    private int MY;
    private boolean tV;

    @Override // com.bytedance.sdk.component.Cc.MY
    public boolean DmF() {
        return true;
    }

    @Override // com.bytedance.sdk.component.Cc.MY
    public int EO() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.Cc.MY
    public int tV() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.Cc.MY
    public boolean vCE() {
        return false;
    }

    public IlO(int i, long j, File file) {
        this(i, j, i != 0, j != 0, file);
    }

    public IlO(int i, long j, boolean z, boolean z2, File file) {
        this.IlO = j;
        this.MY = i;
        this.EO = z;
        this.tV = z2;
        this.Cc = file;
    }

    @Override // com.bytedance.sdk.component.Cc.MY
    public long IlO() {
        return this.IlO;
    }

    @Override // com.bytedance.sdk.component.Cc.MY
    public int MY() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.Cc.MY
    public boolean Cc() {
        return this.EO;
    }

    @Override // com.bytedance.sdk.component.Cc.MY
    public boolean Bc() {
        return this.tV;
    }

    @Override // com.bytedance.sdk.component.Cc.MY
    public File lEW() {
        return this.Cc;
    }

    public static void IlO(Context context, com.bytedance.sdk.component.Cc.MY my) {
        if (my != null) {
            vCE = my;
        } else {
            vCE = IlO(new File(context.getCacheDir(), "image"));
        }
    }

    public static com.bytedance.sdk.component.Cc.MY IlO(File file) {
        int iMin;
        long jMin;
        file.mkdirs();
        if (vCE == null) {
            iMin = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            jMin = Math.min(EV() / 16, 41943040L);
        } else {
            iMin = Math.min(vCE.MY() / 2, 31457280);
            jMin = Math.min(vCE.IlO() / 2, 41943040L);
        }
        return new IlO(Math.max(iMin, DefaultLoadControl.DEFAULT_IMAGE_BUFFER_SIZE), Math.max(jMin, ServiceProvider.HTTP_CACHE_DISK_SIZE), file);
    }

    public static com.bytedance.sdk.component.Cc.MY NV() {
        return vCE;
    }

    private static long EV() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }
}
