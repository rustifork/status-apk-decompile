package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    protected static InterfaceC0231IlO IlO = null;
    private static boolean MY = false;
    private static ArrayMap<File, IlO> hp;
    private static ArrayMap<String, File> rp;
    private int Bc;
    private Properties Cc;
    private long DmF;
    private final Object EO;
    private final File EV;
    private final File NV;
    private long lEW;
    private final Object tV;
    private volatile boolean vCE;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0231IlO {
        ExecutorService getExecutorService();

        HandlerThread getSafeHandlerThread(String str, int i);
    }

    static /* synthetic */ int Cc(IlO ilO) {
        int i = ilO.Bc;
        ilO.Bc = i + 1;
        return i;
    }

    static /* synthetic */ int DmF(IlO ilO) {
        int i = ilO.Bc;
        ilO.Bc = i - 1;
        return i;
    }

    static /* synthetic */ long vCE(IlO ilO) {
        long j = ilO.lEW;
        ilO.lEW = 1 + j;
        return j;
    }

    public static void IlO(InterfaceC0231IlO interfaceC0231IlO) {
        IlO = interfaceC0231IlO;
    }

    public static IlO IlO(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (IlO.class) {
            if (rp == null) {
                rp = new ArrayMap<>();
            }
            File file = rp.get(str);
            if (file == null) {
                file = new File(context.getFilesDir(), str);
                rp.put(str, file);
            }
            if (hp == null) {
                hp = new ArrayMap<>();
            }
            IlO ilO = hp.get(file);
            if (ilO != null) {
                return ilO;
            }
            IlO ilO2 = new IlO(file);
            hp.put(file, ilO2);
            return ilO2;
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.bytedance.sdk.component.IlO$1] */
    private IlO(File file) {
        Object obj = new Object();
        this.EO = obj;
        this.tV = new Object();
        this.Cc = new Properties();
        this.vCE = false;
        this.Bc = 0;
        this.NV = file;
        this.EV = IlO(file);
        synchronized (obj) {
            this.vCE = false;
        }
        InterfaceC0231IlO interfaceC0231IlO = IlO;
        if (interfaceC0231IlO == null || interfaceC0231IlO.getExecutorService() == null) {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.IlO.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    IlO.this.IlO();
                }
            }.start();
        } else {
            IlO.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.component.IlO.2
                @Override // java.lang.Runnable
                public void run() {
                    IlO.this.IlO();
                }
            });
        }
    }

    static File IlO(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO() {
        FileInputStream fileInputStream;
        Throwable th;
        synchronized (this.EO) {
            if (this.vCE) {
                if (MY) {
                    Log.d("TTPropHelper", "reload: already loaded, ignore");
                }
                return;
            }
            if (this.EV.exists()) {
                this.NV.delete();
                this.EV.renameTo(this.NV);
            }
            if (MY) {
                Log.d("TTPropHelper", "reload: " + this.NV.getAbsolutePath() + ", exist? " + this.NV.exists());
            }
            Properties properties = null;
            if (this.NV.exists()) {
                Properties properties2 = new Properties();
                try {
                    fileInputStream = new FileInputStream(this.NV);
                    try {
                        properties2.load(fileInputStream);
                        if (MY) {
                            Log.d("TTPropHelper", "reload: find " + properties2.size() + " ,items from " + this.NV.getAbsolutePath());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            Log.e("TTPropHelper", "reload: ", th);
                            properties = properties2;
                            synchronized (this.EO) {
                            }
                        } finally {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th3) {
                                    Log.w("TTPropHelper", th3.getMessage());
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                    fileInputStream = null;
                    th = th4;
                }
                properties = properties2;
            }
            synchronized (this.EO) {
                if (properties != null) {
                    if (!properties.isEmpty()) {
                        this.Cc = properties;
                    }
                    this.vCE = true;
                    this.EO.notifyAll();
                } else {
                    this.vCE = true;
                    this.EO.notifyAll();
                }
            }
        }
    }

    private void tV() {
        while (!this.vCE) {
            try {
                this.EO.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public String IlO(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.EO) {
            tV();
            property = this.Cc.getProperty(str, str2);
        }
        return property;
    }

    public int IlO(String str, int i) {
        int i2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.EO) {
                try {
                    try {
                        tV();
                        i2 = Integer.parseInt(this.Cc.getProperty(str, String.valueOf(i)));
                    } catch (NumberFormatException e) {
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i2;
        }
        return i;
    }

    public long IlO(String str, long j) {
        long j2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.EO) {
                try {
                    try {
                        tV();
                        j2 = Long.parseLong(this.Cc.getProperty(str, String.valueOf(j)));
                    } catch (NumberFormatException e) {
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return j2;
        }
        return j;
    }

    public float IlO(String str, float f) {
        float f2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.EO) {
                try {
                    try {
                        tV();
                        f2 = Float.parseFloat(this.Cc.getProperty(str, String.valueOf(f)));
                    } catch (NumberFormatException e) {
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return f2;
        }
        return f;
    }

    public boolean IlO(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.EO) {
                try {
                    try {
                        tV();
                        z2 = Boolean.parseBoolean(this.Cc.getProperty(str, String.valueOf(z)));
                    } catch (NumberFormatException e) {
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z2;
        }
        return z;
    }

    public boolean IlO(String str) {
        boolean zContainsKey;
        synchronized (this.EO) {
            try {
                try {
                    tV();
                    zContainsKey = this.Cc.containsKey(str);
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContainsKey;
    }

    public EO MY() {
        return new EO();
    }

    private static class MY {
        boolean Cc;
        final CountDownLatch EO;
        final long IlO;
        final Properties MY;
        volatile boolean tV;

        private MY(long j, Properties properties) {
            this.EO = new CountDownLatch(1);
            this.tV = false;
            this.Cc = false;
            this.IlO = j;
            this.MY = properties;
        }

        void IlO(boolean z, boolean z2) {
            this.Cc = z;
            this.tV = z2;
            this.EO.countDown();
        }
    }

    public class EO implements SharedPreferences.Editor {
        private final Object MY = new Object();
        private final Map<String, Object> EO = new HashMap();
        private boolean tV = false;

        public EO() {
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return IlO(str, (Set<String>) set);
        }

        public EO IlO(String str, Set<String> set) {
            synchronized (this.MY) {
                this.EO.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putInt(String str, int i) {
            synchronized (this.MY) {
                this.EO.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putLong(String str, long j) {
            synchronized (this.MY) {
                this.EO.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putFloat(String str, float f) {
            synchronized (this.MY) {
                this.EO.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putString(String str, String str2) {
            synchronized (this.MY) {
                this.EO.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putBoolean(String str, boolean z) {
            synchronized (this.MY) {
                this.EO.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO remove(String str) {
            synchronized (this.MY) {
                this.EO.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO clear() {
            synchronized (this.MY) {
                this.tV = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long jCurrentTimeMillis = IlO.MY ? System.currentTimeMillis() : 0L;
            MY MY = MY();
            IlO.this.IlO(MY, true);
            try {
                MY.EO.await();
                if (IlO.MY) {
                    Log.d("TTPropHelper", IlO.this.NV.getName() + ":" + MY.IlO + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
                return MY.tV;
            } catch (InterruptedException unused) {
                if (!IlO.MY) {
                    return false;
                }
                Log.d("TTPropHelper", IlO.this.NV.getName() + ":" + MY.IlO + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                return false;
            } catch (Throwable th) {
                if (IlO.MY) {
                    Log.d("TTPropHelper", IlO.this.NV.getName() + ":" + MY.IlO + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
                throw th;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            IlO.this.IlO(MY(), false);
        }

        private MY MY() {
            Properties properties;
            long j;
            Object obj;
            boolean z;
            synchronized (IlO.this.EO) {
                if (IlO.this.Bc > 0) {
                    Properties properties2 = new Properties();
                    properties2.putAll(IlO.this.Cc);
                    IlO.this.Cc = properties2;
                }
                properties = IlO.this.Cc;
                IlO.Cc(IlO.this);
                synchronized (this.MY) {
                    boolean z2 = false;
                    if (this.tV) {
                        if (properties.isEmpty()) {
                            z = false;
                        } else {
                            properties.clear();
                            z = true;
                        }
                        this.tV = false;
                        z2 = z;
                    }
                    for (Map.Entry<String, Object> entry : this.EO.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == this || value == null) {
                            if (properties.containsKey(key)) {
                                properties.remove(key);
                                z2 = true;
                            }
                        } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                            properties.put(key, String.valueOf(value));
                            z2 = true;
                        }
                    }
                    this.EO.clear();
                    if (z2) {
                        IlO.vCE(IlO.this);
                    }
                    j = IlO.this.lEW;
                }
            }
            return new MY(j, properties);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final MY my, final boolean z) {
        boolean z2;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.IlO.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (IlO.this.tV) {
                    try {
                        IlO.this.MY(my, z);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (IlO.this.EO) {
                    IlO.DmF(IlO.this);
                }
            }
        };
        if (z) {
            synchronized (this.EO) {
                z2 = this.Bc == 1;
            }
            if (z2) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.MY.IlO(runnable, true ^ z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0127 A[Catch: all -> 0x01a2, TryCatch #3 {all -> 0x01a2, blocks: (B:39:0x0093, B:40:0x0095, B:74:0x0123, B:76:0x0127, B:78:0x012e, B:80:0x0137, B:82:0x013f, B:84:0x014b, B:93:0x01a0, B:94:0x01a1, B:51:0x00e8, B:73:0x0122, B:54:0x00ed, B:55:0x00f3, B:72:0x011b, B:91:0x019e, B:90:0x0195), top: B:109:0x0093, inners: #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0137 A[Catch: all -> 0x01a2, TryCatch #3 {all -> 0x01a2, blocks: (B:39:0x0093, B:40:0x0095, B:74:0x0123, B:76:0x0127, B:78:0x012e, B:80:0x0137, B:82:0x013f, B:84:0x014b, B:93:0x01a0, B:94:0x01a1, B:51:0x00e8, B:73:0x0122, B:54:0x00ed, B:55:0x00f3, B:72:0x011b, B:91:0x019e, B:90:0x0195), top: B:109:0x0093, inners: #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014b A[Catch: all -> 0x01a2, TRY_LEAVE, TryCatch #3 {all -> 0x01a2, blocks: (B:39:0x0093, B:40:0x0095, B:74:0x0123, B:76:0x0127, B:78:0x012e, B:80:0x0137, B:82:0x013f, B:84:0x014b, B:93:0x01a0, B:94:0x01a1, B:51:0x00e8, B:73:0x0122, B:54:0x00ed, B:55:0x00f3, B:72:0x011b, B:91:0x019e, B:90:0x0195), top: B:109:0x0093, inners: #9, #10 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void MY(MY my, boolean z) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        Throwable th;
        long jCurrentTimeMillis3;
        String str;
        String message;
        FileOutputStream fileOutputStream;
        boolean z2;
        long jCurrentTimeMillis4 = MY ? System.currentTimeMillis() : 0L;
        boolean zExists = this.NV.exists();
        if (MY) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jCurrentTimeMillis2 = jCurrentTimeMillis;
        } else {
            jCurrentTimeMillis = 0;
            jCurrentTimeMillis2 = 0;
        }
        if (zExists) {
            if (this.DmF >= my.IlO) {
                z2 = false;
            } else if (z) {
                z2 = true;
            } else {
                synchronized (this.EO) {
                    z2 = this.lEW == my.IlO;
                }
            }
            if (!z2) {
                my.IlO(false, true);
                return;
            }
            boolean zExists2 = this.EV.exists();
            if (MY) {
                jCurrentTimeMillis2 = System.currentTimeMillis();
            }
            if (!zExists2) {
                if (!this.NV.renameTo(this.EV)) {
                    Log.e("TTPropHelper", "Couldn't rename file " + this.NV + " to backup file " + this.EV);
                    my.IlO(false, false);
                    return;
                }
            } else {
                this.NV.delete();
            }
        }
        try {
            synchronized (this.tV) {
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(this.NV);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        try {
                            jCurrentTimeMillis3 = MY ? System.currentTimeMillis() : 0L;
                        } catch (Exception e) {
                            e = e;
                            fileOutputStream2 = fileOutputStream;
                            jCurrentTimeMillis3 = 0;
                            Log.e("TTPropHelper", "saveToLocal: ", e);
                            my.IlO(false, false);
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Throwable th3) {
                                    str = "TTPropHelper";
                                    message = th3.getMessage();
                                    Log.w(str, message);
                                }
                            }
                            if (!MY) {
                            }
                            this.EV.delete();
                            if (!MY) {
                            }
                            this.DmF = my.IlO;
                            my.IlO(true, true);
                            if (MY) {
                            }
                        }
                        try {
                            my.MY.store(fileOutputStream, (String) null);
                            if (MY) {
                                Log.d("TTPropHelper", "save: " + my.MY);
                                Log.d("TTPropHelper", "saveToLocal: save to" + this.NV.getAbsolutePath() + "success");
                            }
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                str = "TTPropHelper";
                                message = th4.getMessage();
                                Log.w(str, message);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileOutputStream2 = fileOutputStream;
                            Log.e("TTPropHelper", "saveToLocal: ", e);
                            my.IlO(false, false);
                            if (fileOutputStream2 != null) {
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                                throw th;
                            } catch (Throwable th6) {
                                Log.w("TTPropHelper", th6.getMessage());
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            long jCurrentTimeMillis5 = !MY ? System.currentTimeMillis() : 0L;
            this.EV.delete();
            long jCurrentTimeMillis6 = !MY ? System.currentTimeMillis() : 0L;
            this.DmF = my.IlO;
            my.IlO(true, true);
            if (MY) {
                return;
            }
            Log.d("TTPropHelper", "write: " + (jCurrentTimeMillis - jCurrentTimeMillis4) + DomExceptionUtils.SEPARATOR + (jCurrentTimeMillis2 - jCurrentTimeMillis4) + DomExceptionUtils.SEPARATOR + (jCurrentTimeMillis3 - jCurrentTimeMillis4) + DomExceptionUtils.SEPARATOR + (jCurrentTimeMillis5 - jCurrentTimeMillis4) + DomExceptionUtils.SEPARATOR + (jCurrentTimeMillis6 - jCurrentTimeMillis4));
        } catch (Throwable th7) {
            Log.w("TTPropHelper", "writeToFile: Got exception:", th7);
            if (this.NV.exists() && !this.NV.delete()) {
                Log.e("TTPropHelper", "Couldn't clean up partially-written file " + this.NV);
            }
            my.IlO(false, false);
        }
    }
}
