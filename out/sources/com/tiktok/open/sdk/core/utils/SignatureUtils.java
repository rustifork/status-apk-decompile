package com.tiktok.open.sdk.core.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.amazon.a.a.o.b.f;
import com.google.common.base.Ascii;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SignatureUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J\f\u0010\r\u001a\u00020\u0004*\u00020\u000eH\u0002J\f\u0010\u000f\u001a\u00020\u0004*\u00020\u0010H\u0002¨\u0006\u0011"}, d2 = {"Lcom/tiktok/open/sdk/core/utils/SignatureUtils;", "", "()V", "getCallerSHA256Certificates", "", "context", "Landroid/content/Context;", "pkgName", "getSignatureList", "", "validateSign", "", "sign", "bytesToHex", "", "hashBy256", "Landroid/content/pm/Signature;", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SignatureUtils {
    public static final SignatureUtils INSTANCE = new SignatureUtils();

    private SignatureUtils() {
    }

    public final boolean validateSign(Context context, String pkgName, String sign) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(sign, "sign");
        return CollectionsKt.toSet(getSignatureList(context, pkgName)).contains(sign);
    }

    private final List<String> getSignatureList(Context context, String pkgName) {
        PackageManager packageManager = context.getPackageManager();
        int i = 0;
        if (Build.VERSION.SDK_INT >= 28) {
            SigningInfo signingInfo = packageManager.getPackageInfo(pkgName, 134217728).signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "sig.apkContentsSigners");
                Signature[] signatureArr = apkContentsSigners;
                ArrayList arrayList = new ArrayList(signatureArr.length);
                int length = signatureArr.length;
                while (i < length) {
                    arrayList.add(signatureArr[i].toCharsString());
                    i++;
                }
                return arrayList;
            }
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            Intrinsics.checkNotNullExpressionValue(signingCertificateHistory, "sig.signingCertificateHistory");
            Signature[] signatureArr2 = signingCertificateHistory;
            ArrayList arrayList2 = new ArrayList(signatureArr2.length);
            int length2 = signatureArr2.length;
            while (i < length2) {
                arrayList2.add(signatureArr2[i].toCharsString());
                i++;
            }
            return arrayList2;
        }
        Signature[] sig = packageManager.getPackageInfo(pkgName, 64).signatures;
        Intrinsics.checkNotNullExpressionValue(sig, "sig");
        ArrayList arrayList3 = new ArrayList(sig.length);
        int length3 = sig.length;
        while (i < length3) {
            arrayList3.add(sig[i].toCharsString());
            i++;
        }
        return arrayList3;
    }

    public final String getCallerSHA256Certificates(Context context, String pkgName) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        PackageManager packageManager = context.getPackageManager();
        int i = 0;
        if (Build.VERSION.SDK_INT >= 28) {
            SigningInfo signingInfo = packageManager.getPackageInfo(pkgName, 134217728).signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "sig.apkContentsSigners");
                Signature[] signatureArr = apkContentsSigners;
                ArrayList arrayList2 = new ArrayList(signatureArr.length);
                int length = signatureArr.length;
                while (i < length) {
                    Signature it = signatureArr[i];
                    SignatureUtils signatureUtils = INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    arrayList2.add(signatureUtils.hashBy256(it));
                    i++;
                }
                arrayList = arrayList2;
            } else {
                Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                Intrinsics.checkNotNullExpressionValue(signingCertificateHistory, "sig.signingCertificateHistory");
                Signature[] signatureArr2 = signingCertificateHistory;
                ArrayList arrayList3 = new ArrayList(signatureArr2.length);
                int length2 = signatureArr2.length;
                while (i < length2) {
                    Signature it2 = signatureArr2[i];
                    SignatureUtils signatureUtils2 = INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    arrayList3.add(signatureUtils2.hashBy256(it2));
                    i++;
                }
                arrayList = arrayList3;
            }
        } else {
            Signature[] sig = packageManager.getPackageInfo(pkgName, 64).signatures;
            Intrinsics.checkNotNullExpressionValue(sig, "sig");
            ArrayList arrayList4 = new ArrayList(sig.length);
            int length3 = sig.length;
            while (i < length3) {
                Signature it3 = sig[i];
                SignatureUtils signatureUtils3 = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it3, "it");
                arrayList4.add(signatureUtils3.hashBy256(it3));
                i++;
            }
            arrayList = arrayList4;
        }
        return CollectionsKt.joinToString$default(arrayList, f.f4369a, null, null, 0, null, null, 62, null);
    }

    private final String hashBy256(Signature signature) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(signature.toByteArray());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest.digest()");
        return bytesToHex(bArrDigest);
    }

    private final String bytesToHex(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int length = bArr.length - 1;
        if (length >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                byte b = bArr[i];
                int i3 = i * 2;
                cArr2[i3] = cArr[(b & 255) >>> 4];
                cArr2[i3 + 1] = cArr[b & Ascii.SI];
                if (i2 > length) {
                    break;
                }
                i = i2;
            }
        }
        return new String(cArr2);
    }
}
