package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: loaded from: classes9.dex */
public class lMM implements Thread.UncaughtExceptionHandler {
    public static volatile boolean IlO;
    private String EO;
    private final Thread.UncaughtExceptionHandler MY = Thread.getDefaultUncaughtExceptionHandler();

    public static lMM IlO() {
        return new lMM();
    }

    private lMM() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        MY();
    }

    private void MY() {
        Context contextIlO = com.bytedance.sdk.openadsdk.core.cl.IlO();
        if (contextIlO == null) {
            return;
        }
        try {
            File file = new File(contextIlO.getFilesDir(), "TTCache");
            file.mkdirs();
            this.EO = file.getPath();
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        IlO = true;
        com.bytedance.sdk.component.lEW.DmF.sCrashHappened = true;
        com.bytedance.sdk.component.lEW.EO.tV.EO = true;
        boolean zContains = false;
        com.bytedance.sdk.component.lEW.vCE.IlO(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            IlO(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.MY;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void IlO(Thread thread, Throwable th) {
        FileOutputStream fileOutputStream;
        Object[] objArr;
        int i;
        FileInputStream fileInputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        FileInputStream fileInputStream2 = null;
        fileInputStream = null;
        try {
            if (TextUtils.isEmpty(this.EO)) {
                MY();
            }
            if (TextUtils.isEmpty(this.EO)) {
                return;
            }
            File file = new File(this.EO, "tt_crash_count.properties");
            if (file.exists() && file.isFile() && file.canRead()) {
                Properties properties = new Properties();
                FileInputStream fileInputStream3 = new FileInputStream(file);
                try {
                    properties.load(fileInputStream3);
                    String property = properties.getProperty("crash_count", "0");
                    String property2 = properties.getProperty("crash_last_time", "0");
                    int iIntValue = Integer.valueOf(property).intValue();
                    if (System.currentTimeMillis() - Long.valueOf(property2).longValue() < 300000) {
                        i = iIntValue + 1;
                        objArr = false;
                    } else {
                        objArr = true;
                        i = 1;
                    }
                    boolean z = i >= 3;
                    int i2 = z ? 0 : i;
                    if (z) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    } else {
                        properties.setProperty("crash_count", String.valueOf(i2));
                        if (objArr != false) {
                            properties.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                        }
                        FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                        try {
                            properties.store(fileOutputStream3, "tt_crash_info");
                            fileOutputStream2 = fileOutputStream3;
                        } catch (Throwable th2) {
                            fileOutputStream = fileOutputStream3;
                            th = th2;
                            fileInputStream = fileInputStream3;
                            com.bytedance.sdk.component.utils.oeT.IlO("TTCrashHandler", "crash count error", th);
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable unused2) {
                                }
                            }
                            if (fileOutputStream == null) {
                                try {
                                    fileOutputStream.close();
                                    return;
                                } catch (Throwable unused3) {
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    if (z) {
                        EO();
                    }
                    fileOutputStream = fileOutputStream2;
                    fileInputStream2 = fileInputStream3;
                    if (fileInputStream2 != null) {
                    }
                    if (fileOutputStream == null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream2;
                }
            } else {
                Properties properties2 = new Properties();
                properties2.setProperty("crash_count", "1");
                properties2.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                fileOutputStream = new FileOutputStream(file);
                try {
                    properties2.store(fileOutputStream, "tt_crash_info");
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    if (fileOutputStream == null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused5) {
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        com.bytedance.sdk.component.utils.oeT.IlO("TTCrashHandler", "crash count error", th);
                        if (fileInputStream != null) {
                        }
                        if (fileOutputStream == null) {
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    private void EO() {
        try {
            Method methodIlO = com.bytedance.sdk.component.utils.oc.IlO("com.bytedance.sdk.openadsdk.TTC2Proxy", "a", Context.class);
            if (methodIlO != null) {
                methodIlO.invoke(null, com.bytedance.sdk.openadsdk.core.cl.IlO());
            }
        } catch (Throwable unused) {
        }
        try {
            Method methodIlO2 = com.bytedance.sdk.component.utils.oc.IlO("com.bytedance.sdk.openadsdk.TTC3Proxy", "a", Context.class);
            if (methodIlO2 != null) {
                methodIlO2.invoke(null, com.bytedance.sdk.openadsdk.core.cl.IlO());
            }
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.hp.aP().IlO();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.component.adexpress.IlO.MY.MY.MY();
        } catch (Throwable unused4) {
        }
    }
}
