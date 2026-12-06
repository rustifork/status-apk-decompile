package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import com.amazon.a.a.o.b;
import com.amazon.a.a.o.b.f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.core.fid.Constants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class lEW {
    private static final AtomicReference<Boolean> IlO = new AtomicReference<>(null);
    private static final AtomicReference<String> MY = new AtomicReference<>(null);

    public static void IlO(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (MY()) {
                com.bytedance.sdk.openadsdk.core.EO eoIlO = com.bytedance.sdk.openadsdk.core.EO.IlO(context);
                eoIlO.IlO("w_ver", Cc(context));
                eoIlO.IlO("bp", MY(context));
                eoIlO.IlO("is_fold", Bc(context) ? 1 : 0);
                eoIlO.IlO("abi", IlO());
                eoIlO.IlO("t_ver", EO(context));
                eoIlO.IlO(CampaignEx.JSON_KEY_AAB, tV(context));
            }
        } catch (Throwable unused) {
        }
    }

    public static int MY(Context context) {
        if (lEW(context)) {
            return 1;
        }
        if (DmF(context)) {
            return 2;
        }
        return NV(context) ? 3 : 4;
    }

    private static boolean lEW(Context context) {
        try {
            return Class.forName("com.unity3d.player.UnityPlayerActivity") != null;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libunity.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    private static boolean DmF(Context context) {
        try {
            return Class.forName("io.flutter.embedding.android.FlutterActivity") != null;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libflutter.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    private static boolean NV(Context context) {
        try {
            return Class.forName("com.facebook.react.ReactActivity") != null;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libreactnativejni.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static String EO(Context context) {
        try {
            return String.valueOf(context.getApplicationInfo().targetSdkVersion);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int tV(Context context) {
        try {
            return Class.forName("com.google.android.play.core.splitinstall.SplitInstallManager") != null ? 1 : 0;
        } catch (ClassNotFoundException unused) {
            return 0;
        }
    }

    public static String Cc(Context context) {
        String str;
        try {
            AtomicReference<String> atomicReference = MY;
            String str2 = atomicReference.get();
            if (str2 != null) {
                return str2;
            }
            PackageInfo packageInfoVCE = vCE(context);
            if (packageInfoVCE == null) {
                str = "";
            } else {
                str = packageInfoVCE.versionName;
            }
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, str);
            return str;
        } catch (Throwable unused) {
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.m(MY, null, "");
            return "";
        }
    }

    public static PackageInfo vCE(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return WebView.getCurrentWebViewPackage();
            }
            PackageInfo packageInfo = (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
            return packageInfo != null ? packageInfo : EV(context);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static PackageInfo EV(Context context) {
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", new Class[0]).invoke(null, new Object[0]);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Bc(Context context) {
        boolean zDmF;
        boolean z;
        byte b;
        try {
            AtomicReference<Boolean> atomicReference = IlO;
            Boolean bool = atomicReference.get();
            if (bool != null) {
                return bool.booleanValue();
            }
            String lowerCase = Build.BRAND;
            if (!TextUtils.isEmpty(lowerCase)) {
                lowerCase = lowerCase.toLowerCase();
            }
            String lowerCase2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(lowerCase2)) {
                lowerCase2 = lowerCase2.toLowerCase();
            }
            if (TextUtils.isEmpty(lowerCase) && TextUtils.isEmpty(lowerCase2)) {
                PreviewView$1$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, Boolean.FALSE);
                return false;
            }
            byte b2 = -1;
            if (TextUtils.isEmpty(lowerCase)) {
                zDmF = false;
                z = false;
            } else {
                switch (lowerCase.hashCode()) {
                    case -759499589:
                        b = !lowerCase.equals("xiaomi") ? (byte) -1 : (byte) 2;
                        break;
                    case 3418016:
                        if (lowerCase.equals("oppo")) {
                            b = 0;
                            break;
                        }
                        break;
                    case 3620012:
                        if (lowerCase.equals("vivo")) {
                            b = 1;
                            break;
                        }
                        break;
                    case 1864941562:
                        if (lowerCase.equals("samsung")) {
                            b = 3;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b == 0) {
                    zDmF = DmF();
                } else if (b == 1) {
                    zDmF = vCE();
                } else if (b == 2) {
                    zDmF = Cc();
                } else if (b != 3) {
                    zDmF = false;
                    z = true;
                } else {
                    zDmF = tV();
                }
                z = false;
            }
            if (z && !TextUtils.isEmpty(lowerCase2)) {
                switch (lowerCase2.hashCode()) {
                    case -759499589:
                        if (lowerCase2.equals("xiaomi")) {
                            b2 = 2;
                        }
                        break;
                    case 3418016:
                        if (lowerCase2.equals("oppo")) {
                            b2 = 0;
                        }
                        break;
                    case 3620012:
                        if (lowerCase2.equals("vivo")) {
                            b2 = 1;
                        }
                        break;
                    case 1864941562:
                        if (lowerCase2.equals("samsung")) {
                            b2 = 3;
                        }
                        break;
                }
                if (b2 == 0) {
                    zDmF = DmF();
                } else if (b2 == 1) {
                    zDmF = vCE();
                } else if (b2 == 2) {
                    zDmF = Cc();
                } else {
                    zDmF = b2 != 3 ? false : tV();
                }
            }
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, Boolean.valueOf(zDmF));
            return zDmF;
        } catch (Throwable unused) {
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.m(IlO, null, Boolean.FALSE);
            return false;
        }
    }

    private static boolean tV() {
        if (EV()) {
            return true;
        }
        String[] strArr = {"sm-f9000", "sm-f9160", "sm-f9260", "sm-f9360", "sm-f9460", "sm-f9560", "sm-f7000", "sm-f7070", "sm-f7110", "sm-f7210", "sm-f7310", "sm-f7410"};
        String[] strArr2 = {"winner", "f2q", "q2q", "q4q", "q5q", "q6q", "bloomq", "bloomxq", "b2q", "b4q", "b5q", "b6q"};
        try {
            String lowerCase = Build.DEVICE.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 12; i++) {
                    if (lowerCase.contains(strArr2[i])) {
                        return true;
                    }
                }
            }
            String lowerCase2 = Build.MODEL.toLowerCase();
            if (TextUtils.isEmpty(lowerCase2)) {
                return false;
            }
            for (int i2 = 0; i2 < 12; i2++) {
                if (lowerCase2.contains(strArr[i2])) {
                    return true;
                }
            }
            if (MY()) {
                String strIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("fold_config", "fold_samung", "");
                if (TextUtils.isEmpty(strIlO)) {
                    return false;
                }
                for (String str : strIlO.split(f.f4369a)) {
                    if (lowerCase2.contains(str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean Cc() {
        if (lEW()) {
            return true;
        }
        String[] strArr = {"M2011J18C", "22061218C", "2308CPXD0C", "24072PX77C", "2405CPX3DC", "2405CPX3DG"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 6; i++) {
                    if (lowerCase.contains(strArr[i])) {
                        return true;
                    }
                }
                if (MY()) {
                    String strEO = EO();
                    if (TextUtils.isEmpty(strEO)) {
                        return false;
                    }
                    for (String str : strEO.split(f.f4369a)) {
                        if (lowerCase.contains(str)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean vCE() {
        if (Bc()) {
            return true;
        }
        String[] strArr = {"V2330", "V2178A", "V2229A", "V2303A", "V2337A", "V2256A", "V2266A"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 7; i++) {
                    if (lowerCase.contains(strArr[i].toLowerCase())) {
                        return true;
                    }
                }
                if (MY()) {
                    String strEO = EO();
                    if (TextUtils.isEmpty(strEO)) {
                        return false;
                    }
                    for (String str : strEO.split(f.f4369a)) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean Bc() {
        try {
            return "foldable".equals(Class.forName("android.util.FtDeviceInfo").getMethod("getDeviceType", new Class[0]).invoke(null, new Object[0]));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("BED", "isVIVOFoldDevice return false " + th.getMessage());
            return false;
        }
    }

    private static boolean lEW() {
        try {
            return ((Integer) Class.forName(b.at).getMethod("getInt", String.class, Integer.TYPE).invoke(null, "persist.sys.muiltdisplay_type", 0)).intValue() == 2;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("BED", "isXiaomiFold return false " + th.getMessage());
            return false;
        }
    }

    private static boolean DmF() {
        if (NV()) {
            return true;
        }
        String[] strArr = {"CPH2439", "CPH2437", "CPH2499", "CPH2519", "PEUM00", "PGU110", "PGT110", "PHN110", "PHT110"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 9; i++) {
                    if (lowerCase.contains(strArr[i].toLowerCase())) {
                        return true;
                    }
                }
                if (MY()) {
                    String strEO = EO();
                    if (TextUtils.isEmpty(strEO)) {
                        return false;
                    }
                    for (String str : strEO.split(f.f4369a)) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean NV() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object objInvoke = cls.getDeclaredMethod("hasFeature", String.class).invoke(cls.getMethod(Constants.GET_INSTANCE, new Class[0]).invoke(null, new Object[0]), "oplus.hardware.type.fold");
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
        } catch (ClassNotFoundException e) {
            e = e;
            com.bytedance.sdk.component.utils.oeT.EO("BED", "get oppo fold properties error, msg: " + e.getMessage());
        } catch (IllegalAccessException e2) {
            e = e2;
            com.bytedance.sdk.component.utils.oeT.EO("BED", "get oppo fold properties error, msg: " + e.getMessage());
        } catch (NoSuchMethodException e3) {
            e = e3;
            com.bytedance.sdk.component.utils.oeT.EO("BED", "get oppo fold properties error, msg: " + e.getMessage());
        } catch (InvocationTargetException e4) {
            e = e4;
            com.bytedance.sdk.component.utils.oeT.EO("BED", "get oppo fold properties error, msg: " + e.getMessage());
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String IlO() {
        try {
            return Build.SUPPORTED_ABIS[0];
        } catch (Exception unused) {
            return "";
        }
    }

    public static void IlO(JSONObject jSONObject, Context context) {
        if (context == null) {
            return;
        }
        try {
            if (MY()) {
                com.bytedance.sdk.openadsdk.core.EO eoIlO = com.bytedance.sdk.openadsdk.core.EO.IlO(context);
                String strMY = eoIlO.MY("md", com.bytedance.sdk.openadsdk.core.DmF.MY().Bc());
                if (!TextUtils.isEmpty(strMY)) {
                    jSONObject.put("md", strMY);
                }
                int iMY = eoIlO.MY("bp", MY(context));
                if (iMY != 4) {
                    jSONObject.put("bp", iMY);
                }
                String strMY2 = eoIlO.MY("t_ver", EO(context));
                if (!TextUtils.isEmpty(strMY2)) {
                    jSONObject.put("t_ver", strMY2);
                }
                jSONObject.put("is_fold", eoIlO.MY("is_fold", Bc(context) ? 1 : 0));
                jSONObject.put(CampaignEx.JSON_KEY_AAB, eoIlO.MY(CampaignEx.JSON_KEY_AAB, tV(context)));
                String strMY3 = eoIlO.MY("w_ver", Cc(context));
                if (!TextUtils.isEmpty(strMY3)) {
                    jSONObject.put("w_ver", strMY3);
                }
                String strMY4 = eoIlO.MY("abi", IlO());
                if (TextUtils.isEmpty(strMY4)) {
                    return;
                }
                jSONObject.put("abi", strMY4);
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean EV() {
        try {
            Class<?> cls = Class.forName("com.samsung.android.feature.SemFloatingFeature");
            Object objInvoke = cls.getMethod(Constants.GET_INSTANCE, new Class[0]).invoke(null, new Object[0]);
            Method declaredMethod = cls.getDeclaredMethod("getString", String.class);
            if ("TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD"))) {
                return true;
            }
            return "TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FLIP"));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            com.bytedance.sdk.component.utils.oeT.EO("PAG_BANNER", "get ss fold device error: " + e.getMessage());
            return false;
        }
    }

    public static boolean MY() {
        return com.bytedance.sdk.openadsdk.AXM.IlO.IlO("fold_config", "enable", 0) == 1;
    }

    public static String EO() {
        return com.bytedance.sdk.openadsdk.AXM.IlO.IlO("fold_config", "fold_default", "");
    }
}
