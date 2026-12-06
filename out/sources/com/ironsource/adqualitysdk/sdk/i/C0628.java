package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaPlayer;
import android.os.SystemClock;
import android.widget.VideoView;
import com.facebook.imagepipeline.transcoder.JpegTranscoderUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.io.encoding.Base64;
import org.bouncycastle.asn1.eac.EACTags;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0628 implements InterfaceC0661 {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static final String f1594 = StringFog.decrypt("hiy5kxE6RUW8J7Gb\n", "1UPW/n1bBzc=\n");

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C1081 f1607 = new C1081();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C5078p0 f1606 = new C5078p0();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0716 f1605 = new C0716();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final C1116 f1604 = new C1116();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final C0644 f1603 = new C0644();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final C0805 f1602 = new C0805();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final C1336 f1601 = new C1336();

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final C1274 f1600 = new C1274();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final C0909 f1599 = new C0909();

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final C1113 f1598 = new C1113();

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public final C5071m f1597 = new C5071m();

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public final C0936 f1596 = new C0936();

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final C1142 f1595 = new C1142();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0802  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0661
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10757(C1212 c1212, String str, ArrayList arrayList, C0765 c0765, C0903 c0903) {
        byte b;
        JSONObject jSONObject;
        switch (str.hashCode()) {
            case -2004702861:
                b = str.equals(StringFog.decrypt("dGZ8CzK6/8dyY1YEErDczX9YcBkyusfLZQ==\n", "FxQZakbfqa4=\n")) ? (byte) 37 : (byte) -1;
                break;
            case -2004586504:
                if (str.equals(StringFog.decrypt("/G4o1xgbfuzgWD3eEjt0zv5nPc8cNHLQ+m423gs=\n", "jgtYu3l4G6M=\n"))) {
                    b = 46;
                    break;
                }
                break;
            case -1940880443:
                if (str.equals(StringFog.decrypt("a/2njSus3vJ43rqnJaI=\n", "DJjTwknGu5E=\n"))) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case -1935452010:
                if (str.equals(StringFog.decrypt("CdbRuy+g7w0N1eSENaPJBjPR5Igotw==\n", "YKWW4UbQrGI=\n"))) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case -1926335428:
                if (str.equals(StringFog.decrypt("mvyzdDcMxeOJz6ZXIAM=\n", "/ZnHO1VmoIA=\n"))) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case -1862527602:
                if (str.equals(StringFog.decrypt("GBoLkdNDnecaCDyq30Sl+g==\n", "f39/xrYhy44=\n"))) {
                    b = 57;
                    break;
                }
                break;
            case -1811057601:
                if (str.equals(StringFog.decrypt("YOxi1AShkFp9/VzkHr0=\n", "E4kWl3HT4j8=\n"))) {
                    b = 3;
                    break;
                }
                break;
            case -1784213698:
                if (str.equals(StringFog.decrypt("XfExhRFn2L9Z/AmjDEfSpF/m\n", "OpRFyn8zt8o=\n"))) {
                    b = 39;
                    break;
                }
                break;
            case -1759122910:
                if (str.equals(StringFog.decrypt("zgSUQ+H7YbzSLIFL6flUgdkRhV3l/EiazxWBQeXq\n", "vGHkL4CYBPM=\n"))) {
                    b = 47;
                    break;
                }
                break;
            case -1673354837:
                if (str.equals(StringFog.decrypt("4k7aTfBfainWX9xi90o=\n", "hSuuC5ktGV0=\n"))) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case -1654145783:
                if (str.equals(StringFog.decrypt("m/RVnySLiVyZ1UStI62ZXIj4TrA=\n", "/JEh3kDf8Cw=\n"))) {
                    b = 80;
                    break;
                }
                break;
            case -1475737971:
                if (str.equals(StringFog.decrypt("+9vHRkuOAMTn+sF7QKIF\n", "ia6pCSXDYa0=\n"))) {
                    b = 98;
                    break;
                }
                break;
            case -1424907981:
                if (str.equals(StringFog.decrypt("LZHjzuxgIO8p\n", "TOORr5U0WZ8=\n"))) {
                    b = 95;
                    break;
                }
                break;
            case -1412269250:
                if (str.equals(StringFog.decrypt("E2qJRMSsqbA8cZ9R1aeYgA==\n", "cBjsJbDJ/fI=\n"))) {
                    b = 52;
                    break;
                }
                break;
            case -1333092465:
                if (str.equals(StringFog.decrypt("pdAENWkxqbuG0AglfAOprKvbDQ==\n", "wrVqUBtQ3d4=\n"))) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case -1296960936:
                if (str.equals(StringFog.decrypt("AXwCAkM+vc80fBEhUgGvzwVx\n", "Zhl2RCpMzrs=\n"))) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case -1296887564:
                if (str.equals(StringFog.decrypt("p+uUmufH2L+396SN78/PqLP2kq3lzc6ipOCU\n", "0oXm/4Cuq8s=\n"))) {
                    b = 106;
                    break;
                }
                break;
            case -1274492040:
                if (str.equals(StringFog.decrypt("vKmydqLR\n", "2sDeAsejO/k=\n"))) {
                    b = 113;
                    break;
                }
                break;
            case -1253789331:
                if (str.equals(StringFog.decrypt("BwsQNrf4hRE3HBg+oO+BEAE8Ejyh5ZYGBw==\n", "dW53X8SM4GM=\n"))) {
                    b = 105;
                    break;
                }
                break;
            case -1242814655:
                if (str.equals(StringFog.decrypt("+NnUWiaunZH8yM9rH6WBh/bTzg==\n", "n7ygGUnA8/Q=\n"))) {
                    b = 77;
                    break;
                }
                break;
            case -1214823651:
                if (str.equals(StringFog.decrypt("Z8/cJa7EqOR0x9QGsdKa83vPww==\n", "FaqxStih7pY=\n"))) {
                    b = 33;
                    break;
                }
                break;
            case -1198560170:
                if (str.equals(StringFog.decrypt("+nuqZCWinhPzcb1fD4SdHORxumQOtaYa+HG4dA==\n", "ihTZEGHH8nI=\n"))) {
                    b = 103;
                    break;
                }
                break;
            case -1145074375:
                if (str.equals(StringFog.decrypt("qZU32s5Cxc+ujjPr1kbxz7ioPOvIQvjLuII299NU/M+kgiA=\n", "yudSu7oniKo=\n"))) {
                    b = 40;
                    break;
                }
                break;
            case -1124602405:
                if (str.equals(StringFog.decrypt("JonFFtveYtsogdQ91/p1yCiY\n", "QeyxU6OuB6k=\n"))) {
                    b = 89;
                    break;
                }
                break;
            case -1071201617:
                if (str.equals(StringFog.decrypt("Hm/9YydaMVcpZuhXJ0w=\n", "eQqJLkI+WDY=\n"))) {
                    b = 109;
                    break;
                }
                break;
            case -1029444991:
                if (str.equals(StringFog.decrypt("Y14ce+jIPdR/dglz4Mob9HxLAHL9wjf1XVIfY+zFPek=\n", "ETtsF4mrWJs=\n"))) {
                    b = 49;
                    break;
                }
                break;
            case -1029356152:
                if (str.equals(StringFog.decrypt("AY8xTdmEEiIInhNn050=\n", "ZupFDrbqZkc=\n"))) {
                    b = 7;
                    break;
                }
                break;
            case -1013936139:
                if (str.equals(StringFog.decrypt("eBuSMfQOvaFxCqUd7xKqp2sRlDzgEao=\n", "H37mcoF8z8Q=\n"))) {
                    b = 81;
                    break;
                }
                break;
            case -997695964:
                if (str.equals(StringFog.decrypt("ilJo5eiL4+SDWH/ewqPu7JRpc+PJj+s=\n", "+j0bkazuj4U=\n"))) {
                    b = 100;
                    break;
                }
                break;
            case -992018155:
                if (str.equals(StringFog.decrypt("1KVllEJCIYvarXS/TnErl9Wpdg==\n", "s8AR0ToyRPk=\n"))) {
                    b = 86;
                    break;
                }
                break;
            case -952854909:
                if (str.equals(StringFog.decrypt("pgB0uDrCkIS8GkC9Og==\n", "z3Mi0V+1xu0=\n"))) {
                    b = 5;
                    break;
                }
                break;
            case -924373867:
                if (str.equals(StringFog.decrypt("ABsQKt6cNDsVDAc/w4oQLSoHEyQ=\n", "Y2l1S6r5dV8=\n"))) {
                    b = 69;
                    break;
                }
                break;
            case -899502102:
                if (str.equals(StringFog.decrypt("ZrovYDBUaRVQqSRqDg==\n", "Fd9BBHonBns=\n"))) {
                    b = 60;
                    break;
                }
                break;
            case -834290483:
                if (str.equals(StringFog.decrypt("MbsRrVcm5EE2oBWcTyLQQSCGGp9GJsJnPaQEoEY3zGg7ugCpTSbb\n", "Usl0zCNDqSQ=\n"))) {
                    b = 43;
                    break;
                }
                break;
            case -788426345:
                if (str.equals(StringFog.decrypt("5cuRuiGp4g/wx4ucPg==\n", "gq7l+03FsXs=\n"))) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case -764989270:
                if (str.equals(StringFog.decrypt("miIW3vbledWdORLv7uFN1YsfHfbs5lv8kCMH2uzlRg==\n", "+VBzv4KANLA=\n"))) {
                    b = 41;
                    break;
                }
                break;
            case -678635926:
                if (str.equals(StringFog.decrypt("At1iLGUvRA==\n", "ZLIQaQRMLGI=\n"))) {
                    b = 112;
                    break;
                }
                break;
            case -633198692:
                if (str.equals(StringFog.decrypt("Qp54UkMlsEFesXdDSD6c\n", "LfwSNyBR+CA=\n"))) {
                    b = 96;
                    break;
                }
                break;
            case -622788386:
                if (str.equals(StringFog.decrypt("4log/EIp2ZjxTA==\n", "hT9UsyBDvPs=\n"))) {
                    b = 19;
                    break;
                }
                break;
            case -588814953:
                if (str.equals(StringFog.decrypt("Dr9jBcujmIoKrng0\n", "adoXRqTN9u8=\n"))) {
                    b = 62;
                    break;
                }
                break;
            case -525192167:
                if (str.equals(StringFog.decrypt("62EXv/6LqXrtcga3/IujZu58\n", "iBNy3oru6gg=\n"))) {
                    b = 68;
                    break;
                }
                break;
            case -502936072:
                if (str.equals(StringFog.decrypt("OFj5GqThevs2UOgxqMVt6DZJ/g==\n", "Xz2NX9yRH4k=\n"))) {
                    b = 88;
                    break;
                }
                break;
            case -429121350:
                if (str.equals(StringFog.decrypt("3cw9QFVyEljfzDtJZXInf8vXNEVEZQ==\n", "vr5YISEXQT0=\n"))) {
                    b = 17;
                    break;
                }
                break;
            case -264400535:
                if (str.equals(StringFog.decrypt("sBCX43rM5TysNovmeMTMGrEBguF+3Q==\n", "wnXnjxuvgHM=\n"))) {
                    b = 34;
                    break;
                }
                break;
            case -227926573:
                if (str.equals(StringFog.decrypt("D2iROxJOmwYCSKctAlKGDQ==\n", "ZhvCXnE76WM=\n"))) {
                    b = 92;
                    break;
                }
                break;
            case -100132040:
                if (str.equals(StringFog.decrypt("fgRjXt6vRaVfCHJ004pfpXExZX3RtE4=\n", "GWEXGLfdNtE=\n"))) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -75121853:
                if (str.equals(StringFog.decrypt("g8is+NwS7w==\n", "5K3YrLV/ihg=\n"))) {
                    b = SignedBytes.MAX_POWER_OF_TWO;
                    break;
                }
                break;
            case -75062501:
                if (str.equals(StringFog.decrypt("hUwXweCJ2w==\n", "4iljl4nsrMg=\n"))) {
                    b = 6;
                    break;
                }
                break;
            case -39321397:
                if (str.equals(StringFog.decrypt("DFCeX6tjhAcFQaBvsX8=\n", "azXqHN4R9mI=\n"))) {
                    b = 2;
                    break;
                }
                break;
            case -37751474:
                if (str.equals(StringFog.decrypt("GQY9edNJtIwKJSBT3Uei\n", "fmNJNrEj0e8=\n"))) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case -20195056:
                if (str.equals(StringFog.decrypt("PYrwH69BRaA9jcgrjFtctRiQwg+bWkG+\n", "VPmxe/40JMw=\n"))) {
                    b = 53;
                    break;
                }
                break;
            case 107868:
                if (str.equals(StringFog.decrypt("dHfB\n", "GRaxQtHjXeY=\n"))) {
                    b = 111;
                    break;
                }
                break;
            case 108960:
                if (str.equals(StringFog.decrypt("yzQV\n", "pVFiEqZ/in0=\n"))) {
                    b = 93;
                    break;
                }
                break;
            case 1820707:
                if (str.equals(StringFog.decrypt("C8LQ5h50Z4cIzPLFGWtiuwI=\n", "bKekoGsYC9Q=\n"))) {
                    b = 73;
                    break;
                }
                break;
            case 2656096:
                if (str.equals(StringFog.decrypt("8MlclEdo/Jnx\n", "g6wy8AIajvY=\n"))) {
                    b = 59;
                    break;
                }
                break;
            case 3052374:
                if (str.equals(StringFog.decrypt("/zSCuQ==\n", "nFzjyxhT8fk=\n"))) {
                    b = 94;
                    break;
                }
                break;
            case 15484010:
                if (str.equals(StringFog.decrypt("vqMSCUAE3lmyozUgRCnV\n", "19BBbStNsA0=\n"))) {
                    b = 79;
                    break;
                }
                break;
            case 134176114:
                if (str.equals(StringFog.decrypt("Urd/t+weuR9bpkqX7QW9E0Gr\n", "NdIL9Jlsy3o=\n"))) {
                    b = 67;
                    break;
                }
                break;
            case 151150886:
                if (str.equals(StringFog.decrypt("KlZdlXeby3UtTVmAapHoVChQWQ==\n", "SSQ49AP+hhA=\n"))) {
                    b = 71;
                    break;
                }
                break;
            case 171861489:
                if (str.equals(StringFog.decrypt("T/oEgrBsX05u9hWovVFKblHvFQ==\n", "KJ9wxNkeLDo=\n"))) {
                    b = 10;
                    break;
                }
                break;
            case 186649624:
                if (str.equals(StringFog.decrypt("Mh+Lzko2pP0sHp3ZcTeVxioCndth\n", "QnD4ugVY55I=\n"))) {
                    b = 102;
                    break;
                }
                break;
            case 190032796:
                if (str.equals(StringFog.decrypt("j5nBoU34jNOjlNu9ZP8=\n", "7Pax2AeL470=\n"))) {
                    b = 1;
                    break;
                }
                break;
            case 317728381:
                if (str.equals(StringFog.decrypt("uobX3D3PBGe/lcfRPe82Z7eA+M4mxA==\n", "2fSyvUmqQAI=\n"))) {
                    b = 76;
                    break;
                }
                break;
            case 370758723:
                if (str.equals(StringFog.decrypt("/l3BnXuAZ5/8W9qjfqZ3pvxbwQ==\n", "mTi1zRrpFcw=\n"))) {
                    b = 108;
                    break;
                }
                break;
            case 383897184:
                if (str.equals(StringFog.decrypt("wT/FVYZ7V9/lI9Fxnnpc2Q==\n", "oFuhEPAeOas=\n"))) {
                    b = Base64.padSymbol;
                    break;
                }
                break;
            case 386145701:
                if (str.equals(StringFog.decrypt("bzlvyJNqrQ1tJm/ljnyfGmIueA==\n", "DEsKqecP638=\n"))) {
                    b = Ascii.US;
                    break;
                }
                break;
            case 398700013:
                if (str.equals(StringFog.decrypt("AEx71DkQwkMGX2rcOxDIVRA=\n", "Yz4etU11gTE=\n"))) {
                    b = 70;
                    break;
                }
                break;
            case 404330675:
                if (str.equals(StringFog.decrypt("46FCHUi/lcf0u0gYeL++4PW6SxhZqA==\n", "gNMnfDza2KI=\n"))) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 413143991:
                if (str.equals(StringFog.decrypt("wGb7Qq92iIfTVe5huHme\n", "pwOPDc0c7eQ=\n"))) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case 421306799:
                if (str.equals(StringFog.decrypt("yyGVFjd9ISrf\n", "rEThUF4YTU4=\n"))) {
                    b = 9;
                    break;
                }
                break;
            case 449440345:
                if (str.equals(StringFog.decrypt("5JIfhUpllwPypQaBQHI=\n", "huBw5C4G9nA=\n"))) {
                    b = 85;
                    break;
                }
                break;
            case 451302467:
                if (str.equals(StringFog.decrypt("+ZW2lEi5EJP/o6ascbMPjPefrA==\n", "nvDCxyfWff8=\n"))) {
                    b = 74;
                    break;
                }
                break;
            case 468780064:
                if (str.equals(StringFog.decrypt("H9oWewxzFJQD6wliDng9sh7LA3kIYg==\n", "bb9mF20Qcds=\n"))) {
                    b = 36;
                    break;
                }
                break;
            case 496987426:
                if (str.equals(StringFog.decrypt("ZSSUW/ZiCkF8JbNHy2kmRA==\n", "FUvnL7kMRyA=\n"))) {
                    b = 99;
                    break;
                }
                break;
            case 502192375:
                if (str.equals(StringFog.decrypt("lzpyzz9V07+XOn7DMk3ispUs\n", "8F8GjlM5gdo=\n"))) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case 518569412:
                if (str.equals(StringFog.decrypt("ugcuPX8jU66kBxYhfBFEoawQ\n", "yWJaSA9lIc8=\n"))) {
                    b = 32;
                    break;
                }
                break;
            case 526577620:
                if (str.equals(StringFog.decrypt("+k/e/KYcCov8Ud/Ztx8Ol/BR3/ig\n", "mT27ndJ5TOI=\n"))) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 600996866:
                if (str.equals(StringFog.decrypt("8ra4QAInq+zkpI97DiCT8Q==\n", "gdPMF2dF/YU=\n"))) {
                    b = 55;
                    break;
                }
                break;
            case 618460119:
                if (str.equals(StringFog.decrypt("FibyJQbhxAwV\n", "cUOGaGOVrGM=\n"))) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 622025239:
                if (str.equals(StringFog.decrypt("VeLX0rWbr1Ng4s78ppuCSFzhyvQ=\n", "Moejk9L+wSc=\n"))) {
                    b = 75;
                    break;
                }
                break;
            case 660677592:
                if (str.equals(StringFog.decrypt("esgcOtLyPJN90xgLyvYIk2v1FxjJ+gGafM4QNMjbGIVt3xc+1A==\n", "Gbp5W6aXcfY=\n"))) {
                    b = 42;
                    break;
                }
                break;
            case 672646709:
                if (str.equals(StringFog.decrypt("7Z9cideuulX+\n", "ivooxrXE3zY=\n"))) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 675563679:
                if (str.equals(StringFog.decrypt("P3CM155r5i4xZ4vzsGD+DTth\n", "WBX4h/8ClGg=\n"))) {
                    b = 107;
                    break;
                }
                break;
            case 759503924:
                if (str.equals(StringFog.decrypt("IG9Iz6/tLpgsfEnNuvsYuCZ+SMet7R4=\n", "Qx0trtuIbOo=\n"))) {
                    b = 51;
                    break;
                }
                break;
            case 776628755:
                if (str.equals(StringFog.decrypt("DbJAU4l61IkRmlVbgXj4qBm4fFabbdSoGqU=\n", "f9cwP+gZscY=\n"))) {
                    b = 48;
                    break;
                }
                break;
            case 791624502:
                if (str.equals(StringFog.decrypt("gTMB/xFIpsukJBrSGkim1JIbFN0fTKLVrzgGxx9FpMI=\n", "5lZ1s34rx6c=\n"))) {
                    b = 104;
                    break;
                }
                break;
            case 861400366:
                if (str.equals(StringFog.decrypt("sAVyedROevSnE1ZM0E5b5aYJf3E=\n", "1GARFrk+CJE=\n"))) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case 929957753:
                if (str.equals(StringFog.decrypt("bDWUJvKcI09kPrQa/Io+\n", "C1DgdZfvUCY=\n"))) {
                    b = 90;
                    break;
                }
                break;
            case 956170787:
                if (str.equals(StringFog.decrypt("cZqASiXBiudkkJl4A8+g6niL\n", "Fv/0HUCjyY8=\n"))) {
                    b = 58;
                    break;
                }
                break;
            case 1057201549:
                if (str.equals(StringFog.decrypt("Qya7rV+xUeBfNraWXoBq5kM2tIY=\n", "MVPV4jHyPo4=\n"))) {
                    b = 101;
                    break;
                }
                break;
            case 1076958445:
                if (str.equals(StringFog.decrypt("irEqosvpQImTuSiw0OM=\n", "/NRY0aKGLso=\n"))) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case 1107904233:
                if (str.equals(StringFog.decrypt("4xapSlKqCL/MBbVEU7sEueEKq05qpjSl5QqpWQ==\n", "gGTMKybPR9E=\n"))) {
                    b = 44;
                    break;
                }
                break;
            case 1125810632:
                if (str.equals(StringFog.decrypt("TyM4ZUd0zeVPCCNvRWru9Fw0LWNef8X4eCM+RU103w==\n", "KEZMJigaq4w=\n"))) {
                    b = 84;
                    break;
                }
                break;
            case 1414080697:
                if (str.equals(StringFog.decrypt("J5g5UUGlS+0WlChnY4BB4gGeOXlTm1r2\n", "QP1NECXyLo8=\n"))) {
                    b = 4;
                    break;
                }
                break;
            case 1444942133:
                if (str.equals(StringFog.decrypt("6dt9zLKUK0PL3WzMpZk3Wevdfe6ukApK7+Vx3rKUCkj4\n", "iqkYrcbxZC0=\n"))) {
                    b = 45;
                    break;
                }
                break;
            case 1521072706:
                if (str.equals(StringFog.decrypt("cjTKbI4M1TR7JfJGiArCP3Aj8E6WGw==\n", "FVG+L/t+p1E=\n"))) {
                    b = 82;
                    break;
                }
                break;
            case 1525623361:
                if (str.equals(StringFog.decrypt("o6h33CD59k6hmHPMLOL6ZKqAavQs/A==\n", "xM0DmEWPny0=\n"))) {
                    b = 110;
                    break;
                }
                break;
            case 1546196954:
                if (str.equals(StringFog.decrypt("ybZXtv/5/BXmqma69MzwHMSAerjz8/AW\n", "oMUU2ZGflXI=\n"))) {
                    b = 83;
                    break;
                }
                break;
            case 1557083836:
                if (str.equals(StringFog.decrypt("AW1iM0O8l6wHaEg8dLWopglTbiFDvK+gEA==\n", "Yh8HUjfZwcU=\n"))) {
                    b = 35;
                    break;
                }
                break;
            case 1590874683:
                if (str.equals(StringFog.decrypt("Ruxr49DjUAhI5HrI3MZGH1PdcM3N/Q==\n", "IYkfpqiTNXo=\n"))) {
                    b = 87;
                    break;
                }
                break;
            case 1622498214:
                if (str.equals(StringFog.decrypt("zmSGRAlSw13IdZdkL1DAQ8tgkWs=\n", "qQHyAGwxrC8=\n"))) {
                    b = 50;
                    break;
                }
                break;
            case 1626942661:
                if (str.equals(StringFog.decrypt("X2MDYZDUdnVZchY=\n", "OAZ3LPWgFzE=\n"))) {
                    b = 91;
                    break;
                }
                break;
            case 1664124883:
                if (str.equals(StringFog.decrypt("xSLMJeJNoQ/jI8guwVu9\n", "pk28XKg+zmE=\n"))) {
                    b = 0;
                    break;
                }
                break;
            case 1746583808:
                if (str.equals(StringFog.decrypt("4EuqkXCFtWnoW721RZ+sWA==\n", "hy7e3RH2wT0=\n"))) {
                    b = 66;
                    break;
                }
                break;
            case 1751981113:
                if (str.equals(StringFog.decrypt("ojbpdXRNaUGvKu12bE0=\n", "wUSMFAAoOzQ=\n"))) {
                    b = 97;
                    break;
                }
                break;
            case 1777572999:
                if (str.equals(StringFog.decrypt("GKib+9rek+YcpqPdx+ma4Rq/\n", "f83vtLSd/48=\n"))) {
                    b = 38;
                    break;
                }
                break;
            case 1825714001:
                if (str.equals(StringFog.decrypt("aM2mtih+rBZp6aqyK1eSAH/arbIu\n", "C7/D11wb+3M=\n"))) {
                    b = 54;
                    break;
                }
                break;
            case 1876204439:
                if (str.equals(StringFog.decrypt("Q8AYG+jqVuVCygEpzuR86F7R\n", "MKVsTI2IFY0=\n"))) {
                    b = 56;
                    break;
                }
                break;
            case 1953253188:
                if (str.equals(StringFog.decrypt("LGmlHSOn8RM=\n", "SwzRW0rCnXc=\n"))) {
                    b = 8;
                    break;
                }
                break;
            case 1988391289:
                if (str.equals(StringFog.decrypt("3IcmZ0DmYhzDlg==\n", "u+JSJC+IFnk=\n"))) {
                    b = 63;
                    break;
                }
                break;
            case 1989757366:
                if (str.equals(StringFog.decrypt("2GtTdRE93hM=\n", "tAQ0MGdYsGc=\n"))) {
                    b = 78;
                    break;
                }
                break;
            case 1992394620:
                if (str.equals(StringFog.decrypt("1PbP1e1ZJ4vX4A==\n", "s5O7mIgtT+Q=\n"))) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 1993407379:
                if (str.equals(StringFog.decrypt("2DKx9JINvoLQIqbQ\n", "v1fFuPN+ytY=\n"))) {
                    b = 65;
                    break;
                }
                break;
            case 2034588468:
                if (str.equals(StringFog.decrypt("W2gllsS2Qq9Ofjiqzg==\n", "PA1RxaDdFMo=\n"))) {
                    b = 72;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                this.f1607.getClass();
                C1081.m11176(arrayList);
                return null;
            case 1:
                this.f1607.getClass();
                return C1081.m11173(arrayList);
            case 2:
                this.f1607.getClass();
                return C1081.m11174(c1212);
            case 3:
                this.f1607.getClass();
                C1081.m11175(c1212, arrayList);
                return null;
            case 4:
                this.f1606.getClass();
                return C5078p0.m10846(arrayList);
            case 5:
                this.f1606.getClass();
                return Boolean.valueOf(C5078p0.m10843(arrayList));
            case 6:
                this.f1606.getClass();
                return C5078p0.m10844(arrayList);
            case 7:
                this.f1606.getClass();
                return C5078p0.m10845(arrayList);
            case 8:
                this.f1605.getClass();
                return C0716.m10996(arrayList);
            case 9:
                this.f1605.getClass();
                return C0716.m10994(arrayList);
            case 10:
                this.f1605.getClass();
                return C0716.m10993(arrayList);
            case 11:
                this.f1605.getClass();
                return C0716.m10992(arrayList);
            case 12:
                this.f1605.getClass();
                return C0716.m10995();
            case 13:
                this.f1604.getClass();
                return C1116.m11231(arrayList);
            case 14:
                this.f1604.getClass();
                return C1116.m11229(arrayList);
            case 15:
                this.f1604.getClass();
                return C1116.m11230();
            case 16:
                this.f1603.getClass();
                return C0644.m10972(arrayList);
            case 17:
                this.f1603.getClass();
                return C0644.m10976(arrayList);
            case 18:
                this.f1603.getClass();
                return C0644.m10971(arrayList);
            case 19:
                this.f1603.getClass();
                return C0644.m10970(arrayList);
            case 20:
                this.f1603.getClass();
                Object objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
                C1263 c1263 = (C1263) AbstractC1111.m11219(arrayList, 1, C1263.class);
                List listM11220 = AbstractC1111.m11220(arrayList, 2);
                if (c1263 != null) {
                    return C0904.m11061().f2481.m10988(objM11219, c1263.f3867.m11043(new C0674(c1263, c0903, c1212, listM11220), null, c1263.f3865, c1263.f3864));
                }
                return null;
            case 21:
                this.f1603.getClass();
                return C0644.m10974(c1212, c0903, arrayList);
            case 22:
                this.f1603.getClass();
                return C0644.m10977(c1212, c0903, arrayList);
            case 23:
                this.f1603.getClass();
                return C0644.m10973(c1212, c0903, arrayList);
            case 24:
                this.f1603.getClass();
                return C0644.m10975(arrayList);
            case 25:
                this.f1602.getClass();
                return Integer.valueOf(C0805.m11013(arrayList));
            case 26:
                this.f1602.getClass();
                return C0805.m11016(arrayList);
            case 27:
                this.f1602.getClass();
                return C0805.m11017(arrayList);
            case 28:
                this.f1602.getClass();
                return C0805.m11015(arrayList);
            case 29:
                this.f1602.getClass();
                return Boolean.valueOf(C0805.m11014(arrayList));
            case 30:
                this.f1602.getClass();
                return C0805.m11018(arrayList);
            case 31:
                this.f1601.getClass();
                return C1336.m11341(c1212, c0903, arrayList);
            case 32:
                this.f1601.getClass();
                C1336.m11326(arrayList);
                return null;
            case 33:
                this.f1601.getClass();
                C1336.m11335(arrayList);
                return null;
            case 34:
                this.f1601.getClass();
                C1336.m11334(arrayList);
                return null;
            case 35:
                return this.f1601.m11347(c1212, c0903, arrayList);
            case 36:
                this.f1601.getClass();
                C1336.m11329(arrayList);
                return null;
            case 37:
                return this.f1601.m11346(c1212, c0903, arrayList);
            case 38:
                this.f1601.getClass();
                return C1336.m11340(arrayList);
            case 39:
                this.f1601.getClass();
                return C1336.m11339(arrayList);
            case 40:
                return this.f1601.m11351(c1212, c0903, arrayList);
            case 41:
                return this.f1601.m11352(c1212, c0903, arrayList);
            case 42:
                return this.f1601.m11353(c1212, c0903, arrayList);
            case 43:
                return this.f1601.m11350(c1212, c0903, arrayList);
            case 44:
                return this.f1601.m11348(c1212, c0903, arrayList);
            case 45:
                return this.f1601.m11349(c1212, c0903, arrayList);
            case 46:
                this.f1601.getClass();
                C1336.m11330(arrayList);
                return null;
            case 47:
                this.f1601.getClass();
                C1336.m11331(arrayList);
                return null;
            case 48:
                this.f1601.getClass();
                C1336.m11332(arrayList);
                return null;
            case 49:
                this.f1601.getClass();
                C1336.m11333(arrayList);
                return null;
            case 50:
                this.f1601.getClass();
                return C1336.m11342(arrayList);
            case 51:
                return this.f1601.m11354(c1212, c0903, arrayList);
            case 52:
                return this.f1601.m11355(c1212, arrayList);
            case 53:
                this.f1601.getClass();
                return Boolean.valueOf(C1336.m11336(arrayList));
            case 54:
                this.f1601.getClass();
                return C1336.m11343(arrayList);
            case 55:
                this.f1601.getClass();
                C1336.m11327(arrayList);
                return null;
            case 56:
                this.f1601.getClass();
                C1336.m11328(arrayList);
                return null;
            case 57:
                this.f1601.getClass();
                return C1336.m11337(arrayList);
            case 58:
                this.f1601.getClass();
                return C1336.m11338(arrayList);
            case 59:
                this.f1600.getClass();
                C1274.m11313(c1212, arrayList);
                return null;
            case 60:
                this.f1599.getClass();
                C0909.m11086(c1212, arrayList);
                return null;
            case 61:
                this.f1599.getClass();
                C0909.m11085(c1212, c0903, arrayList);
                return null;
            case 62:
                this.f1599.getClass();
                return C0909.m11083(c1212);
            case 63:
                this.f1599.getClass();
                return C0909.m11077(c1212);
            case 64:
                this.f1599.getClass();
                return Long.valueOf(C0909.m11064());
            case 65:
                this.f1599.getClass();
                return C0909.m11068();
            case 66:
                this.f1599.getClass();
                return Long.valueOf(C0909.m11067());
            case 67:
                this.f1599.getClass();
                return C0909.m11070();
            case 68:
                this.f1599.getClass();
                return C0909.m11078();
            case 69:
                this.f1599.getClass();
                return C0909.m11084();
            case 70:
                this.f1599.getClass();
                return C0909.m11080();
            case 71:
                this.f1599.getClass();
                return C0909.m11075();
            case 72:
                this.f1599.getClass();
                return C0909.m11072(c1212);
            case 73:
                this.f1599.getClass();
                return C0909.m11073(c1212);
            case EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY /* 74 */:
                this.f1599.getClass();
                return C0909.m11065();
            case 75:
                this.f1599.getClass();
                return C0909.m11074();
            case 76:
                this.f1599.getClass();
                return c1212.m11293();
            case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                this.f1599.getClass();
                return C0909.m11081(c1212);
            case 78:
                this.f1599.getClass();
                C0909.m11079(arrayList);
                return null;
            case 79:
                this.f1599.getClass();
                return Boolean.valueOf(C0909.m11063());
            case 80:
                this.f1599.getClass();
                return C0909.m11082(arrayList);
            case 81:
                this.f1599.getClass();
                return C0909.m11076(c1212);
            case EACTags.HISTORICAL_BYTES /* 82 */:
                this.f1599.getClass();
                return c1212.f3721.f2268.f2140;
            case 83:
                this.f1599.getClass();
                return Boolean.valueOf(AbstractC1094.m11178().mo11190());
            case 84:
                this.f1599.getClass();
                return Double.valueOf(C0909.m11071());
            case JpegTranscoderUtils.DEFAULT_JPEG_QUALITY /* 85 */:
                this.f1599.getClass();
                C0909.m11087(arrayList);
                return null;
            case 86:
                this.f1599.getClass();
                return C0909.m11069();
            case 87:
                this.f1599.getClass();
                return ((C1095) AbstractC1094.m11178()).f3218.m11323();
            case 88:
                this.f1599.getClass();
                return ((C1095) AbstractC1094.m11178()).f3218.m11324();
            case 89:
                this.f1599.getClass();
                String str2 = (String) AbstractC1111.m11219(arrayList, 0, String.class);
                JSONObject jSONObjectM11324 = ((C1095) AbstractC1094.m11178()).f3218.m11324();
                if (jSONObjectM11324 == null) {
                    return null;
                }
                return jSONObjectM11324.opt(str2);
            case 90:
                this.f1599.getClass();
                return C0909.m11066();
            case 91:
                this.f1599.getClass();
                C1095 c1095 = (C1095) AbstractC1094.m11178();
                synchronized (c1095) {
                    jSONObject = c1095.f2635;
                }
                if (!jSONObject.optBoolean(c1095.f3233) || c1095.f3206 == null) {
                    return null;
                }
                return new HashMap(c1095.f3206.f402);
            case 92:
                this.f1599.getClass();
                return Boolean.valueOf(C0909.m11062());
            case 93:
                this.f1598.getClass();
                return C1113.m11228(c1212, arrayList);
            case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
                this.f1598.getClass();
                return Character.valueOf((char) ((Number) AbstractC1111.m11219(arrayList, 0, Number.class)).intValue());
            case 95:
                this.f1598.getClass();
                return Array.newInstance((Class<?>) AbstractC1111.m11219(arrayList, 0, Class.class), 0).getClass();
            case 96:
                this.f1598.getClass();
                return Boolean.valueOf(AbstractC0964.m11147(AbstractC1111.m11219(arrayList, 0, Object.class), (String) AbstractC1111.m11219(arrayList, 1, String.class), (List) AbstractC1111.m11219(arrayList, 2, List.class)) != null);
            case 97:
                this.f1597.getClass();
                return C5071m.m10807(c1212, c0903, arrayList);
            case 98:
                this.f1597.getClass();
                AbstractC5073n.m10815(C5071m.m10807(c1212, c0903, arrayList));
                return null;
            case 99:
                this.f1597.getClass();
                AbstractC5073n.m10817(C5071m.m10807(c1212, c0903, arrayList));
                return null;
            case 100:
                this.f1597.getClass();
                AbstractC5073n.m10818(C5071m.m10807(c1212, c0903, arrayList), C5071m.m10806(arrayList));
                return null;
            case 101:
                this.f1597.getClass();
                AbstractC5073n.m10816(C5071m.m10807(c1212, c0903, arrayList));
                return null;
            case 102:
                this.f1597.getClass();
                AbstractC5073n.m10819(C5071m.m10807(c1212, c0903, arrayList));
                return null;
            case 103:
                this.f1597.getClass();
                AbstractC5073n.m10820(C5071m.m10807(c1212, c0903, arrayList), C5071m.m10806(arrayList));
                return null;
            case 104:
                this.f1596.getClass();
                return AbstractC1254.m11304((Context) AbstractC1111.m11219(arrayList, 0, Context.class));
            case 105:
                this.f1596.getClass();
                Context context = (Context) AbstractC1111.m11219(arrayList, 0, Context.class);
                BroadcastReceiver broadcastReceiver = (BroadcastReceiver) AbstractC1111.m11219(arrayList, 1, BroadcastReceiver.class);
                IntentFilter intentFilter = (IntentFilter) AbstractC1111.m11219(arrayList, 2, IntentFilter.class);
                Object objM11304 = AbstractC1254.m11304(context);
                try {
                    AbstractC0964.m11147(objM11304, StringFog.decrypt("LT0tAivgkIANPSkOMeKQgA==\n", "X1hKa1iU9fI=\n"), Arrays.asList(broadcastReceiver, intentFilter)).invoke(objM11304, broadcastReceiver, intentFilter);
                    break;
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
                return null;
            case 106:
                this.f1596.getClass();
                Context context2 = (Context) AbstractC1111.m11219(arrayList, 0, Context.class);
                BroadcastReceiver broadcastReceiver2 = (BroadcastReceiver) AbstractC1111.m11219(arrayList, 1, BroadcastReceiver.class);
                Object objM113042 = AbstractC1254.m11304(context2);
                try {
                    AbstractC0964.m11147(objM113042, StringFog.decrypt("1fsOEeXY2TvF5y4R4dTDOcXn\n", "oJV8dIKxqk8=\n"), Arrays.asList(broadcastReceiver2)).invoke(objM113042, broadcastReceiver2);
                    break;
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
                return null;
            case 107:
                this.f1596.getClass();
                return C0936.m11097(arrayList);
            case 108:
                this.f1596.getClass();
                return C0936.m11096(arrayList);
            case 109:
                this.f1596.getClass();
                VideoView videoView = (VideoView) AbstractC1111.m11219(arrayList, 0, VideoView.class);
                try {
                    Field fieldM11101 = AbstractC0937.m11101(VideoView.class, AbstractC0937.f2578);
                    if (fieldM11101 != null) {
                        return (MediaPlayer) fieldM11101.get(videoView);
                    }
                } catch (Exception e) {
                    AbstractC1303.m11318(AbstractC0937.f2589, StringFog.decrypt("UkuSjqvq/wkXXoWVlK/yDlZpjICgr+Q=\n", "Nzng4dnKlmc=\n"), (Throwable) e, false);
                }
                return null;
            case 110:
                this.f1596.getClass();
                String str3 = AbstractC0401.f905;
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 111:
                this.f1595.getClass();
                return C1142.m11249(c1212, arrayList);
            case 112:
                this.f1595.getClass();
                C1142.m11249(c1212, arrayList);
                return null;
            case 113:
                this.f1595.getClass();
                List list = (List) AbstractC1111.m11219(arrayList, 0, List.class);
                C1143 c1143 = (C1143) AbstractC1111.m11219(arrayList, 1, C1143.class);
                List arrayList2 = new ArrayList();
                if (arrayList.size() > 2) {
                    if (AbstractC1111.m11218(arrayList, 2, C1212.class)) {
                        c1212 = (C1212) AbstractC1111.m11219(arrayList, 2, C1212.class);
                        if (arrayList.size() > 3) {
                            arrayList2 = AbstractC1111.m11220(arrayList, 3);
                        }
                    } else {
                        arrayList2 = AbstractC1111.m11220(arrayList, 2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < list.size(); i++) {
                    arrayList2.add(0, list.get(i));
                    if (c1143.m11252(c1212.f3720, c1212, arrayList2).m11168()) {
                        arrayList3.add(list.get(i));
                    }
                    arrayList2.remove(0);
                }
                return arrayList3;
            default:
                throw new C5049c0(c1212, c0903, f1594, str);
        }
    }
}
