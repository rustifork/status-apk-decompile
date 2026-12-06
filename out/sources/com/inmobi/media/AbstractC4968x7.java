package com.inmobi.media;

import android.content.pm.PackageManager;
import android.os.Build;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.x7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4968x7 {
    public static long a(PackageManager pm, String packageName) {
        Object objM15024constructorimpl;
        Intrinsics.checkNotNullParameter(pm, "pm");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(Long.valueOf(pm.getPackageInfo(packageName, 0).firstInstallTime));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = 0L;
        }
        return ((Number) objM15024constructorimpl).longValue();
    }

    public static String b(PackageManager pm, String packageName) {
        Object objM15024constructorimpl;
        Intrinsics.checkNotNullParameter(pm, "pm");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(Build.VERSION.SDK_INT >= 30 ? pm.getInstallSourceInfo(packageName).getInstallingPackageName() : pm.getInstallerPackageName(packageName));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = null;
        }
        return (String) objM15024constructorimpl;
    }

    public static boolean a(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return false;
            }
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String line = bufferedReader.readLine();
                String string = line != null ? StringsKt.trim((CharSequence) line).toString() : null;
                CloseableKt.closeFinally(bufferedReader, null);
                return !Intrinsics.areEqual(string, "1");
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean a(String str, List list) {
        boolean z;
        try {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(new File(str)), Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                Iterator<String> it = TextStreamsKt.lineSequence(bufferedReader).iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    String next = it.next();
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            String str2 = (String) it2.next();
                            z = true;
                            if (StringsKt.contains((CharSequence) next, (CharSequence) (DomExceptionUtils.SEPARATOR + str2), true) || StringsKt.contains((CharSequence) next, (CharSequence) (str2 + ".so"), true)) {
                                break loop0;
                            }
                        }
                    }
                }
                CloseableKt.closeFinally(bufferedReader, null);
                return z;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(String str) {
        String next;
        boolean z;
        String strSubstringAfter$default;
        String string;
        Integer intOrNull;
        try {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(new File(str)), Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                Iterator<String> it = TextStreamsKt.lineSequence(bufferedReader).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (StringsKt.startsWith$default(next, "TracerPid:", false, 2, (Object) null)) {
                        break;
                    }
                }
                String str2 = next;
                if (str2 == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str2, ":", (String) null, 2, (Object) null)) == null || (string = StringsKt.trim((CharSequence) strSubstringAfter$default).toString()) == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) {
                    z = false;
                } else if (intOrNull.intValue() != 0) {
                    z = true;
                }
                CloseableKt.closeFinally(bufferedReader, null);
                return z;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }
}
