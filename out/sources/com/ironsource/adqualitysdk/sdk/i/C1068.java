package com.ironsource.adqualitysdk.sdk.i;

import com.chartboost.sdk.CBImpressionActivity;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostActivity;
import com.chartboost.sdk.InPlay.CBInPlay;
import com.chartboost.sdk.Networking.requests.models.MediationModel;
import com.chartboost.sdk.ads.Ad;
import com.chartboost.sdk.ads.Interstitial;
import com.chartboost.sdk.ads.Rewarded;
import com.chartboost.sdk.callbacks.AdCallback;
import com.chartboost.sdk.callbacks.DismissibleAdCallback;
import com.chartboost.sdk.callbacks.InterstitialCallback;
import com.chartboost.sdk.callbacks.RewardedCallback;
import com.chartboost.sdk.callbacks.StartCallback;
import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ṫ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1068 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f3165 = StringFog.decrypt("h4SrUEnsyDSRhr5wTg==\n", "9OHfBCuorVg=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f3164 = StringFog.decrypt("JinnH/fqs/E3I/wv68+k6TAr8ij6\n", "VUyTXJ+LwYU=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f3163 = StringFog.decrypt("sSjtIPCVPP20IvYQ7LAr5bMq+Bf9\n", "1k2ZY5j0Tok=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f3162 = StringFog.decrypt("fv4tQM8iHpN79DZw0xVUuC3EaUfCLwmAeO88\n", "GZtZA6dDbOc=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f3161 = StringFog.decrypt("OeqGe+mP/lgZ8IJo6YjFdSnsp3/xj817Lv0=\n", "WpjjGp3qqho=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f3160 = StringFog.decrypt("1WfE0SOZBtXLUf3VI6MK1A==\n", "vBSTtEHPb7A=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f3159 = StringFog.decrypt("CEJ+mWNCqYcGSGQ=\n", "bycK1QwhyPM=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f3158 = StringFog.decrypt("1LI1HdvvTELesg==\n", "s9dBXKufAiM=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f3157 = StringFog.decrypt("o8b3KGyqY7Gt1Ncv\n", "yrWjSijPD9Q=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f3156 = StringFog.decrypt("5E/Xic72H2bUU/eYzv0GYNNe\n", "pye2+7qUcAk=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f3155 = StringFog.decrypt("umR/Q+ziazeKT1lA3fN6LY9PQlc=\n", "+SY2LpyQDkQ=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f3154 = StringFog.decrypt("Y6o1NB00io5Ttg==\n", "IMJURmlW5eE=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f3153 = StringFog.decrypt("x0DZ/1/lKRg=\n", "hAKQkQ+JSGE=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f3152 = StringFog.decrypt("HYOkbQUQ02A3roc=\n", "XsHpCGF5shQ=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f3151 = StringFog.decrypt("2b2mlTjkRXj6la2YPPw=\n", "lNjC/FmQLBc=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f3150 = StringFog.decrypt("/6PdFyJ0IZPAktQVNWIin8SiyDAieiWXyqXZ\n", "q9G8dEcWQPA=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f3149 = StringFog.decrypt("T4kp3pPrpAJ/og/dr/ymEG+yIdCX8LcYeLI=\n", "DMtgs+OZwXE=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f3148 = StringFog.decrypt("V6FlgxnAzbFArGfCCdyCsFClJsEfz82gTeBL7zPF3LFRvXvEFcbtoECnfsQO0Q==\n", "NM4IrXqorMM=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f3147 = StringFog.decrypt("Wr0=\n", "G9ktCVCoglM=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f3146 = StringFog.decrypt("e+p+54c0C8xG7Wvu\n", "MoQKgvVHf6U=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f3145 = StringFog.decrypt("D1HJ9zfkwN8=\n", "XTS+lkWApbs=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f3144 = StringFog.decrypt("mpZ7Ptsv/624mQ==\n", "2/I4X7dDncw=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f3143 = StringFog.decrypt("7IQ0uFSpj//KgSKUWZmd+sSPJrZW\n", "qO1H1T3a/JY=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f3142 = StringFog.decrypt("LmKtZp7IuM8TZbhvr9qgygVtumg=\n", "ZwzZA+y7zKY=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f3141 = StringFog.decrypt("AsChKJtAR/kTxLoli0VB9g==\n", "UKXWSekkIp0=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f3140 = StringFog.decrypt("1Un+SBntZSbqX/5ZBg==\n", "hj2fOm2uBEo=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f3139 = StringFog.decrypt("ST/CwzUNOqp5FOTAExY6rkse/8czFiug\n", "Cn2LrkV/X9k=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f3138 = StringFog.decrypt("w0yH8Uq0YQzUQYWwWqguDcRIxKlAuXdQ42GjslmuZQ3TSoWxaL90F9ZKnqY=\n", "oCPq3yncAH4=\n");

    public C1068(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        try {
            return Chartboost.getSDKVersion();
        } catch (Error unused) {
            return StringFog.decrypt("nt/yGwo=\n", "qPHDNTp9rZ4=\n");
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f3165, new C1182(this));
        map.put(f3163, new C1159(this));
        map.put(f3162, new C1156(this));
        map.put(f3161, new C1137(this));
        map.put(f3164, new C1130(this));
        map.put(f3160, new C1115(this));
        map.put(f3159, new C1097(this));
        map.put(f3158, new C1096(this));
        map.put(f3157, new C1088(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00db  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1602236458:
                b = !str.equals(f3150) ? (byte) -1 : (byte) 6;
                break;
            case -1251618628:
                if (str.equals(f3139)) {
                    b = 17;
                    break;
                }
                break;
            case -921117961:
                if (str.equals(f3155)) {
                    b = 1;
                    break;
                }
                break;
            case -869710636:
                if (str.equals(f3156)) {
                    b = 0;
                    break;
                }
                break;
            case -513187163:
                if (str.equals(f3154)) {
                    b = 2;
                    break;
                }
                break;
            case -416101408:
                if (str.equals(f3149)) {
                    b = 7;
                    break;
                }
                break;
            case -371244199:
                if (str.equals(f3152)) {
                    b = 4;
                    break;
                }
                break;
            case -352872024:
                if (str.equals(f3144)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case -305846637:
                if (str.equals(f3141)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case -221039695:
                if (str.equals(f3142)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case -174936018:
                if (str.equals(f3145)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 2115:
                if (str.equals(f3147)) {
                    b = 9;
                    break;
                }
                break;
            case 296803428:
                if (str.equals(f3143)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 544981520:
                if (str.equals(f3138)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 604162924:
                if (str.equals(f3148)) {
                    b = 8;
                    break;
                }
                break;
            case 650412337:
                if (str.equals(f3151)) {
                    b = 5;
                    break;
                }
                break;
            case 753858215:
                if (str.equals(f3140)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 769047372:
                if (str.equals(f3146)) {
                    b = 10;
                    break;
                }
                break;
            case 1443881784:
                if (str.equals(f3153)) {
                    b = 3;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return ChartboostActivity.class;
            case 1:
                return CBImpressionActivity.class;
            case 2:
                return Chartboost.class;
            case 3:
                return CBInPlay.class;
            case 4:
                return Chartboost.CBMediation.class;
            case 5:
                return MediationModel.class;
            case 6:
                return C1087.class;
            case 7:
            case 8:
                return com.chartboost.sdk.legacy.CBImpressionActivity.class;
            case 9:
                return Ad.class;
            case 10:
                return Interstitial.class;
            case 11:
                return Rewarded.class;
            case 12:
                return AdCallback.class;
            case 13:
                return DismissibleAdCallback.class;
            case 14:
                return InterstitialCallback.class;
            case 15:
                return RewardedCallback.class;
            case 16:
                return StartCallback.class;
            case 17:
            case 18:
                return com.chartboost.sdk.view.CBImpressionActivity.class;
            default:
                return null;
        }
    }
}
