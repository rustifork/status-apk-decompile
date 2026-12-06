package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import jp.maio.sdk.android.AdFullscreenActivity;
import jp.maio.sdk.android.HtmlBasedAdActivity;
import jp.maio.sdk.android.MaioAds;
import jp.maio.sdk.android.MaioAdsInstance;
import jp.maio.sdk.android.MaioAdsListener;
import jp.maio.sdk.android.MaioAdsListenerInterface;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﬧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1190 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f3574 = StringFog.decrypt("iRfwZdRwggaeAchBxm2IKZ8A\n", "+nKEKLUZ7Uc=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f3573 = StringFog.decrypt("o/p1G448tA==\n", "7pscdM9Yx9Q=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f3572 = StringFog.decrypt("RPuyP9U1SL1n6a8x+jJe\n", "CZrbUJRRO/Q=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f3571 = StringFog.decrypt("trpvlbAkGfqSqHKfnyUY\n", "+9sG+vFAarY=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f3570 = StringFog.decrypt("rpvUzbrMxZGKicnHlc3ElI2O2NCdydW4\n", "4/q9ovuott0=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f3569 = StringFog.decrypt("IrHfbyYF2JsRsPx0CwrfkRW87WM=\n", "Y9WZGkppq/g=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f3568 = StringFog.decrypt("PkMgv2iJ0o4nV2X8aI7Z0jtaavxIhPvVOF99sXuF2M4VUHq7f4nJ2Q==\n", "VDMO0gngvaA=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f3567 = StringFog.decrypt("o6YIn1EFxzSPkwGycBDdJ4KmHA==\n", "69Jl8xNktFE=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f3566 = StringFog.decrypt("6EGGLLUCngbxVcNvtQWVWu1YzG+cH5xEwFDbJLAqlWnhRcE3vR+I\n", "gjGoQdRr8Sg=\n");

    public C1190(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        return MaioAds.getSdkVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f3574, new C1194(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1799290762:
                b = !str.equals(f3573) ? (byte) -1 : (byte) 0;
                break;
            case -1455130644:
                if (str.equals(f3568)) {
                    b = 2;
                    break;
                }
                break;
            case -1303622385:
                if (str.equals(f3570)) {
                    b = 7;
                    break;
                }
                break;
            case -1069735125:
                if (str.equals(f3572)) {
                    b = 5;
                    break;
                }
                break;
            case -278703286:
                if (str.equals(f3571)) {
                    b = 6;
                    break;
                }
                break;
            case 357386522:
                if (str.equals(f3567)) {
                    b = 3;
                    break;
                }
                break;
            case 1819361677:
                if (str.equals(f3569)) {
                    b = 1;
                    break;
                }
                break;
            case 1914325723:
                if (str.equals(f3566)) {
                    b = 4;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return MaioAds.class;
            case 1:
            case 2:
                return AdFullscreenActivity.class;
            case 3:
            case 4:
                return HtmlBasedAdActivity.class;
            case 5:
                return MaioAdsInstance.class;
            case 6:
                return MaioAdsListener.class;
            case 7:
                return MaioAdsListenerInterface.class;
            default:
                return null;
        }
    }
}
