package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY;
import com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.IlO;
import com.bytedance.sdk.component.utils.Bc;
import com.bytedance.sdk.openadsdk.core.cl;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class CacheDirFactory {
    private static String IlO = null;
    public static volatile MY MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;

    public static int getCacheType() {
        return 1;
    }

    private static MY IlO() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                if (MEDIA_CACHE_DIR == null) {
                    IlO ilO = new IlO();
                    MEDIA_CACHE_DIR = ilO;
                    ilO.IlO(getRootDir());
                    MEDIA_CACHE_DIR.tV();
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File fileIlO = Bc.IlO(cl.IlO(), com.bytedance.sdk.openadsdk.multipro.MY.EO(), "tt_ad");
        if (fileIlO.isFile()) {
            fileIlO.delete();
        }
        if (!fileIlO.exists()) {
            fileIlO.mkdirs();
        }
        String absolutePath = fileIlO.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }

    public static MY getICacheDir(int i) {
        return IlO();
    }

    public static String getImageCacheDir(String str) {
        if (IlO == null) {
            IlO = getDiskCacheDirPath(str);
        }
        return IlO;
    }

    public static String getDiskCacheDirPath(String str) {
        return getRootDir() + File.separator + str;
    }
}
