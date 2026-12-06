package com.bytedance.sdk.openadsdk.core.tV;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import com.bytedance.sdk.component.utils.Bc;
import com.bytedance.sdk.component.utils.Cc;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.EO.EO;
import com.bytedance.sdk.openadsdk.ea.IlO.tV;
import com.bytedance.sdk.openadsdk.multipro.MY;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private final List<String> IlO = new CopyOnWriteArrayList();
    private final EO MY = new EO(5, 5, true);
    private final ConcurrentHashMap<String, Long> EO = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.tV.IlO$IlO, reason: collision with other inner class name */
    private static class C0296IlO {
        private static final IlO IlO = new IlO();
    }

    public static IlO IlO() {
        return C0296IlO.IlO;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        List<oeT> listTV = ilO.tV();
        if (listTV == null || listTV.size() == 0) {
            return;
        }
        for (int i = 0; i < listTV.size(); i++) {
            oeT oet = listTV.get(i);
            if (oet != null) {
                IlO(oet);
            }
        }
    }

    public InputStream IlO(String str) {
        File fileMY = MY(str);
        if (fileMY == null || !IlO(fileMY)) {
            return null;
        }
        try {
            return new FileInputStream(fileMY);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.EO("MusicCacheManager", e.getMessage());
            return null;
        }
    }

    private void IlO(oeT oet) {
        oeT.IlO ilOUvo;
        String strEV;
        if (oet == null || (ilOUvo = oet.uvo()) == null || (strEV = ilOUvo.EV()) == null || !strEV.contains("music_url")) {
            return;
        }
        EO();
        String strTV = ilOUvo.tV();
        if (TextUtils.isEmpty(strTV)) {
            try {
                new JSONObject().put("result", 0);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.EO("MusicCacheManager", e.getMessage());
            }
            IlO(0, -1L, CameraAccessExceptionCompat.CAMERA_UNAVAILABLE_DO_NOT_DISTURB, "music url string is null");
            return;
        }
        File fileMY = MY(strTV);
        if (fileMY == null) {
            return;
        }
        new Object[]{"music cache file is:", fileMY.getPath()};
        if (IlO(fileMY)) {
            new Object[]{"has music cache:", Boolean.TRUE};
            IlO(2, -1L, -1, null);
        } else {
            new Object[]{"has music cache:", Boolean.FALSE};
            IlO(oet, strTV, fileMY);
        }
    }

    public File MY(String str) {
        String str2;
        String strIlO = Cc.IlO(str);
        if (strIlO == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (MY.EO()) {
            str2 = name + "/music/";
        } else {
            str2 = name + "//music/";
        }
        new Object[]{"cachePath is:", str2, ", musicCacheName is:", strIlO};
        return Bc.IlO(cl.IlO(), MY.EO(), str2, strIlO);
    }

    private boolean IlO(File file) {
        return file.exists() && file.length() != 0;
    }

    private void IlO(oeT oet, String str, File file) {
        if (EO(str)) {
            this.EO.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.Bc.MY.IlO ilOTV = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().tV();
            ilOTV.MY(str);
            ilOTV.IlO(file.getParent(), file.getName());
            ilOTV.EO(str);
            this.IlO.add(str);
            ilOTV.IlO(new com.bytedance.sdk.component.Bc.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.tV.IlO.1
                @Override // com.bytedance.sdk.component.Bc.IlO.IlO
                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, com.bytedance.sdk.component.Bc.MY my) {
                    new Object[]{"get response header:", my.EO()};
                    new Object[]{"download music response, response is:", Integer.valueOf(my.IlO())};
                    String strEO = eo.EO();
                    Long l = (Long) IlO.this.EO.get(strEO);
                    if (my.vCE() && my.Cc() != null && my.Cc().exists()) {
                        new Object[]{"download music success, ", "file is:", my.Cc()};
                        if (l != null) {
                            IlO.this.EO.remove(strEO);
                            IlO.this.IlO(1, SystemClock.elapsedRealtime() - l.longValue(), -1, null);
                        }
                        try {
                            Bc.MY(my.Cc());
                        } catch (IOException e) {
                            com.bytedance.sdk.component.utils.oeT.EO("MusicCacheManager", e.getMessage());
                        }
                    }
                    if (my.vCE() || l == null) {
                        return;
                    }
                    IlO.this.IlO(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                }

                @Override // com.bytedance.sdk.component.Bc.IlO.IlO
                public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, IOException iOException) {
                    Long l = (Long) IlO.this.EO.get(eo.EO());
                    if (l != null) {
                        IlO.this.IlO(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    private boolean EO(String str) {
        return !this.IlO.contains(str);
    }

    public void MY() {
        File fileIlO = IlO(cl.IlO(), MY.EO());
        new Object[]{"trimMusicFileCache, dir is ", fileIlO.getAbsolutePath()};
        try {
            this.MY.IlO(fileIlO);
        } catch (IOException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("MusicCacheManager", "trimFileCache fail", e);
        }
    }

    private File IlO(Context context, boolean z) {
        String str;
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (MY.EO()) {
            str = name + "/music";
        } else {
            str = name + "//music";
        }
        new Object[]{"cachePath is:", str};
        return Bc.IlO(context, z, str);
    }

    public void EO() {
        com.bytedance.sdk.openadsdk.ea.EO.IlO("music_preload_start", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.core.tV.IlO.2
            @Override // com.bytedance.sdk.openadsdk.ea.MY
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                tV tVVarIlO = tV.MY().IlO("music_preload_start");
                new Object[]{"report music_preload_start", tVVarIlO.IlO()};
                return tVVarIlO;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final int i, final long j, final int i2, final String str) {
        com.bytedance.sdk.openadsdk.ea.EO.IlO("music_preload_finish", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.core.tV.IlO.3
            @Override // com.bytedance.sdk.openadsdk.ea.MY
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i);
                long j2 = j;
                if (j2 != -1) {
                    jSONObject.put("load_duration", j2);
                }
                tV tVVarMY = tV.MY().IlO("music_preload_finish").MY(jSONObject.toString());
                if (!TextUtils.isEmpty(str)) {
                    tVVarMY.MY(i2);
                    tVVarMY.vCE(str);
                }
                new Object[]{"report music_preload_finish", tVVarMY.IlO()};
                return tVVarMY;
            }
        });
    }

    public void IlO(final boolean z) {
        com.bytedance.sdk.openadsdk.ea.EO.IlO("music_cache", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.core.tV.IlO.4
            @Override // com.bytedance.sdk.openadsdk.ea.MY
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z);
                tV tVVarMY = tV.MY().IlO("music_cache").MY(jSONObject.toString());
                new Object[]{"report music_cache", tVVarMY.IlO()};
                return tVVarMY;
            }
        });
    }
}
