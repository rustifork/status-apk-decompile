package com.bytedance.sdk.openadsdk.core.settings;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.vAh;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.settings.Cc;
import com.bytedance.sdk.openadsdk.utils.mmj;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public abstract class rp implements Cc {
    private final String Bc;
    private IlO NV;
    private final ConcurrentHashMap<String, Object> EO = new ConcurrentHashMap<>();
    private final Object tV = new Object();
    private final Object Cc = new Object();
    private final CountDownLatch vCE = new CountDownLatch(1);
    private Properties lEW = new Properties();
    private volatile boolean DmF = false;

    public interface IlO {
        void IlO();

        void MY();
    }

    public rp(String str, IlO ilO) {
        this.Bc = str;
        this.NV = ilO;
        mmj.IlO(new com.bytedance.sdk.component.lEW.lEW("SetL_".concat(String.valueOf(str))) { // from class: com.bytedance.sdk.openadsdk.core.settings.rp.1
            @Override // java.lang.Runnable
            public void run() {
                rp.this.IlO(false);
            }
        });
    }

    public String IlO(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        Cc();
        return this.lEW.getProperty(str, str2);
    }

    private void Cc() {
        if (this.DmF) {
            return;
        }
        try {
            SystemClock.elapsedRealtime();
            this.vCE.await(mmj.vCE() ? 4 : 8, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            oeT.IlO("SdkSettings.Prop", "awaitLoadedLocked: ", e);
        }
    }

    public int IlO(String str, int i) {
        if (str != null && !str.isEmpty()) {
            Cc();
            try {
                return Integer.parseInt(this.lEW.getProperty(str, String.valueOf(i)));
            } catch (NumberFormatException e) {
                oeT.IlO("SdkSettings.Prop", "", e);
            }
        }
        return i;
    }

    public long IlO(String str, long j) {
        if (str != null && !str.isEmpty()) {
            Cc();
            try {
                return Long.parseLong(this.lEW.getProperty(str, String.valueOf(j)));
            } catch (NumberFormatException e) {
                oeT.IlO("SdkSettings.Prop", "", e);
            }
        }
        return j;
    }

    public float IlO(String str, float f) {
        if (str != null && !str.isEmpty()) {
            Cc();
            try {
                return Float.parseFloat(this.lEW.getProperty(str, String.valueOf(f)));
            } catch (NumberFormatException e) {
                oeT.IlO("SdkSettings.Prop", "", e);
            }
        }
        return f;
    }

    public boolean IlO(String str, boolean z) {
        if (str != null && !str.isEmpty()) {
            Cc();
            try {
                return Boolean.parseBoolean(this.lEW.getProperty(str, String.valueOf(z)));
            } catch (Exception e) {
                oeT.IlO("SdkSettings.Prop", "", e);
            }
        }
        return z;
    }

    public void IlO(boolean z) {
        IlO ilO;
        Object obj;
        FileInputStream fileInputStream;
        synchronized (this.tV) {
            if (!this.DmF || z) {
                File fileVCE = vCE();
                if (fileVCE.exists()) {
                    Properties properties = new Properties();
                    FileInputStream fileInputStream2 = null;
                    try {
                        try {
                            fileInputStream = new FileInputStream(fileVCE);
                        } catch (Throwable th) {
                            if (fileInputStream2 != null) {
                                com.bytedance.sdk.openadsdk.utils.hp.IlO(fileInputStream2);
                            }
                            this.tV.notifyAll();
                            throw th;
                        }
                    } catch (OutOfMemoryError unused) {
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        properties.load(fileInputStream);
                        new Object[]{"reload: find", Integer.valueOf(properties.size()), "items from " + fileVCE.getAbsolutePath()};
                        if (!properties.isEmpty()) {
                            this.lEW = properties;
                            this.EO.clear();
                        }
                        com.bytedance.sdk.openadsdk.utils.hp.IlO(fileInputStream);
                        obj = this.tV;
                    } catch (OutOfMemoryError unused2) {
                        fileInputStream2 = fileInputStream;
                        try {
                            com.bytedance.sdk.component.utils.Bc.EO(fileVCE);
                        } catch (Throwable th3) {
                            oeT.IlO("SdkSettings.Prop", "delete: ", th3);
                        }
                        if (fileInputStream2 != null) {
                            com.bytedance.sdk.openadsdk.utils.hp.IlO(fileInputStream2);
                        }
                        obj = this.tV;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream2 = fileInputStream;
                        oeT.IlO("SdkSettings.Prop", "reload: ", th);
                        if (fileInputStream2 != null) {
                            com.bytedance.sdk.openadsdk.utils.hp.IlO(fileInputStream2);
                        }
                        obj = this.tV;
                    }
                    obj.notifyAll();
                } else if (vAh.IlO(cl.IlO()) && "tt_sdk_settings.prop".equals(this.Bc)) {
                    try {
                        boolean z2 = false;
                        SharedPreferences sharedPreferences = cl.IlO().getSharedPreferences("tt_sdk_settings", 0);
                        if (!sharedPreferences.getAll().isEmpty()) {
                            Cc.IlO IlO2 = IlO();
                            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (key != null && !key.isEmpty() && value != null) {
                                    IlO2.IlO(key, value.toString());
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                IlO2.IlO();
                            }
                            sharedPreferences.edit().clear().commit();
                        }
                    } catch (Exception unused3) {
                    }
                }
                if (!this.DmF && (ilO = this.NV) != null) {
                    ilO.IlO();
                }
                this.DmF = true;
                this.vCE.countDown();
            }
        }
    }

    private File vCE() {
        return new File(cl.IlO().getFilesDir(), this.Bc);
    }

    public Cc.IlO IlO() {
        return new MY();
    }

    public <T> T IlO(String str, T t, Cc.MY<T> my) {
        T tMY;
        if (str != null && !str.isEmpty()) {
            if (this.EO.containsKey(str)) {
                try {
                    return (T) this.EO.get(str);
                } catch (Exception e) {
                    oeT.IlO("SdkSettings.Prop", "", e);
                    return t;
                }
            }
            Cc();
            String property = this.lEW.getProperty(str, null);
            if (property != null && my != null && (tMY = my.MY(property)) != null) {
                this.EO.put(str, tMY);
                return tMY;
            }
        }
        return t;
    }

    public boolean MY() {
        return this.DmF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public void IlO(Properties properties) {
        FileOutputStream fileOutputStream;
        synchronized (this.Cc) {
            File fileVCE = vCE();
            ?? r2 = 0;
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(fileVCE);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                properties.store(fileOutputStream, (String) null);
                String str = "success";
                new Object[]{"saveToLocal: save to", fileVCE.getAbsolutePath(), "success"};
                com.bytedance.sdk.openadsdk.utils.hp.IlO(fileOutputStream);
                r2 = str;
            } catch (Exception e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                oeT.IlO("SdkSettings.Prop", "saveToLocal: ", e);
                r2 = fileOutputStream2;
                if (fileOutputStream2 != null) {
                    com.bytedance.sdk.openadsdk.utils.hp.IlO(fileOutputStream2);
                    r2 = fileOutputStream2;
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = fileOutputStream;
                if (r2 != 0) {
                    com.bytedance.sdk.openadsdk.utils.hp.IlO(r2);
                }
                throw th;
            }
        }
        hp.NST();
    }

    public void EO() {
        File fileVCE = vCE();
        if (fileVCE.exists()) {
            fileVCE.delete();
        }
    }

    public class MY implements Cc.IlO {
        private final Map<String, Object> MY = new HashMap();
        private final Object EO = new Object();

        public MY() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.IlO
        public void IlO() {
            Object obj;
            new Object[]{"commit: ", this.MY};
            Properties properties = new Properties();
            synchronized (this.EO) {
                properties.putAll(rp.this.lEW);
                boolean z = false;
                for (Map.Entry<String, Object> entry : this.MY.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == this || value == null) {
                        if (properties.containsKey(key)) {
                            properties.remove(key);
                            z = true;
                        }
                    } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(value)) {
                        properties.put(key, String.valueOf(value));
                        z = true;
                    }
                }
                this.MY.clear();
                if (z) {
                    rp.this.IlO(properties);
                    rp.this.lEW = properties;
                    rp.this.EO.clear();
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.IlO
        public Cc.IlO IlO(String str, String str2) {
            synchronized (this.EO) {
                this.MY.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.IlO
        public Cc.IlO IlO(String str, int i) {
            synchronized (this.EO) {
                this.MY.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.IlO
        public Cc.IlO IlO(String str, long j) {
            synchronized (this.EO) {
                this.MY.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.IlO
        public Cc.IlO IlO(String str) {
            synchronized (this.EO) {
                this.MY.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.IlO
        public Cc.IlO IlO(String str, float f) {
            synchronized (this.EO) {
                this.MY.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.IlO
        public Cc.IlO IlO(String str, boolean z) {
            synchronized (this.EO) {
                this.MY.put(str, Boolean.valueOf(z));
            }
            return this;
        }
    }

    protected void tV() {
        IlO ilO = this.NV;
        if (ilO != null) {
            ilO.MY();
        }
    }
}
