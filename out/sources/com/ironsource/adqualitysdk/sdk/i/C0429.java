package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.ogury.sdk.Ogury;
import io.presage.Presage;
import io.presage.common.AdConfig;
import io.presage.common.PresageSdk;
import io.presage.common.network.models.RewardItem;
import io.presage.interstitial.InterstitialActivity;
import io.presage.interstitial.PresageInterstitial;
import io.presage.interstitial.PresageInterstitialCallback;
import io.presage.interstitial.optinvideo.PresageOptinVideo;
import io.presage.interstitial.optinvideo.PresageOptinVideoCallback;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ǐ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0429 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f954 = StringFog.decrypt("wMdT9A0kFTLAx27KDDUHPcTH\n", "p6InpH9BZlM=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f953 = StringFog.decrypt("VUEhiNCCs25VUDy115e6X0dIOaPflb0=\n", "JiRVwb721hw=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f952 = StringFog.decrypt("7sn2QUKTeO7LxeZrXaRw7PHO421Z\n", "nayCDjLnEYA=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f951 = StringFog.decrypt("cdkL/3cUdv1/0wvmawVg7mvCTPtsEGmyUdhR6ncCcfVs30TjRBJx9W7fUfY=\n", "GLYljwVxBZw=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f950 = StringFog.decrypt("u9iunVZ8NjaG37uUZWw2NoTfroE=\n", "8rba+CQPQl8=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f949 = StringFog.decrypt("ro7ObssT+IOghM531wLukLSViWrQF+fMsojOV9cC7pC0lYlq0Bfno6SViWjQAvI=\n", "x+HgHrl2i+I=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f948 = StringFog.decrypt("/t1bbrZQ45zf3WZpo1nQjN/dZGm2TA==\n", "q7QSAMI1ke8=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f947 = StringFog.decrypt("Gs1j8ts=\n", "VaoWgKLkM/M=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f946 = StringFog.decrypt("n/gGESW4iQ==\n", "z4pjYkTf7OU=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f945 = StringFog.decrypt("7bqX1yY72BPZow==\n", "vcjypEdcvUA=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f944 = StringFog.decrypt("AgvrcUOqF1I8DetwUbkbbzsY4g==\n", "UnmOAiLNchs=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f943 = StringFog.decrypt("hNmQhO4tbG+635CF/D5gUr3KmbTuJmVEtcie\n", "1Kv1949KCSY=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f942 = StringFog.decrypt("Hhoi5+mN3tI+HC763oPf+CE=\n", "TmhHlIjqu50=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f941 = StringFog.decrypt("d1PHKp8lW85XVcs3qCta5EhiwzWSIF/iTA==\n", "JyGiWf5CPoE=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f940 = StringFog.decrypt("OA/ea6DpjAoPBw==\n", "amqpCtKNxX4=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f939 = StringFog.decrypt("v1YSmvCaPS8=\n", "/jJR9Z78VEg=\n");

    public C0429(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        String strMo10756 = mo10756();
        if (strMo10756 != null) {
            return strMo10756.split(StringFog.decrypt("xQ==\n", "6O0YSOqhBJ8=\n"))[0];
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f954, new C0528(this));
        map.put(f953, new C0463(this));
        map.put(f952, new C0433(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2101347995:
                b = !str.equals(f939) ? (byte) -1 : Ascii.FF;
                break;
            case -1907784110:
                if (str.equals(f942)) {
                    b = 9;
                    break;
                }
                break;
            case -1704786309:
                if (str.equals(f950)) {
                    b = 1;
                    break;
                }
                break;
            case -938422005:
                if (str.equals(f945)) {
                    b = 6;
                    break;
                }
                break;
            case -610604286:
                if (str.equals(f940)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -126768170:
                if (str.equals(f951)) {
                    b = 0;
                    break;
                }
                break;
            case 76142724:
                if (str.equals(f947)) {
                    b = 4;
                    break;
                }
                break;
            case 698887547:
                if (str.equals(f944)) {
                    b = 7;
                    break;
                }
                break;
            case 1067648736:
                if (str.equals(f943)) {
                    b = 8;
                    break;
                }
                break;
            case 1346371759:
                if (str.equals(f946)) {
                    b = 5;
                    break;
                }
                break;
            case 1871097647:
                if (str.equals(f948)) {
                    b = 3;
                    break;
                }
                break;
            case 2109755994:
                if (str.equals(f949)) {
                    b = 2;
                    break;
                }
                break;
            case 2128976055:
                if (str.equals(f941)) {
                    b = 10;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return InterstitialActivity.class;
            case 2:
            case 3:
                return io.presage.interstitial.ui.InterstitialActivity.class;
            case 4:
                return Ogury.class;
            case 5:
                return Presage.class;
            case 6:
                return PresageSdk.class;
            case 7:
                return PresageInterstitial.class;
            case 8:
                return PresageInterstitialCallback.class;
            case 9:
                return PresageOptinVideo.class;
            case 10:
                return PresageOptinVideoCallback.class;
            case 11:
                return RewardItem.class;
            case 12:
                return AdConfig.class;
            default:
                return null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    public final String mo10756() {
        try {
            try {
                return (String) Class.forName(StringFog.decrypt("9DB7NUjG5Bj6OnsmVc76FvNxPCMU9fYa9TonLFTH4hH8KiEBVdb1CtAwOzFe7OU=\n", "nV9VRTqjl3k=\n")).getMethod(StringFog.decrypt("Lg==\n", "TxfLJ088F64=\n"), null).invoke(null, null);
            } catch (Exception unused) {
                return PresageSdk.getAdsSdkVersion();
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}
