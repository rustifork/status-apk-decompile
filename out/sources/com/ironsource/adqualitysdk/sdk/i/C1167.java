package com.ironsource.adqualitysdk.sdk.i;

import android.util.Pair;
import com.ironsource.adqualitysdk.sdk.StringFog;
import io.bidmachine.displays.NativePlacementBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ー, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1167 {

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f3435;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f3436;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static final String f3437;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f3438;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static final String f3439;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static final String f3440;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f3441;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static final String f3442;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static final String f3443;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f3444;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f3445;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f3446;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f3447;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final HashMap f3448;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final HashMap f3449;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public int f3452 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public int f3451 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public byte f3450 = 0;

    static {
        StringFog.decrypt("dxcrBkK1\n", "J3ZZdSfHYiQ=\n");
        f3447 = StringFog.decrypt("09g=\n", "ur4EkG3l8os=\n");
        f3446 = StringFog.decrypt("LKJ1mQ==\n", "Sc4G/GHfZn4=\n");
        f3445 = StringFog.decrypt("PgSQ\n", "WGviSjidJ2k=\n");
        f3444 = StringFog.decrypt("dx4c3+Y=\n", "AHZ1s4POjTc=\n");
        f3443 = StringFog.decrypt("ly34Ewt3\n", "5UiMZnkZbd0=\n");
        f3442 = StringFog.decrypt("pwT5G8M=\n", "xXaceqigB8A=\n");
        f3441 = StringFog.decrypt("dBbFYBnnux4=\n", "F3mrFHCJzns=\n");
        f3440 = StringFog.decrypt("lw==\n", "7Pgep6Gh4HM=\n");
        f3439 = StringFog.decrypt("0yFR\n", "p1MobOw+IKk=\n");
        f3438 = StringFog.decrypt("nOX7DCM=\n", "/4SPb0uF6tE=\n");
        f3437 = StringFog.decrypt("fWGAnw==\n", "ExTs83flnW0=\n");
        f3436 = StringFog.decrypt("VQhSnt0=\n", "Jn0i+69GyWI=\n");
        f3435 = StringFog.decrypt("MDmo\n", "RljaRdfbaPA=\n");
        f3449 = new HashMap();
        f3448 = new HashMap();
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final r m11264(List list) {
        try {
            if (this.f3452 < list.size()) {
                return (r) list.get(this.f3452);
            }
            return null;
        } catch (Exception e) {
            throw new C0931(this.f3451, StringFog.decrypt("RKuPwLiK3JVv85vNoZLQ2nG2ic6hkNLaYKfMy62Gwdp1vIfApg==\n", "AdPspcj+tfo=\n"), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1103 m11265(List list) {
        byte b;
        AbstractC1103 abstractC1103M11268 = m11268(list);
        if (this.f3452 >= list.size()) {
            return abstractC1103M11268;
        }
        String str = m11273(list).f533;
        int iHashCode = str.hashCode();
        if (iHashCode != 43) {
            if (iHashCode != 45) {
                if (iHashCode != 1376) {
                    b = (iHashCode == 1440 && str.equals(StringFog.decrypt("FjU=\n", "OxgIpow2i1o=\n"))) ? (byte) 3 : (byte) -1;
                } else if (str.equals(StringFog.decrypt("UfM=\n", "etjwlxSBwRk=\n"))) {
                    b = 2;
                }
            } else if (str.equals(StringFog.decrypt("gg==\n", "r46JjVduzlQ=\n"))) {
                b = 1;
            }
        } else if (str.equals(StringFog.decrypt("WQ==\n", "ctpwV0qksLU=\n"))) {
            b = 0;
        }
        if (b == 0) {
            return m11262(new C1085(abstractC1103M11268, m11265(list)));
        }
        if (b == 1) {
            return m11262(new C1269(abstractC1103M11268, m11265(list)));
        }
        if (b == 2) {
            return m11262(new C1252((C5055e0) abstractC1103M11268));
        }
        if (b == 3) {
            return m11262(new C1368((C5055e0) abstractC1103M11268));
        }
        this.f3452--;
        return abstractC1103M11268;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1103 m11266(List list) {
        byte b;
        AbstractC1103 abstractC1103M11272 = m11272(list);
        if (this.f3452 >= list.size()) {
            return abstractC1103M11272;
        }
        String str = m11273(list).f533;
        int iHashCode = str.hashCode();
        if (iHashCode != 1216) {
            b = (iHashCode == 3968 && str.equals(StringFog.decrypt("CUw=\n", "dTAlPAXgFUU=\n"))) ? (byte) 1 : (byte) -1;
        } else if (str.equals(StringFog.decrypt("dN4=\n", "UvgTYkjRoRY=\n"))) {
            b = 0;
        }
        if (b == 0) {
            return m11262(new C0939(abstractC1103M11272, m11266(list)));
        }
        if (b == 1) {
            return m11262(new C1217(abstractC1103M11272, m11266(list)));
        }
        this.f3452--;
        return abstractC1103M11272;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1103 m11267(List list) {
        byte b;
        AbstractC1103 abstractC1103M11270 = m11270(list);
        while (this.f3452 < list.size()) {
            String str = m11273(list).f533;
            int iHashCode = str.hashCode();
            if (iHashCode != 46) {
                b = (iHashCode == 91 && str.equals(StringFog.decrypt("eg==\n", "IV+mQ+ejr8E=\n"))) ? (byte) 1 : (byte) -1;
            } else if (str.equals(StringFog.decrypt("Cw==\n", "JYJ3EqOCLHQ=\n"))) {
                b = 0;
            }
            if (b == 0) {
                abstractC1103M11270 = m11275(abstractC1103M11270, list);
            } else {
                if (b != 1) {
                    this.f3452--;
                    return abstractC1103M11270;
                }
                AbstractC1103 abstractC1103M11269 = m11269(list);
                m11277(m11273(list), StringFog.decrypt("Aw==\n", "XiQxVkP/RaU=\n"), abstractC1103M11269, StringFog.decrypt("ckoFuHamhT51HxSjeqGAKiFdAut2uIM9ZFtHvHyghG4mYkA=\n", "AT9nyxXU7E4=\n"));
                if (m11273(list).f533.equals(StringFog.decrypt("ZQ==\n", "WIVdEyByEJw=\n"))) {
                    abstractC1103M11270 = m11262(new C0504(abstractC1103M11270, abstractC1103M11269, m11269(list)));
                } else {
                    this.f3452--;
                    abstractC1103M11270 = m11262(new C0508(abstractC1103M11270, abstractC1103M11269));
                }
            }
        }
        return abstractC1103M11270;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1103 m11268(List list) {
        byte b;
        AbstractC1103 abstractC1103M11267 = m11267(list);
        if (this.f3452 >= list.size()) {
            return abstractC1103M11267;
        }
        String str = m11273(list).f533;
        int iHashCode = str.hashCode();
        if (iHashCode != 37) {
            if (iHashCode != 42) {
                b = (iHashCode == 47 && str.equals(StringFog.decrypt("NA==\n", "G/Cbf710+vM=\n"))) ? (byte) 1 : (byte) -1;
            } else if (str.equals(StringFog.decrypt("lA==\n", "vjYeM9/06gI=\n"))) {
                b = 0;
            }
        } else if (str.equals(StringFog.decrypt("Ug==\n", "dzYkOGCOJtw=\n"))) {
            b = 2;
        }
        if (b == 0) {
            return m11262(new C1171(abstractC1103M11267, m11268(list)));
        }
        if (b == 1) {
            return m11262(new C1343(abstractC1103M11267, m11268(list)));
        }
        if (b == 2) {
            return m11262(new C1265(abstractC1103M11267, m11268(list)));
        }
        this.f3452--;
        return abstractC1103M11267;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final AbstractC1103 m11269(List list) {
        AbstractC1103 abstractC1103M11266 = m11266(list);
        if (this.f3452 < list.size()) {
            if (m11264(list).f533.equals(StringFog.decrypt("dg==\n", "SZ5KPahvLlI=\n"))) {
                this.f3452++;
                AbstractC1103 abstractC1103M11269 = m11269(list);
                m11277(m11273(list), StringFog.decrypt("Gw==\n", "IXRI8GQ9nyk=\n"), abstractC1103M11269, StringFog.decrypt("J7qQ5wkwP5904MWpBTc1y3O9h6kOLSrTPKiH7UggP5905cU=\n", "U9/iiWhCRr8=\n"));
                return m11262(new C5067k(abstractC1103M11266, abstractC1103M11269, m11269(list)));
            }
        }
        return abstractC1103M11266;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final AbstractC1103 m11270(List list) {
        r rVarM11273 = m11273(list);
        EnumC5079q enumC5079q = rVarM11273.f534;
        byte b = -1;
        if (enumC5079q == EnumC5079q.f529) {
            String str = rVarM11273.f533;
            String str2 = m11273(list).f533;
            int iHashCode = str2.hashCode();
            if (iHashCode != 40) {
                if (iHashCode == 61 && str2.equals(StringFog.decrypt("1w==\n", "6qO4Th9TIy0=\n"))) {
                    b = 0;
                }
            } else if (str2.equals(StringFog.decrypt("2w==\n", "8yEEpNMVw48=\n"))) {
                b = 1;
            }
            if (b == 0) {
                return m11262(new C0726((C5055e0) m11262(new C5055e0(str)), m11269(list)));
            }
            if (b == 1) {
                return m11262(new C1117(str, m11276(list, StringFog.decrypt("Sw==\n", "YplcTyWN5Tk=\n"), new C1170(this))));
            }
            this.f3452--;
            return m11262(new C5055e0(str));
        }
        if (enumC5079q == EnumC5079q.f527 || enumC5079q == EnumC5079q.f526 || enumC5079q == EnumC5079q.f525 || enumC5079q == EnumC5079q.f524) {
            if (enumC5079q == EnumC5079q.f526) {
                try {
                    try {
                        return m11262(new C0790(Integer.valueOf(Integer.parseInt(rVarM11273.f533))));
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    return m11262(new C1218(Long.valueOf(Long.parseLong(rVarM11273.f533))));
                }
            } else {
                if (enumC5079q == EnumC5079q.f525) {
                    return m11262(new C1335(Double.valueOf(Double.parseDouble(rVarM11273.f533))));
                }
                if (enumC5079q == EnumC5079q.f524) {
                    return m11262(new C0474(Boolean.valueOf(Boolean.parseBoolean(rVarM11273.f533))));
                }
            }
            return m11262(new C1372(rVarM11273.f533));
        }
        if (enumC5079q == EnumC5079q.f523) {
            return m11262(new C0988(rVarM11273.f533));
        }
        if (enumC5079q == EnumC5079q.f530) {
            String str3 = rVarM11273.f533;
            int iHashCode2 = str3.hashCode();
            if (iHashCode2 != 3392903) {
                if (iHashCode2 == 109801339 && str3.equals(f3436)) {
                    b = 1;
                }
            } else if (str3.equals(f3437)) {
                b = 0;
            }
            if (b == 0) {
                synchronized (C0935.class) {
                }
                return C0935.f2571;
            }
            if (b != 1) {
                return null;
            }
            m11277(m11273(list), StringFog.decrypt("WA==\n", "duqorXTe3+g=\n"), rVarM11273, StringFog.decrypt("ENbu4flqNcQM1vLgqygjjAXM8ujkPSPIQ8HnpOpqK8kXy/HgqyMo2gzA//DiJSg=\n", "Y6OehItKRqw=\n"));
            return m11275(m11262(new C5055e0(f3436)), list);
        }
        if (enumC5079q != EnumC5079q.f528) {
            m11278(StringFog.decrypt("0cFDHWI+Y7DhywYRfTBlqqQ=\n", "hK8mZRJbAMQ=\n") + rVarM11273);
            throw null;
        }
        String str4 = rVarM11273.f533;
        int iHashCode3 = str4.hashCode();
        if (iHashCode3 != 33) {
            if (iHashCode3 != 40) {
                if (iHashCode3 != 45) {
                    if (iHashCode3 != 91) {
                        if (iHashCode3 == 123 && str4.equals(f3440)) {
                            b = 2;
                        }
                    } else if (str4.equals(StringFog.decrypt("jQ==\n", "1ujNWbOSdMA=\n"))) {
                        b = 1;
                    }
                } else if (str4.equals(StringFog.decrypt("Tg==\n", "Y29hMpARlYo=\n"))) {
                    b = 4;
                }
            } else if (str4.equals(StringFog.decrypt("Vg==\n", "frTSOVQQQ/E=\n"))) {
                b = 0;
            }
        } else if (str4.equals(StringFog.decrypt("TQ==\n", "bCdmaiAk/Cs=\n"))) {
            b = 3;
        }
        if (b == 0) {
            AbstractC1103 abstractC1103M11262 = m11262(new C1207(m11269(list)));
            m11277(m11273(list), StringFog.decrypt("Xg==\n", "d17uwfxkcaM=\n"), abstractC1103M11262, StringFog.decrypt("Os2H1fXBIlE0yJvV9cEiUXCN0w==\n", "V6T0ppyvRXE=\n"));
            return abstractC1103M11262;
        }
        if (b == 1) {
            return m11262(new C0728(m11276(list, StringFog.decrypt("Jg==\n", "e7fFLOiM3Ss=\n"), new C1170(this))));
        }
        if (b != 2) {
            if (b == 3) {
                return m11262(new C0978(m11267(list)));
            }
            if (b == 4) {
                return m11262(new C1269(m11262(new C0790(0)), m11270(list)));
            }
            m11278(StringFog.decrypt("l280HiuW6VenZXEJK5b4QrZuI0Y=\n", "wgFRZlvziiM=\n") + rVarM11273.f533);
            throw null;
        }
        HashMap map = new HashMap();
        for (Pair pair : m11276(list, StringFog.decrypt("fg==\n", "A4r63U5j1cc=\n"), new C1197(this))) {
            map.put((String) pair.first, (AbstractC1103) pair.second);
        }
        return m11262(new C1082(map));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC0612 m11271(ArrayList arrayList) {
        byte b;
        AbstractC1103 abstractC1103M11269;
        String str = m11273((List) arrayList).f533;
        switch (str.hashCode()) {
            case -934396624:
                b = !str.equals(f3443) ? (byte) -1 : (byte) 4;
                break;
            case -567202649:
                if (str.equals(f3441)) {
                    b = 6;
                    break;
                }
                break;
            case 59:
                if (str.equals(StringFog.decrypt("2Q==\n", "4ukBn/Pghxc=\n"))) {
                    b = 0;
                    break;
                }
                break;
            case NativePlacementBuilder.TITLE_ASSET_ID /* 123 */:
                if (str.equals(f3440)) {
                    b = 7;
                    break;
                }
                break;
            case 3357:
                if (str.equals(f3447)) {
                    b = 1;
                    break;
                }
                break;
            case 101577:
                if (str.equals(f3445)) {
                    b = 2;
                    break;
                }
                break;
            case 115131:
                if (str.equals(f3439)) {
                    b = 8;
                    break;
                }
                break;
            case 116519:
                if (str.equals(f3435)) {
                    b = 9;
                    break;
                }
                break;
            case 94001407:
                if (str.equals(f3442)) {
                    b = 5;
                    break;
                }
                break;
            case 113101617:
                if (str.equals(f3444)) {
                    b = 3;
                    break;
                }
                break;
        }
        AbstractC0612 abstractC0612M11271 = null;
        AbstractC1103 abstractC1103M112692 = null;
        abstractC0612M11271 = null;
        switch (b) {
            case 0:
                return m11261(new C0531(null));
            case 1:
                m11279(arrayList, StringFog.decrypt("uQ==\n", "kWAblQ69ADY=\n"), StringFog.decrypt("+LKBTgfeVQf8sc9JU8xJDeS4xR0R2gEE/rjNUgTaRULzrYFcU5gJRQ==\n", "kdShPXO/IWI=\n"));
                AbstractC1103 abstractC1103M112693 = m11269(arrayList);
                m11277(m11273((List) arrayList), StringFog.decrypt("1w==\n", "/ghJZFxfqFU=\n"), abstractC1103M112693, StringFog.decrypt("/xMQH2klxM/7EF4YPSffxPIcRAVyKpDZ/hpFAHlk0s+2HF4fdCDVirFdGUs=\n", "lnUwbB1EsKo=\n"));
                AbstractC0612 abstractC0612M112712 = m11271(arrayList);
                if (this.f3452 < arrayList.size()) {
                    if (m11264(arrayList).f533.equals(f3446)) {
                        this.f3452++;
                        abstractC0612M11271 = m11271(arrayList);
                    }
                }
                return m11261(new C0430(abstractC1103M112693, abstractC0612M112712, abstractC0612M11271, this.f3450));
            case 2:
                m11279(arrayList, StringFog.decrypt("qg==\n", "ggR2K/S2ngg=\n"), StringFog.decrypt("4nIxaVo8YUbhcCYnXWhzWutoLy0JKmUS4nIvJUY/ZVakfzppSGgnGqM=\n", "hB1DSSlIADI=\n"));
                String strDecrypt = StringFog.decrypt("oQ==\n", "mk/Hcn3VXjQ=\n");
                if (m11264(arrayList).f533.equals(strDecrypt)) {
                    abstractC1103M11269 = null;
                } else {
                    abstractC1103M11269 = m11269(arrayList);
                    m11277(m11273((List) arrayList), strDecrypt, abstractC1103M11269, AbstractC0542.m10928("AQZBHXFIZ/hOE00EbEN15wcZW1RtTmnhAhIVEXBCJuMHAl1U\n", "bnY1dB4mBpQ=\n", new StringBuilder(), strDecrypt));
                }
                AbstractC1103 abstractC1103M112694 = m11269(arrayList);
                m11277(m11273((List) arrayList), StringFog.decrypt("HA==\n", "J/s+BhFFPFs=\n"), abstractC1103M112694, StringFog.decrypt("lVLSoMtPc6qaScnvxgBuppxIzOSIRXOq00rJ9MAAOvXU\n", "8z2ggKggHc4=\n"));
                String strDecrypt2 = StringFog.decrypt("Jg==\n", "DxSRrXRgTOs=\n");
                if (!m11264(arrayList).f533.equals(strDecrypt2)) {
                    abstractC1103M112692 = m11269(arrayList);
                    m11277(m11273((List) arrayList), strDecrypt2, abstractC1103M112692, AbstractC0542.m10928("AQZBHXFIZ/hOE00EbEN15wcZW1RtTmnhAhIVEXBCJuMHAl1U\n", "bnY1dB4mBpQ=\n", new StringBuilder(), strDecrypt2));
                }
                return m11261(new C0572(abstractC1103M11269, abstractC1103M112694, abstractC1103M112692, m11271(arrayList)));
            case 3:
                m11279(arrayList, StringFog.decrypt("Ng==\n", "HrMrJDRL7fQ=\n"), StringFog.decrypt("rfcsZK7BeBy76yBlro9/SKn3Kn2nhSsKv78jZ6eNZB+/+2VqssFqSP23Yg==\n", "2p9FCMvhC2g=\n"));
                AbstractC1103 abstractC1103M112695 = m11269(arrayList);
                m11279(arrayList, StringFog.decrypt("ag==\n", "QznbttSDNIc=\n"), StringFog.decrypt("rxQSWyC4j5e5CB5aIPaIw7sTFVMs7JWMtlwIXyrtkIf4Hh4XLPaPirwZWxBtsds=\n", "2Hx7N0WY/OM=\n"));
                return m11261(new j1(abstractC1103M112695, m11271(arrayList)));
            case 4:
                AbstractC0612 abstractC0612M11261 = m11264(arrayList).f533.equals(StringFog.decrypt("Jw==\n", "HHETYFR4H0Y=\n")) ? m11261(new C1037(null)) : m11261(new C1037(m11269(arrayList)));
                m11277(m11273((List) arrayList), StringFog.decrypt("YA==\n", "W3uiPHrR1fU=\n"), abstractC0612M11261, StringFog.decrypt("bM2uzNZ+k7hqya7cyXXdvz7bstbRfNfre8a+mdN5x6M+j+Ge\n", "HqjauaQQs8s=\n"));
                return abstractC0612M11261;
            case 5:
                m11279(arrayList, StringFog.decrypt("EQ==\n", "Kqrn3nVPD/4=\n"), StringFog.decrypt("2cGSBjCEPQ7ax5IKPso6WsjbmBI3wG4f1dfXEDLQJlqciNA=\n", "u7P3Z1ukTno=\n"));
                return m11261(new C0468());
            case 6:
                m11279(arrayList, StringFog.decrypt("MQ==\n", "ChkqZhzedWo=\n"), StringFog.decrypt("pOkZXarhatHn9QNIt+py0anyV1qr4GrYo6YSR6evaN2z7lcO+Kg=\n", "x4Z3KcOPH7Q=\n"));
                return m11261(new C0527());
            case 7:
                return m11274(arrayList);
            case 8:
                String str2 = f3440;
                m11279(arrayList, str2, StringFog.decrypt("DQezqojTG9kcGK/kj4cX2AoB6uiehxnCFAWl/5XDWoUQG7njn8JaigII7aM=\n", "eXXKivuneq0=\n"));
                C0966 c0966M11274 = m11274(arrayList);
                m11279(arrayList, f3438, StringFog.decrypt("lmE9Hbe+YhqHfiFTsOpwBo1mKFnkqGZOhHwoUau9ZgrCcT0dpepgD5ZwLB23vmIah34hU7A=\n", "4hNEPcTKA24=\n"));
                m11279(arrayList, StringFog.decrypt("Lg==\n", "BjO7Gvk2Q5A=\n"), StringFog.decrypt("uUjiyxu8hTSjXvnaF7ydObVc+sxT/otxvEb6xBzrizX6S++IErzJef0=\n", "2imWqHOc7lE=\n"));
                r rVarM11273 = m11273((List) arrayList);
                EnumC5079q enumC5079q = EnumC5079q.f529;
                String strDecrypt3 = StringFog.decrypt("bsJKZgUfO7Vgyk12BFEq9HHCWHcAFHz7YsZc\n", "A6s5FWxxXJU=\n");
                if (!rVarM11273.f534.equals(enumC5079q)) {
                    m11278(m11263(enumC5079q.toString(), rVarM11273.f534.toString(), c0966M11274, strDecrypt3));
                    throw null;
                }
                C5055e0 c5055e0 = (C5055e0) m11262(new C5055e0(rVarM11273.f533));
                m11279(arrayList, StringFog.decrypt("Gw==\n", "Mhl2TZvNzr0=\n"), StringFog.decrypt("C/nVPyEXlyUa+cx8Ol+IMQT8gT4sF4ErBPTOKyxTxyYRuMB8bh7A\n", "aJihXEk350Q=\n"));
                m11279(arrayList, str2, StringFog.decrypt("1MC3XwJPdKLW1aZRDwFz9trUsEhKDWL21M6uTAUaabKXiapSGQZjs5eGuEFNRg==\n", "t6HDPGpvB9Y=\n"));
                return m11261(new C5092x(c0966M11274, m11274(arrayList), c5055e0));
            case 9:
                return m11261(new C5058f0(m11276(arrayList, StringFog.decrypt("OQ==\n", "Au30Krv3C8M=\n"), new C1203(this))));
            default:
                this.f3452--;
                AbstractC1103 abstractC1103M112696 = m11269(arrayList);
                m11277(m11273((List) arrayList), StringFog.decrypt("1A==\n", "780WlgnHMes=\n"), abstractC1103M112696, StringFog.decrypt("2HKwzu5Ql46SIOSd5krQy9t/49LhHoPa1G+m0OJQhA==\n", "tRvDvYc+8K4=\n"));
                return m11261(new C0531(abstractC1103M112696));
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11277(r rVar, String str, Object obj, String str2) {
        if (rVar.f533.equals(str)) {
            return;
        }
        m11278(m11263(AbstractC1169.m11281("3w==\n", "+D3im46ShPA=\n", AbstractC0701.m10990("rw==\n", "iKnt4UmEusY=\n", new StringBuilder(), str)), AbstractC1169.m11281("JQ==\n", "Al0IaIFO6U0=\n", new StringBuilder().append(StringFog.decrypt("LQ==\n", "ChP/0C0EYKA=\n")).append(rVar.f533)), obj, str2));
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1103 m11272(List list) {
        byte b;
        AbstractC1103 abstractC1103M11265 = m11265(list);
        if (this.f3452 >= list.size()) {
            return abstractC1103M11265;
        }
        String str = m11273(list).f533;
        int iHashCode = str.hashCode();
        if (iHashCode != 60) {
            if (iHashCode != 62) {
                if (iHashCode != 1084) {
                    if (iHashCode != 1921) {
                        if (iHashCode != 1952) {
                            b = (iHashCode == 1983 && str.equals(StringFog.decrypt("vWM=\n", "g14lfl/uTPc=\n"))) ? (byte) 5 : (byte) -1;
                        } else if (str.equals(StringFog.decrypt("jp8=\n", "s6JqO13F7vc=\n"))) {
                            b = 0;
                        }
                    } else if (str.equals(StringFog.decrypt("PkM=\n", "An5Rkx8LuFA=\n"))) {
                        b = 4;
                    }
                } else if (str.equals(StringFog.decrypt("PpI=\n", "H68o2Uditn4=\n"))) {
                    b = 1;
                }
            } else if (str.equals(StringFog.decrypt("wg==\n", "/OEFdHUH1y4=\n"))) {
                b = 3;
            }
        } else if (str.equals(StringFog.decrypt("MQ==\n", "DeSwKgkgcYQ=\n"))) {
            b = 2;
        }
        if (b == 0) {
            return m11262(new C1304(abstractC1103M11265, m11272(list)));
        }
        if (b == 1) {
            return m11262(new C0996(abstractC1103M11265, m11272(list)));
        }
        if (b == 2) {
            return m11262(new C0954(abstractC1103M11265, m11272(list)));
        }
        if (b == 3) {
            return m11262(new C0893(abstractC1103M11265, m11272(list)));
        }
        if (b == 4) {
            return m11262(new C0879(abstractC1103M11265, m11272(list)));
        }
        if (b != 5) {
            this.f3452--;
            return abstractC1103M11265;
        }
        return m11262(new C0892(abstractC1103M11265, m11272(list)));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static AbstractC1103 m11262(AbstractC1103 abstractC1103) {
        HashMap map = f3449;
        AbstractC1103 abstractC11032 = (AbstractC1103) map.get(abstractC1103);
        if (abstractC11032 != null) {
            return abstractC11032;
        }
        map.put(abstractC1103, abstractC1103);
        return abstractC1103;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static AbstractC0612 m11261(AbstractC0612 abstractC0612) {
        HashMap map = f3448;
        AbstractC0612 abstractC06122 = (AbstractC0612) map.get(abstractC0612);
        if (abstractC06122 != null) {
            return abstractC06122;
        }
        map.put(abstractC0612, abstractC0612);
        return abstractC0612;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0966 m11274(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        byte b = (byte) (this.f3450 + 1);
        this.f3450 = b;
        r rVarM11264 = m11264(arrayList);
        while (!rVarM11264.f533.equals(StringFog.decrypt("1w==\n", "qr/nCXM57yM=\n"))) {
            this.f3451++;
            arrayList2.add(m11271(arrayList));
            rVarM11264 = m11264(arrayList);
        }
        this.f3452++;
        this.f3451++;
        this.f3450 = (byte) (this.f3450 - 1);
        return (C0966) m11261(new C0966(arrayList2, b));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 m11275(AbstractC1103 abstractC1103, List list) {
        r rVarM11273 = m11273(list);
        ArrayList arrayListM11276 = null;
        if (rVarM11273.f534 == EnumC5079q.f529) {
            String str = rVarM11273.f533;
            r rVarM112732 = m11273(list);
            if (rVarM112732.f533.equals(StringFog.decrypt("xw==\n", "+30U7FwMZzk=\n"))) {
                arrayListM11276 = m11276(list, StringFog.decrypt("kg==\n", "rAqQF/PD21M=\n"), new C1193(this));
                m11277(m11273(list), StringFog.decrypt("7A==\n", "xN+9MJ73a/4=\n"), arrayListM11276, StringFog.decrypt("xJkduazStcvZklu2pdCy0ZaSGriswuHR3pMOua2Ro8eWmhS5pd62x9LcGazp2K/U2Z8aoaDer4KR\n1FX755jm\n", "tvx71cmxwaI=\n"));
            } else {
                if (!rVarM112732.f533.equals(StringFog.decrypt("VA==\n", "fERkALPvhKw=\n"))) {
                    this.f3452--;
                    return m11262(new C0875(abstractC1103, str));
                }
            }
            return m11262(new C0622(abstractC1103, str, arrayListM11276, m11276(list, StringFog.decrypt("Rg==\n", "b10JqswMKDo=\n"), new C1170(this))));
        }
        throw new C0931(this.f3451, StringFog.decrypt("nspeyfg2hhf720rJ9TaKFbLXXIz5N5dTvN1ajA==\n", "27IurJtC43M=\n") + rVarM11273, null);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Pair m11260(C1167 c1167, List list) {
        r rVarM11273 = c1167.m11273(list);
        if (rVarM11273.f534 == EnumC5079q.f527) {
            String str = rVarM11273.f533;
            c1167.m11277(c1167.m11273(list), StringFog.decrypt("qw==\n", "kZvuRGBUiKM=\n"), str, StringFog.decrypt("EIDUT5RU2ARagNNOwVPZXRiWm0fbU9ESDZbfAdZGnRxahdpNwVqdHByH3lOUGIda\n", "evO7IbQ/vX0=\n"));
            return new Pair(str, c1167.m11269(list));
        }
        throw new C0931(c1167.f3451, StringFog.decrypt("YnFFvwwYCuQHWkGoBgIIoEV8QfoIAxug\n", "Jwk12m9sb4A=\n") + rVarM11273, null);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ArrayList m11276(List list, String str, InterfaceC1168 interfaceC1168) {
        ArrayList arrayList = new ArrayList();
        if (!m11273(list).f533.equals(str)) {
            this.f3452--;
            arrayList.add(interfaceC1168.mo11280(list));
            r rVarM11273 = m11273(list);
            while (rVarM11273.f533.equals(StringFog.decrypt("PA==\n", "EC7AMUEcLg4=\n"))) {
                arrayList.add(interfaceC1168.mo11280(list));
                rVarM11273 = m11273(list);
            }
            m11277(rVarM11273, str, arrayList, AbstractC1169.m11281("Jw==\n", "AHKr4bcIkq4=\n", AbstractC0701.m10990("NglNZ+fVba8vDFozoshh4C0JSnvngQ==\n", "WmA+E8emBcA=\n", new StringBuilder(), str)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final r m11273(List list) {
        try {
            if (this.f3452 < list.size()) {
                int i = this.f3452;
                this.f3452 = i + 1;
                return (r) list.get(i);
            }
            throw new C0931(this.f3451, StringFog.decrypt("jLGgzJNkPpS8u+XRjWV9j7//sduIZDOT\n", "2d/FtOMBXeA=\n"), null);
        } catch (Exception e) {
            throw new C0931(this.f3451, StringFog.decrypt("J6CwDjmVl1gM+KQDII2bFwW9px8gj5kXDL2rH2mVkVwHtg==\n", "YtjTa0nh/jc=\n"), e);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11279(ArrayList arrayList, String str, String str2) {
        m11277(m11273((List) arrayList), str, (Object) null, str2);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11263(String str, String str2, Object obj, String str3) {
        return AbstractC0701.m10990("S7fmOUapQ6oOvOUoAvs=\n", "a9WTTWbbJsk=\n", new StringBuilder().append(StringFog.decrypt("r1kNdQJ+l2PK\n", "6iF9EGEK8gc=\n")).append(str).append(obj != null ? StringFog.decrypt("Iux4YY3z2w==\n", "Ao0eFeiB+7U=\n") + obj : ""), str2).append(str3 != null ? AbstractC0542.m10928("lMH/\n", "tOzfbHh+OTA=\n", new StringBuilder(), str3) : "").toString();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11278(String str) {
        throw new C0931(this.f3451, str, null);
    }
}
