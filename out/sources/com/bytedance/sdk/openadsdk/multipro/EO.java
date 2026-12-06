package com.bytedance.sdk.openadsdk.multipro;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.vAh;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private static boolean IlO = true;
    private static final AtomicBoolean MY = new AtomicBoolean(false);

    public static void IlO(Context context) {
        if (context != null && IlO && MY.compareAndSet(false, true)) {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    if (vAh.IlO(context)) {
                        MY(context);
                        return;
                    }
                    String strMY = vAh.MY(context);
                    try {
                        if (TextUtils.isEmpty(strMY)) {
                            strMY = context.getPackageName() + Process.myPid();
                        }
                        WebView.setDataDirectorySuffix(strMY);
                    } catch (IllegalStateException unused) {
                        IlO(strMY);
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th) {
                oeT.EO(th.getMessage(), new Object[0]);
            }
        }
    }

    public static void IlO() {
        IlO = false;
    }

    private static void IlO(String str) {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            Field field = (Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix");
            field.setAccessible(true);
            if (TextUtils.isEmpty((String) field.get(cls))) {
                field.set(cls, str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void MY(Context context) throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel channel;
        Throwable th;
        String strMY = MY();
        File file = new File(context.getDir(TextUtils.isEmpty(strMY) ? "webview" : "webview_".concat(String.valueOf(strMY)), 0).getPath(), "webview_data.lock");
        file.getAbsolutePath();
        if (file.exists()) {
            FileChannel fileChannel = null;
            FileLock fileLockTryLock = null;
            fileChannel = null;
            fileChannel = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    try {
                        channel = randomAccessFile.getChannel();
                        if (channel != null) {
                            try {
                                fileLockTryLock = channel.tryLock();
                            } catch (Exception unused) {
                                fileChannel = channel;
                                IlO(file);
                                if (fileChannel != null) {
                                    try {
                                        fileChannel.close();
                                    } catch (Throwable th2) {
                                        th2.getMessage();
                                    }
                                }
                                if (randomAccessFile == null) {
                                    return;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (channel != null) {
                                }
                                if (randomAccessFile != null) {
                                }
                            }
                        }
                        if (fileLockTryLock != null) {
                            fileLockTryLock.close();
                        } else {
                            IlO(file);
                        }
                        if (channel != null) {
                            try {
                                channel.close();
                            } catch (Throwable th4) {
                                th4.getMessage();
                            }
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    channel = fileChannel;
                    th = th;
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th6) {
                            th6.getMessage();
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                            throw th;
                        } catch (Throwable th7) {
                            th7.getMessage();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                randomAccessFile = null;
            } catch (Throwable th8) {
                th = th8;
                randomAccessFile = null;
                channel = null;
                th = th;
                if (channel != null) {
                }
                if (randomAccessFile != null) {
                }
            }
            try {
                randomAccessFile.close();
            } catch (Throwable th9) {
                th9.getMessage();
            }
        }
    }

    private static void IlO(File file) {
        IlO(file, file.exists() ? file.delete() : false);
    }

    private static void IlO(File file, boolean z) {
        if (!z || file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            oeT.EO("TTAD.TTMultiInitHelper", e.getMessage());
        }
    }

    private static String MY() {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            return (String) ((Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix")).get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }
}
