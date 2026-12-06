package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class OOq {
    private static String Cc = null;
    public static boolean IlO = false;
    public static boolean MY = false;
    private static int vCE = Integer.MAX_VALUE;
    private static final CharSequence EO = "amigo";
    private static final CharSequence tV = "funtouch";
    private static final ConcurrentHashMap<String, String> Bc = new ConcurrentHashMap<>();

    public static String IlO() {
        if (!TextUtils.isEmpty(Cc)) {
            return Cc;
        }
        String strIlO = com.bytedance.sdk.openadsdk.core.DmF.IlO("sdk_local_rom_info", 604800000L);
        Cc = strIlO;
        if (TextUtils.isEmpty(strIlO)) {
            String strOeT = oeT();
            Cc = strOeT;
            com.bytedance.sdk.openadsdk.core.DmF.IlO("sdk_local_rom_info", strOeT);
        }
        return Cc;
    }

    private static String oeT() {
        if (ea()) {
            return zPa();
        }
        if (Cc()) {
            return rp();
        }
        if (MY()) {
            return cl();
        }
        if (cL()) {
            return es();
        }
        String strHp = hp();
        if (!TextUtils.isEmpty(strHp)) {
            return strHp;
        }
        if (Bc()) {
            return vCE();
        }
        if (lEW()) {
            return DmF();
        }
        if (tV()) {
            return EO();
        }
        String strNV = NV();
        return !TextUtils.isEmpty(strNV) ? strNV : Build.DISPLAY;
    }

    public static boolean MY() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static String EO() {
        return tV("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean tV() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean Cc() {
        if (!MY) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    IlO = true;
                    MY = true;
                    return true;
                }
            } catch (Exception unused) {
            }
            MY = true;
        }
        return IlO;
    }

    public static String vCE() {
        return tV("ro.vivo.os.build.display.id") + "_" + tV("ro.vivo.product.version");
    }

    public static boolean Bc() {
        String strTV = tV("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strTV) && strTV.toLowerCase().contains(tV);
    }

    public static boolean lEW() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains(EO);
    }

    public static String DmF() {
        return Build.DISPLAY + "_" + tV("ro.gn.sv.version");
    }

    public static String NV() {
        if (EV()) {
            return "eui_" + tV("ro.letv.release.version") + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static boolean EV() {
        return !TextUtils.isEmpty(tV("ro.letv.release.version"));
    }

    public static String rp() {
        if (Cc()) {
            return "miui_" + tV("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
        }
        return "";
    }

    public static String hp() {
        String strBWL = bWL();
        if (strBWL != null && strBWL.toLowerCase().contains("emotionui")) {
            return strBWL + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static String bWL() {
        return tV("ro.build.version.emui");
    }

    public static boolean ea() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static String zPa() {
        if (ea()) {
            try {
                return "smartisan_".concat(String.valueOf(tV("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String cl() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static boolean cL() {
        if (vCE == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strBc = zLG.Bc("kllk");
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(strBc)) {
                vCE = 1;
            } else {
                vCE = 0;
            }
        }
        return vCE == 1;
    }

    public static String es() {
        if (cL()) {
            return "coloros_" + tV(zLG.Bc("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
        }
        return "";
    }

    public static boolean xF() {
        try {
            if (TextUtils.isEmpty(Build.BRAND) || !Build.BRAND.toLowerCase().startsWith("huawei")) {
                if (TextUtils.isEmpty(Build.MANUFACTURER)) {
                    return false;
                }
                if (!Build.MANUFACTURER.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            str = bWL();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || xF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(4:49|3|37|4)|(2:51|5)|41|6|34|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        com.bytedance.sdk.component.utils.oeT.IlO("ToolUtils", "Exception while closing InputStream", r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String EO(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        Process processExec;
        String line = "";
        Process process = null;
        try {
            try {
                processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                } catch (IllegalThreadStateException unused) {
                    bufferedReader = null;
                }
            } catch (IllegalThreadStateException unused2) {
                bufferedReader = null;
            }
        } catch (Throwable th2) {
            bufferedReader = null;
            th = th2;
        }
        try {
            line = bufferedReader.readLine();
            processExec.exitValue();
        } catch (IllegalThreadStateException unused3) {
            process = processExec;
            try {
                process.destroy();
            } catch (Throwable unused4) {
            }
            if (bufferedReader != null) {
            }
            return line;
        } catch (Throwable th3) {
            th = th3;
            try {
                com.bytedance.sdk.component.utils.oeT.IlO("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                return line;
            } finally {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        com.bytedance.sdk.component.utils.oeT.IlO("ToolUtils", "Exception while closing InputStream", e);
                    }
                }
            }
        }
        bufferedReader.close();
        return line;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String tV(String str) {
        String str2;
        new Object[]{"getSystemPropertyTask() called with: propName = [", str, "]"};
        String str3 = Bc.get(str);
        if (str3 != null) {
            return str3;
        }
        if (!TextUtils.isEmpty("")) {
            str2 = "";
        } else {
            final com.bytedance.sdk.component.lEW.Bc bc = new com.bytedance.sdk.component.lEW.Bc(new IlO(str), 5, 2);
            mmj.MY(new com.bytedance.sdk.component.lEW.lEW("_getSystemPropertyTask") { // from class: com.bytedance.sdk.openadsdk.utils.OOq.1
                @Override // java.lang.Runnable
                public void run() {
                    bc.run();
                }
            });
            str2 = (String) bc.get(1L, TimeUnit.SECONDS);
        }
        return str2 == null ? "" : str2;
    }

    public static class IlO implements Callable<String> {
        private final String IlO;

        public IlO(String str) {
            this.IlO = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            String str = (String) OOq.Bc.get(this.IlO);
            if (str != null) {
                return str;
            }
            System.currentTimeMillis();
            String strEO = OOq.EO(this.IlO);
            System.currentTimeMillis();
            if (strEO != null) {
                OOq.Bc.put(this.IlO, strEO);
            }
            return strEO;
        }
    }
}
