package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.StringFog;
import io.ktor.util.date.GMTDateParser;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ξ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0523 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final /* synthetic */ C1341 f1233;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ Activity f1234;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ Application f1235;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ String f1236;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ String f1237;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ISAdQualityConfig f1238;

    public C0523(C1341 c1341, ISAdQualityConfig iSAdQualityConfig, String str, String str2, Application application, Activity activity) {
        this.f1233 = c1341;
        this.f1238 = iSAdQualityConfig;
        this.f1237 = str;
        this.f1236 = str2;
        this.f1235 = application;
        this.f1234 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        try {
            String userId = this.f1238.getUserId();
            C1341 c1341 = this.f1233;
            ISAdQualityLogLevel logLevel = this.f1238.getLogLevel();
            synchronized (c1341) {
                c1341.f4051 = logLevel;
            }
            this.f1233.m11367();
            boolean zIsEmpty = TextUtils.isEmpty(this.f1237);
            if (zIsEmpty) {
                String strDecrypt = StringFog.decrypt("JhDACo1BkDIeJ9U0\n", "Z3SRf+wt+UY=\n");
                AbstractC0522.m10911(strDecrypt, strDecrypt, StringFog.decrypt("rZln3OYE6oeenmDPrxLvmozXacniAKaHgNc=\n", "5PcOqI9lhu4=\n") + this.f1236, true);
            } else {
                String strDecrypt2 = StringFog.decrypt("pA0zvVlbAzOcOiaD\n", "5WliyDg3akc=\n");
                AbstractC0522.m10911(strDecrypt2, strDecrypt2, StringFog.decrypt("v7Z4An/RXgiMsX8RNsdbFZ74cAZmkFkEj/g=\n", "9tgRdhawMmE=\n") + this.f1237, true);
            }
            C1268.m11306(this.f1235.getApplicationContext()).m11309();
            C1341.m11366(this.f1233, this.f1238.isTestMode());
            if (this.f1238.isTestMode()) {
                AbstractC0522.m10903(StringFog.decrypt("y+loel3jzejz3n1E\n", "io05DzyPpJw=\n"), StringFog.decrypt("acD0816qYmIfoIb5eMRLLEqhwdI3iEw1W6HR1GOMBTdb8tLweIBAfkrz09g2xQRje/fD02OXBTRX\n9c6dY4FWN3PuwtgqkFc2W6HR1HuIBSFbocLUZIdEMVrkwpw2xQ==\n", "PoGmvRfkJUM=\n"));
            }
            try {
                Class.forName(StringFog.decrypt("pMECwGj6E02q3EjzdOoZAJHOFdk=\n", "xa9msgeTd2M=\n"));
            } catch (Throwable unused) {
            }
            Activity activity = this.f1234;
            if (activity != null) {
                AbstractC1347.m11385(activity);
            } else {
                Application application = this.f1235;
                String str = AbstractC1347.f4092;
                if (application != null) {
                    AbstractC1347.m11379(application.getApplicationContext());
                }
            }
            if (zIsEmpty) {
                C1341.m11360(this.f1233).f408 = this.f1236;
            } else {
                C1341.m11360(this.f1233).f409 = this.f1237;
            }
            C1341.m11360(this.f1233).f405 = this.f1238.getInitializationSource();
            C1341.m11360(this.f1233).f404 = this.f1238.getCoppa();
            C1341.m11360(this.f1233).f403 = this.f1238.getDeviceIdType();
            if (this.f1238.getMetaData() != null) {
                C5052d0 c5052d0M11360 = C1341.m11360(this.f1233);
                Map<String, String> metaData = this.f1238.getMetaData();
                c5052d0M11360.f402.clear();
                if (metaData != null) {
                    c5052d0M11360.f402.putAll(metaData);
                }
                if (this.f1238.getMetaData().containsKey(StringFog.decrypt("qyONiWJwNCKtK4aUYnc+Orss\n", "3kLp+j0DUVE=\n"))) {
                    C1341.m11360(this.f1233).f400 = this.f1238.getMetaData().get(StringFog.decrypt("QDkGkdMEO39GMQ2M0wMxZ1A2\n", "NVhi4ox3Xgw=\n"));
                }
            }
            Context applicationContext = this.f1235.getApplicationContext();
            this.f1233.f4050 = applicationContext;
            C0856.f2326.m11042(applicationContext, !zIsEmpty ? this.f1237 : this.f1236);
            this.f1233.f4046 = new C1064(applicationContext);
            C1341 c13412 = this.f1233;
            c13412.f4044 = new C0982(applicationContext, c13412.f4049.f391, new String(new char[]{'B', '0', 'r', '1', GMTDateParser.SECONDS, 'W', '@', GMTDateParser.SECONDS, 'H', '3', 'r', 'e'}));
            AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
            C1341 c13413 = this.f1233;
            abstractC1094M11178.mo11200(applicationContext, c13413.f4046, c13413.f4049, new C0684(this), C1341.m11359(c13413));
            C1341 c13414 = this.f1233;
            C1341 c13415 = this.f1233;
            c13414.f4043 = new C0918(applicationContext, c13415.f4046, c13415.f4049.f392);
            String strM11003 = AbstractC0732.m11003(applicationContext);
            AbstractC1094 abstractC1094M111782 = AbstractC1094.m11178();
            C0683 c0683 = new C0683(this, strM11003);
            C1095 c1095 = (C1095) abstractC1094M111782;
            Handler handler = c1095.f3222;
            if (handler != null) {
                handler.post(new C1114(c1095, c0683));
            }
            AbstractC1094 abstractC1094M111783 = AbstractC1094.m11178();
            C0670 c0670 = new C0670(this);
            C1095 c10952 = (C1095) abstractC1094M111783;
            Handler handler2 = c10952.f3222;
            if (handler2 != null) {
                handler2.post(new C1129(c10952, c0670));
            }
            C1341.m11365(this.f1233, applicationContext);
            this.f1233.f4045 = new C0962(applicationContext, C1341.m11360(this.f1233), this.f1233.f4049, this.f1234 != null, strM11003, new C0643(this));
            if (!this.f1238.isUserIdSet()) {
                C1341.m11360(this.f1233).f401 = true;
                C0982 c0982 = new C0982(this.f1233.f4045.f2650, C0962.f2642, C0962.f2641);
                String str2 = C0962.f2639;
                String strM11154 = c0982.m11154(str2);
                if (TextUtils.isEmpty(strM11154)) {
                    strM11154 = UUID.randomUUID().toString();
                    c0982.m11155(str2, strM11154);
                }
                userId = strM11154;
            }
            if (this.f1233.m11371()) {
                this.f1233.f4045.m11140(new C0620(this));
            }
            this.f1233.f4045.m11139(new C0577(this));
            C0530 c0530 = new C0530(new C0574(this));
            C1341 c13416 = this.f1233;
            C1341 c13417 = this.f1233;
            c13416.f4048 = new C0617(c13417.f4043, c13417.f4045, strM11003, c0530, new C0544(this));
            C1341 c13418 = this.f1233;
            c13418.f4048.f1565.f3352 = new C0536(this);
            c13418.f4041 = new C0409(this.f1233.f4048);
            C1341 c13419 = this.f1233;
            c13419.f4040 = new C0800(c13419.f4045);
            AbstractC0522.m10908(StringFog.decrypt("9pXP+UJXfFjOotrH\n", "t/GejCM7FSw=\n"), StringFog.decrypt("Ij/dn6sP/jMCGOWovjG/LB8N7o+TFPh/DQPu248I82VL\n", "a2yc+/p6n18=\n") + this.f1233.f4049.f394);
            C1341 c134110 = this.f1233;
            Activity activity2 = this.f1234;
            c134110.m11376(activity2 != null ? activity2 : applicationContext, userId, true, false, true);
            C1341.m11363(this.f1233, applicationContext);
            C1341.m11364(this.f1233);
            C1341.m11362(this.f1233);
        } catch (Throwable th) {
            String strDecrypt3 = StringFog.decrypt("h+eO5UTKStqr4ZXrWoNZ3azy3MNlq0flt/SQ40KTA+eG3g==\n", "wpX8ijbqI7Q=\n");
            AbstractC1303.m11319(StringFog.decrypt("5gHPeYGb0RjeNtpH\n", "p2WeDOD3uGw=\n"), strDecrypt3, th, true, false, true);
            C1163 c1163 = this.f1233.f4042;
            c1163.m11258(c1163.f3430, ISAdQualityInitError.EXCEPTION_ON_INIT, strDecrypt3);
        }
    }
}
