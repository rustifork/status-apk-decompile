package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ϯ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0548 extends AbstractC1111 implements InterfaceC0661 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public String f1386;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public String f1387;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String f1388;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public Map f1389;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f1385 = StringFog.decrypt("LBFlkvJt1H47H0ex9XLRQjE=\n", "X3QR1IcBuC0=\n");

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f1384 = StringFog.decrypt("ZphybRdY9mJkvVFqCF3KaFyOQA==\n", "D+s0GHs0pQY=\n");

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f1383 = StringFog.decrypt("QSZYFGvhF3A=\n", "JkMsVweAZAM=\n");

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f1382 = StringFog.decrypt("TfnH\n", "JJezbB2pcoo=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f1381 = StringFog.decrypt("FA8lvA==\n", "eGBL2xHK0JM=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static final String f1380 = StringFog.decrypt("sIPMsNuT\n", "1Oy50rf21Wg=\n");

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static final String f1379 = StringFog.decrypt("rrTfUls=\n", "yNiwMy9jYhc=\n");

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f1378 = StringFog.decrypt("88RNVg==\n", "kasiOtGZo24=\n");

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static final String f1377 = StringFog.decrypt("9Fga4Q==\n", "lzB7k8F11QI=\n");

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static final String f1376 = StringFog.decrypt("ONG/4w==\n", "WqjLhtKuLoo=\n");

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f1375 = StringFog.decrypt("qRWddQ==\n", "33r0EYedbR0=\n");

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static final String f1374 = StringFog.decrypt("VRxm6gE=\n", "JnQJmHXs0u8=\n");

    public AbstractC0548(String str) {
        this.f1388 = str;
    }

    /* JADX INFO: renamed from: ﻏ */
    public boolean mo10875() {
        return this instanceof C0439;
    }

    /* JADX INFO: renamed from: ﻐ */
    public boolean mo10872() {
        return this instanceof C0473;
    }

    /* JADX INFO: renamed from: ﻛ */
    public abstract String mo10749();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized String m10930() {
        if (TextUtils.isEmpty(this.f1386) || this.f1386.equals(StringFog.decrypt("ypPuy0nHyw==\n", "j92viQWCj1E=\n"))) {
            this.f1386 = mo10749();
        }
        return this.f1386;
    }

    /* JADX INFO: renamed from: ﾇ */
    public abstract HashMap mo10751();

    /* JADX INFO: renamed from: ﾒ */
    public abstract Class mo10750(String str);

    /* JADX INFO: renamed from: ﾒ */
    public String mo10756() {
        String str = this.f1387;
        return str != null ? str : m10930();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0661
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10757(C1212 c1212, String str, ArrayList arrayList, C0765 c0765, C0903 c0903) {
        InterfaceC0549 interfaceC0549 = (InterfaceC0549) this.f1389.get(str);
        try {
        } catch (Exception e) {
            AbstractC0927.m11093(this.f1388, AbstractC1169.m11281("YQ==\n", "RpOI+DBT+3Q=\n", AbstractC0701.m10990("7wo=\n", "zy1f5wxuxvc=\n", new StringBuilder().append(StringFog.decrypt("01rn/OjZMTv/RPCz/4EjMONc/P392Q==\n", "liiVk5r5RlM=\n")).append(this.f1388), str)), e, null);
        }
        if (interfaceC0549 != null) {
            return interfaceC0549.mo10748(arrayList, c0765);
        }
        new C5049c0(c1212, c0903, this.f1388, str).m11027(this.f1388);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Class] */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class m10931(String str, boolean z) {
        byte b;
        try {
            if (str.contains(StringFog.decrypt("fw==\n", "UV2a1tey8VM=\n"))) {
                String str2 = AbstractC0964.f2663;
                try {
                    str = Class.forName(str);
                    return str;
                } catch (Throwable th) {
                    if (z) {
                        AbstractC0927.m11093(AbstractC0964.f2663, StringFog.decrypt("8o+nAQFo\n", "sePGcnJIyYs=\n") + str + StringFog.decrypt("hRwQP322c/LLFg==\n", "pXJ/S13QHIc=\n"), th, null);
                    }
                    return null;
                }
            }
            switch (str.hashCode()) {
                case -1325958191:
                    b = !str.equals(f1380) ? (byte) -1 : (byte) 2;
                    break;
                case 104431:
                    if (str.equals(f1382)) {
                        b = 0;
                        break;
                    }
                    break;
                case 3029738:
                    if (str.equals(f1378)) {
                        b = 4;
                        break;
                    }
                    break;
                case 3039496:
                    if (str.equals(f1376)) {
                        b = 6;
                        break;
                    }
                    break;
                case 3052374:
                    if (str.equals(f1377)) {
                        b = 5;
                        break;
                    }
                    break;
                case 3327612:
                    if (str.equals(f1381)) {
                        b = 1;
                        break;
                    }
                    break;
                case 3625364:
                    if (str.equals(f1375)) {
                        b = 7;
                        break;
                    }
                    break;
                case 97526364:
                    if (str.equals(f1379)) {
                        b = 3;
                        break;
                    }
                    break;
                case 109413500:
                    if (str.equals(f1374)) {
                        b = 8;
                        break;
                    }
                    break;
                default:
                    break;
            }
            switch (b) {
                case 0:
                    return Integer.TYPE;
                case 1:
                    return Long.TYPE;
                case 2:
                    return Double.TYPE;
                case 3:
                    return Float.TYPE;
                case 4:
                    return Boolean.TYPE;
                case 5:
                    return Character.TYPE;
                case 6:
                    return Byte.TYPE;
                case 7:
                    return Void.TYPE;
                case 8:
                    return Short.TYPE;
                default:
                    return mo10750(str);
            }
        } catch (Throwable th2) {
            if (z) {
                AbstractC0927.m11093(this.f1388, AbstractC1169.m11281("FWEmbCNwJIZbaw==\n", "NQ9JGAMWS/M=\n", AbstractC0701.m10990("bYtJKhYo\n", "LucoWWUI7bw=\n", new StringBuilder(), str)), th2, null);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10932(InterfaceC0685 interfaceC0685, C0765 c0765, String str, Object... objArr) {
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
            arrayList.add(0, interfaceC0685);
            C1212.m11287(c0765.f2084, str, true, false, arrayList);
            C1212 c1212 = c0765.f2084;
            C0803 c0803 = new C0803(c0765, str, false, arrayList);
            c1212.getClass();
            try {
                AbstractC5073n.m10819(c0803);
            } catch (Throwable unused) {
            }
            C1212 c12122 = c0765.f2084;
            C0803 c08032 = new C0803(c0765, str, true, arrayList);
            c12122.getClass();
            try {
                AbstractC5073n.m10817(new C0641(c08032));
            } catch (Throwable unused2) {
            }
        } catch (Throwable th) {
            AbstractC0927.m11093(this.f1388, StringFog.decrypt("rewpLQP6QH/I\n", "6J5bQnHaKRE=\n") + this, th, null);
        }
    }
}
