package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.ISAdQualityMediationNetwork;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｲ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1341 extends IronSourceAdQuality {

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static C1341 f4037;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public C0800 f4040;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public C0409 f4041;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public C0918 f4043;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public C0982 f4044;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public C0962 f4045;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public C1064 f4046;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public ISAdQualityAdListener f4047;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public C0617 f4048;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public Context f4050;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public ISAdQualityConfig f4057;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f4039 = StringFog.decrypt("GlCNcva/gIoiZ5hM\n", "WzTcB5fT6f4=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f4038 = StringFog.decrypt("nHrpzAD8\n", "7xWGoWydIlk=\n");

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C5052d0 f4058 = new C5052d0();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public boolean f4056 = false;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public boolean f4055 = false;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public boolean f4054 = false;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public boolean f4053 = false;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public boolean f4052 = false;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public ISAdQualityLogLevel f4051 = ISAdQualityLogLevel.INFO;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public final C1163 f4042 = new C1163(new C0697(this));

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final C5045b f4049 = new C5045b();

    static {
        StringFog.decrypt("ua1Pez/VMSm4vlg7JMgVN6yeXHAl0m4=\n", "3NsqFUumVEc=\n");
        f4037 = null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static boolean m11359(C1341 c1341) {
        boolean z;
        synchronized (c1341) {
            z = c1341.f4053;
        }
        return z;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static C5052d0 m11360(C1341 c1341) {
        C5052d0 c5052d0;
        synchronized (c1341) {
            c5052d0 = c1341.f4058;
        }
        return c5052d0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m11363(C1341 c1341, Context context) {
        c1341.getClass();
        try {
            context.registerReceiver(new C1361(), new IntentFilter(StringFog.decrypt("PnSbNM1dBbQ2dIsjzEBP+zxulinMGiPbC066FPtrItIeVLgD5g==\n", "Xxr/RqI0YZo=\n")), null, AbstractC5073n.f499);
        } catch (Throwable th) {
            String str = f4039;
            AbstractC0522.m10910(str, str, StringFog.decrypt("XgfAY6G6rup3Rttqo7f96n0UiW2lqvr7ah+JfaG96/duA9s=\n", "GGapD8Tejp4=\n"), th, null, true);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11366(C1341 c1341, boolean z) {
        synchronized (c1341) {
            c1341.f4053 = z;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void changeUserId(String str) {
        C5052d0 c5052d0;
        try {
            if (m11378(str)) {
                synchronized (this) {
                    try {
                        c5052d0 = this.f4058;
                    } catch (Exception e) {
                        e = e;
                    }
                }
                boolean zEquals = str.equals(c5052d0.m10776());
                boolean z = !zEquals;
                boolean zMo11299 = AbstractC1240.m11298().mo11299();
                if (!zEquals && zMo11299) {
                    C0962 c0962 = this.f4045;
                    c0962.getClass();
                    AbstractC5073n.m10816(new C1079(c0962));
                }
                m11376(this.f4050, str, z, true, zMo11299);
                return;
            }
            return;
        } catch (Exception e2) {
            e = e2;
        }
        AbstractC1303.m11319(f4039, AbstractC0542.m10928("5J0QCQw1udvVmwsIGTW/zcSdKwJe\n", "oe9iZn4Vyr4=\n", new StringBuilder(), str), e, true, false, true);
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void initialize(Context context, String str) throws Throwable {
        initialize(context, str, null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void initializeWithGameId(Context context, String str) throws Throwable {
        initializeWithGameId(context, str, null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void sendCustomMediationRevenue(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        boolean z;
        synchronized (this) {
            z = this.f4054;
        }
        if (z) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("MKspvPhwkdEdrmf4+SOW2x7qKv7oOYPAGqUpu/41lNEdvyK7oXCr5zKuFu7tPIvACuoU38dwldUA\n6jTz+SSG2wSkaQ==\n", "c8pHm4xQ4rQ=\n"));
            return;
        }
        if (!m11370()) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("t6/b9P6jG66aqpWw//AcpJnu2Lbu6gm/naHb8/jmHq6au9Dzp6MhmLWq5Kbr7wG/je7ml8GjAbjU\noNqnquoGooCn1L/j+Q2v2g==\n", "9M6104qDaMs=\n"));
            return;
        }
        this.f4041.getClass();
        if (iSAdQualityCustomMediationRevenue != null && iSAdQualityCustomMediationRevenue.getMediationNetwork() == ISAdQualityMediationNetwork.LEVEL_PLAY && iSAdQualityCustomMediationRevenue.getCustomData() != null && iSAdQualityCustomMediationRevenue.getCustomData().length() > 0) {
            C0409 c0409 = this.f4041;
            c0409.getClass();
            AbstractC5073n.m10819(new C0412(c0409, iSAdQualityCustomMediationRevenue));
            return;
        }
        C0409 c04092 = this.f4041;
        c04092.getClass();
        if (iSAdQualityCustomMediationRevenue != null) {
            if (iSAdQualityCustomMediationRevenue.getRevenue() < 0.0d) {
                AbstractC0522.m10903(C0409.f918, StringFog.decrypt("oE/fJsaUt9yNSpFix8ew1o4O3GTW3aXNikHfIcDRstyNW9Q7ksahz4ZAxGSSx6zWlkLVIdDR5NeM\nQJxv19OlzYpY1A==\n", "4y6xAbK0xLk=\n"));
                return;
            }
            ISAdQualityMediationNetwork mediationNetwork = iSAdQualityCustomMediationRevenue.getMediationNetwork();
            if (mediationNetwork == null || TextUtils.isEmpty(C0409.m10873(mediationNetwork))) {
                AbstractC0522.m10903(C0409.f918, StringFog.decrypt("aHVbFvyylAVFcBVS/eGTD0Y0WFTs+4YUQntbEfr3kQVFYVALqP+OE1h9W1ao/4IEQnVBWOf8xw5O\nYEJe+vk=\n", "KxQ1MYiS52A=\n"));
                return;
            }
            ISAdQualityAdType adType = iSAdQualityCustomMediationRevenue.getAdType();
            if (adType != ISAdQualityAdType.INTERSTITIAL && adType != ISAdQualityAdType.VIDEO && adType != ISAdQualityAdType.REWARDED_VIDEO && adType != ISAdQualityAdType.REWARDED && (iSAdQualityCustomMediationRevenue.getMediationNetwork() != ISAdQualityMediationNetwork.LEVEL_PLAY || iSAdQualityCustomMediationRevenue.getCustomData() == null || iSAdQualityCustomMediationRevenue.getCustomData().length() <= 0)) {
                AbstractC0522.m10903(C0409.f918, StringFog.decrypt("KjLzWeWQ8RIHN70d5MP2GARz8Bv12eMDADzzXuPV9BIHJvhEscP3Bxk87wr01KIWDXPpB+HV8VcI\nIfhe+N72Ehsg6Rfl2eMbRXPrF/XV7VtJIfgJ8MLmEg1z6xf11e1XCD35XuPV9RYbN/ga\n", "aVOdfpGwgnc=\n"));
                return;
            }
            AbstractC5073n.m10820(new C0417(c04092, iSAdQualityCustomMediationRevenue), ((C1095) AbstractC1094.m11178()).f2634 != null ? r6.f3362.optInt(StringFog.decrypt("wAqs9w==\n", "o2fek9horoo=\n"), 3000) : 3000);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setAdListener(ISAdQualityAdListener iSAdQualityAdListener) {
        boolean z;
        synchronized (this) {
            z = this.f4054;
        }
        if (z) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("BfaXZ2Z3PBUyt5gkMjsmAzLylyVgd2JQD8S4JEMiLhwv44BgQRMEUDH2imBhPzoEIviOLjw=\n", "Rpf5QBJXT3A=\n"));
        } else {
            this.f4047 = iSAdQualityAdListener;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setConfig(ISAdQualityConfig iSAdQualityConfig) {
        boolean z;
        synchronized (this) {
            z = this.f4054;
        }
        if (z) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("MrBOGBYR7W0F8UNQDFf3b1H8AHYxcPpZBLBMVhZIvls1mgBIA0K+exmkVFsNRvAm\n", "cdEgP2Ixngg=\n"));
        } else if (m11372()) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("3OA7+zM92+XroTazKXvB57+sdZUUXMzR6uA5tTNkiNPbynW1ND3J7O3kNLg+PcHu9vU8vSt00uX7\nrw==\n", "n4FV3EcdqIA=\n"));
        } else {
            this.f4057 = iSAdQualityConfig;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setMetaData(String str, String str2) {
        boolean z;
        try {
            synchronized (this) {
                z = this.f4054;
            }
            if (z) {
                AbstractC0522.m10903(f4039, StringFog.decrypt("OhrvLnmO1y8NW+xsec+ELhgP4Ckgju0ZOB/QfGzCzT4AW9JNRo7TKwpb8mF42sAlDhWv\n", "eXuBCQ2upEo=\n"));
                return;
            }
            if (!m11370()) {
                String str3 = f4039;
                String strDecrypt = StringFog.decrypt("bFzI+VZ3qo4VWtOwT2u4llxJ2PlyUZieZEbctVJ2oNpmd/b5WWe/lUdWnbpabrWTW1Sd/khnrbdQ\nR9ydWna43Q==\n", "NTO92TsC2fo=\n");
                if (AbstractC0522.m10905()) {
                    Log.w(AbstractC0522.m10907(str3), strDecrypt);
                    return;
                } else {
                    if (AbstractC0522.m10906().shouldPrintLog(ISAdQualityLogLevel.WARNING)) {
                        Log.w(AbstractC0522.m10907(str3), strDecrypt);
                        return;
                    }
                    return;
                }
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (!AbstractC0546.f1373.contains(str)) {
                    if (AbstractC0546.m10929(m11373().f402, str)) {
                        AbstractC0522.m10903(f4039, StringFog.decrypt("kka92NjopeSAV6i9nQ==\n", "4SPJlb2cxKA=\n") + str + StringFog.decrypt("dXbjVjin5ug2LqYOdOKrqTkzrgM+p+apITXj\n", "VVrDakrCgok=\n") + 5 + StringFog.decrypt("oJ9sXubeRUr0kylc5pJUTvPcKWPgkE5Z6ZxuCuqbVUqglmhe5t5XSuyHbAQ=\n", "gPIJKof+ISs=\n"));
                        return;
                    } else if (!AbstractC0806.m11025(str, 64) || !AbstractC0806.m11025(str2, 64)) {
                        AbstractC0522.m10903(f4039, StringFog.decrypt("IIopYF9QWZ8ymzwFGg==\n", "U+9dLTokONs=\n") + str + StringFog.decrypt("Ll8pg8lNl4ltB2zbhQjayHobbJ/XTZ2Pehsp0N0IkYd6GynL003Tg2sKKd7VTNOcZhYpydpEho0u\nAGHQzkSXyGwWKd3eXISNax0p\n", "DnMJv7so8+g=\n") + 1 + StringFog.decrypt("qTMLaDY=\n", "iVJlDBZ9r5E=\n") + 64 + StringFog.decrypt("5iyFWAFrOZ2jPZ4X\n", "xk/tOXMKWuk=\n"));
                        return;
                    }
                }
                C5052d0 c5052d0M11373 = m11373();
                if (str == null) {
                    c5052d0M11373.getClass();
                } else if (str2 == null) {
                    c5052d0M11373.f402.remove(str);
                } else {
                    c5052d0M11373.f402.put(str, str2);
                }
                if (StringFog.decrypt("RL4Y/Gcf/f5CthPhZxj35lSx\n", "Md98jzhsmI0=\n").equals(str)) {
                    m11373().f400 = str2;
                }
            }
        } catch (Exception e) {
            AbstractC1303.m11319(f4039, AbstractC0542.m10928("VbllWWAMRB1kv35YdQxaHWSqN1JzWFZY\n", "EMsXNhIsN3g=\n", new StringBuilder(), str), e, true, false, true);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setSegment(ISAdQualitySegment iSAdQualitySegment) {
        boolean z;
        synchronized (this) {
            z = this.f4054;
        }
        if (z) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("VQafG4cy0N5iR4JZlH/G1WJH3By6QeLfRxKQUJpm2ptFI7ochHPQm2UPhEiXfdTVOA==\n", "FmfxPPMSo7s=\n"));
        } else {
            AbstractC5073n.m10819(new C1360(this, iSAdQualitySegment));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void setUserConsent(boolean z) {
        C5052d0 c5052d0;
        synchronized (this) {
            c5052d0 = this.f4058;
        }
        c5052d0.f406 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final synchronized void shutdown() {
        m11377(false);
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final synchronized void m11367() {
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final synchronized void m11368() {
        if (m11369()) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("e8D14l3SwkNMgfKrXZfDSFnNu7FMgcUGVc7/oAnfkW9r4P+UXJPdT0zYu5ZtuZFRWdK7tkGHxUJX\n1vXr\n", "OKGbxSnysSY=\n"));
        } else if (m11370()) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("4hnHxedFZnyPBdrFokRtacNMwNS0QiNlwAjRkaVTZWfdCZTYqV93Yc4A3cuuWGQp\n", "r2y0scc2Awg=\n"));
        } else {
            this.f4052 = true;
        }
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final synchronized boolean m11369() {
        return this.f4054;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final synchronized boolean m11370() {
        return this.f4056;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized boolean m11371() {
        return this.f4052;
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void initialize(Context context, String str, ISAdQualityConfig iSAdQualityConfig) throws Throwable {
        if (context instanceof Application) {
            m11375((Application) context, (Activity) null, str, (String) null, iSAdQualityConfig);
            return;
        }
        if (context != null && (context.getApplicationContext() instanceof Application)) {
            m11375((Application) context.getApplicationContext(), (Activity) null, str, (String) null, iSAdQualityConfig);
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            m11375(activity.getApplication(), activity, str, (String) null, iSAdQualityConfig);
        } else {
            String strDecrypt = StringFog.decrypt("urrhjm1PlMaandm5eHHbw52A1INdVpzQlsnDhVJOkNKHycGYWxqY34CdgIhZGprM053ZmlkatMmH\ngNaDSEPa64OZzINfW4HDnIc=\n", "8+mg6jw69ao=\n");
            AbstractC0522.m10903(f4039, strDecrypt);
            this.f4042.m11258(iSAdQualityConfig != null ? iSAdQualityConfig.getAdQualityInitListeners() : null, ISAdQualityInitError.EXCEPTION_ON_INIT, strDecrypt);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public final void initializeWithGameId(Context context, String str, ISAdQualityConfig iSAdQualityConfig) throws Throwable {
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (context instanceof Application) {
            m11375((Application) context, (Activity) null, (String) null, str2, iSAdQualityConfig);
            return;
        }
        if (context != null && (context.getApplicationContext() instanceof Application)) {
            m11375((Application) context.getApplicationContext(), (Activity) null, (String) null, str2, iSAdQualityConfig);
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            m11375(activity.getApplication(), activity, (String) null, str2, iSAdQualityConfig);
        } else {
            String strDecrypt = StringFog.decrypt("ifeYNg85raCp0KABGgfipa7NrTs/IKW2pYS6PTA4qbS0hLggOWyhubPQ+TA7bKOq4NCgIjtsja+0\nza87KjXjjbDUtTs9Lbilr8o=\n", "wKTZUl5MzMw=\n");
            AbstractC0522.m10903(f4039, strDecrypt);
            this.f4042.m11258(iSAdQualityConfig != null ? iSAdQualityConfig.getAdQualityInitListeners() : null, ISAdQualityInitError.EXCEPTION_ON_INIT, strDecrypt);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11364(C1341 c1341) {
        synchronized (c1341) {
            c1341.f4056 = true;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized boolean m11372() {
        return this.f4055;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized C5052d0 m11373() {
        return this.f4058;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:89:0x012e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11375(android.app.Application r11, android.app.Activity r12, java.lang.String r13, java.lang.String r14, com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.C1341.m11375(android.app.Application, android.app.Activity, java.lang.String, java.lang.String, com.ironsource.adqualitysdk.sdk.ISAdQualityConfig):void");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m11362(C1341 c1341) {
        synchronized (c1341) {
            c1341.f4055 = false;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static C1341 m11361() {
        synchronized (C1341.class) {
            if (f4037 == null) {
                f4037 = new C1341();
            }
        }
        return f4037;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11377(boolean z) {
        String str;
        String str2;
        C0852 c0852;
        try {
        } catch (Exception e) {
            AbstractC1303.m11319(f4039, StringFog.decrypt("NVVAfMpj0ToFU0Z61iSCNh9QXA==\n", "cCcyE7hDolI=\n"), e, true, false, true);
        }
        if (m11369()) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("ZsKvlHse5qpG5ZejbiCnsU7izpFGGeKnS+jOg0Ie86JA5oDe\n", "L5Hu8Cprh8Y=\n"));
            return;
        }
        if (!m11370()) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("Oi+OtcBZLlAaCLaC1WdvSxIP77/0WipOUxWhuOVFLlAaBqq1sQFvUhxcobT0SG9IHFy8ueRYK1ME\nEuE=\n", "c3zP0ZEsTzw=\n"));
            return;
        }
        String strDecrypt = StringFog.decrypt("SIergtZDNbtooJPG1HIf93a1mcb0XiGjZbudiA==\n", "AdTq5oc2VNc=\n");
        if (z) {
            strDecrypt = strDecrypt + StringFog.decrypt("8GCqSmYEMo2Bc7lJYlAKyaBquVFtSwGE\n", "0AbYJQskc+k=\n");
        }
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = "fnNkBqvB\n";
            str2 = "DRYWcM6z0Gg=\n";
        } else {
            str = "E4Zh\n";
            str2 = "YOIKbsrA5mk=\n";
        }
        try {
            jSONObject.put(StringFog.decrypt("uw==\n", "yJAo17v59O4=\n"), StringFog.decrypt(str, str2));
        } catch (JSONException unused) {
        }
        this.f4045.m11141(StringFog.decrypt("KvowsHY=\n", "XopvxAUXX5o=\n"), jSONObject);
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        String str3 = f4038;
        C1095 c1095 = (C1095) abstractC1094M11178;
        if (str3 != null) {
            c0852 = (C0852) c1095.mo11194().get(str3);
        } else {
            c1095.getClass();
            c0852 = null;
        }
        String str4 = c0852 != null ? c0852.f2313 : null;
        if (!TextUtils.isEmpty(str4)) {
            strDecrypt = strDecrypt + StringFog.decrypt("xnb2ORzMdrqHcvAjTsw=\n", "5gGfTXTsBN8=\n") + str4;
        }
        AbstractC0522.m10908(f4039, strDecrypt);
        C1163 c1163 = this.f4042;
        c1163.m11258(c1163.f3430, ISAdQualityInitError.AD_QUALITY_SDK_WAS_SHUTDOWN, strDecrypt);
        this.f4054 = true;
        this.f4042.f3425 = true;
        AbstractC1094.m11178().mo11180();
        C1268.m11306(this.f4050).m11308();
        this.f4048.m10953();
        C1064 c1064 = this.f4046;
        C1007 c1007 = c1064.f3131;
        c1007.f2926.unregisterReceiver(c1007);
        c1064.f3130 = true;
        this.f4045.m11130();
        C0856.f2326.m11041();
        C0904.m11060();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m11378(String str) {
        boolean z;
        synchronized (this) {
            z = this.f4054;
        }
        if (z) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("2my7/WcVAN/4Y7K/M0AQ0ustvL4zGEP+ykyxi2ZUD97tdPWJV35DwPh+9al7QBfT9nq79A==\n", "mQ3V2hM1Y7c=\n"));
            return false;
        }
        if (!m11370()) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("UCk+hUYsVdcpLyXMXzBHz2A8LoViCmfHWDMqyUItX4NaAgCFSTxAzHsja8ZKNUrKZyFrgkgxR81u\nIx7WTitvxy4=\n", "CUZLpStZJqM=\n"));
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        AbstractC0522.m10903(f4039, StringFog.decrypt("mTIdgVn+CuL3Pg6BT+wBt6N3CMQM4xr8u3cF0wzoAuCjLg==\n", "11dqoSyNb5A=\n"));
        return false;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11376(Context context, String str, boolean z, boolean z2, boolean z3) {
        C5052d0 c5052d0;
        synchronized (this) {
            c5052d0 = this.f4058;
        }
        String strM10776 = c5052d0.m10776();
        m11373().m10777(str);
        if (str == null) {
            AbstractC0522.m10903(f4039, StringFog.decrypt("eFERQMrMHYJOZjEv0akdnk4jLXr0gRPXbW8mbuuIHZpcaCYv65hPkh13LC/ojE6EHWJjefmBVJMd\nbSxhtYNIm1EjNnz9nx2+eSM3YLikbrZZUjZu9IRJjh1QB0S2\n", "PQNDD5jtPfc=\n"));
        } else if (str.equals(StringFog.decrypt("xKHUgYBiQ1SItsKAxXxMXdE=\n", "pc+t9egLLTM=\n"))) {
            AbstractC0522.m10903(f4039, AbstractC0701.m10990("VxvbuqWUcDR9PK6HkpUlHnsn7tWD3TVNdizvlILZJE1nOuyH1/wUTQ==\n", "EkmJ9fe1UG0=\n", new StringBuilder(), str).append(StringFog.decrypt("92HF9vGtEvf5LPTx8ewS56skte777BHzqjK1+7S5D/uoNPC64b8E4PkI0bryoxOyvCD28rS5Ever\nYeH1tIUy070Q4Pv4pRXr+RLR0bo=\n", "2UGVmpTMYZI=\n")).toString());
        } else {
            String str2 = f4039;
            AbstractC0522.m10911(str2, str2, AbstractC0542.m10928("TwOOYeW2IeJyPY5yqZYG2jY/v1jligHGZEyyV+WWAZk2\n", "Fmz7E8X/cqM=\n", new StringBuilder(), str), true);
        }
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        C0378 c0378 = new C0378(this, z, context, z2, strM10776, z3);
        C1095 c1095 = (C1095) abstractC1094M11178;
        Handler handler = c1095.f3222;
        if (handler != null) {
            handler.post(new C1148(c1095, c0378));
        }
        JSONObject jSONObjectM11374 = m11374();
        if (jSONObjectM11374 != null) {
            AbstractC1094 abstractC1094M111782 = AbstractC1094.m11178();
            C5052d0 c5052d0M11373 = m11373();
            C1095 c10952 = (C1095) abstractC1094M111782;
            c10952.f3207 = 0L;
            c10952.f3206 = c5052d0M11373;
            c10952.mo11119(jSONObjectM11374);
            c10952.m11206();
            c10952.m11202();
            return;
        }
        AbstractC1094.m11178().mo11199(context, m11373(), true);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m11374() {
        C5052d0 c5052d0;
        synchronized (this) {
            c5052d0 = this.f4058;
        }
        ConcurrentHashMap concurrentHashMap = c5052d0.f402;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(StringFog.decrypt("oi6qsL0VYo2cKLeAtg==\n", "w0rb79R7C/k=\n"))) {
            return null;
        }
        try {
            return new JSONObject((String) concurrentHashMap.get(StringFog.decrypt("uamOoXDfA4+Hr5ORew==\n", "2M3//hmxavs=\n")));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11365(C1341 c1341, Context context) {
        String strM11154 = c1341.f4044.m11154(StringFog.decrypt("0BOnbeOJ1B3wGQ==\n", "uX3TQ5Dsp24=\n"));
        if (TextUtils.isEmpty(strM11154)) {
            return;
        }
        String strDecrypt = StringFog.decrypt("56nFBO597wz49c8RpXvsQfK1xQvya+cM4A==\n", "k9ukZ4sfjm8=\n");
        String strDecrypt2 = StringFog.decrypt("L/wIo5otnjU58BWrgmGHJzLyC7eCJdA1\n", "XJNnzvZMs0Y=\n");
        Context applicationContext = context.getApplicationContext();
        C0525 c0525 = new C0525(applicationContext, strDecrypt);
        C0591 c0591 = new C0591(AbstractC0554.f1394, applicationContext.getPackageName(), AbstractC0466.m10890(applicationContext), strDecrypt2);
        try {
            c0525.m10921(StringFog.decrypt("KhAJ4Mq3lKwKGg==\n", "Q359zrnS598=\n"), c0591.m10938(strM11154));
        } catch (Throwable unused) {
        }
        c1341.f4044.m11153(StringFog.decrypt("qEe01yvO+FWITQ==\n", "wSnA+ViriyY=\n"));
    }
}
