package com.applovin.impl;

import android.app.Activity;
import androidx.exifinterface.media.ExifInterface;
import com.applovin.impl.f6;
import com.applovin.impl.u4;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.hermes.intl.Constants;
import com.facebook.internal.AnalyticsEvents;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class e6 extends k5 {
    private final com.applovin.impl.sdk.l g;

    public e6(com.applovin.impl.sdk.l lVar) {
        super("TaskInitializeSdk", lVar, true);
        this.g = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, r2 r2Var, Exception exc) {
        if (exc != null) {
            this.g.E().a("license_validation", exc);
        }
        this.g.s0().a(new v6(this.g, r2Var, exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.g.U().a(this.g.e().b());
    }

    private void f() {
        if (this.g.U().c()) {
            return;
        }
        Activity activityW0 = this.g.w0();
        if (activityW0 != null) {
            this.g.U().a(activityW0);
        } else {
            this.g.E().a(f2.K0, this.b + ":maybeInitializeAdapters()");
            this.g.s0().a(new u6(this.g, true, "initializeAdapters", new Runnable() { // from class: com.applovin.impl.e6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e();
                }
            }), f6.b.CORE, TimeUnit.SECONDS.toMillis(1L));
        }
    }

    private void g() {
        boolean zC = this.g.q0().c();
        Map mapP = this.g.B().p();
        Map mapM = this.g.B().M();
        String strA = zC ? this.g.B().f().a() : "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        String str = zC ? mapP.get("idfv") + " (use this for test devices)" : "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        x2 x2Var = new x2();
        x2Var.a().a("=====AppLovin SDK=====");
        x2Var.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.g.a(z4.P3)).a("Ad Review Version", j.b()).a("OM SDK Version", this.g.g0().c());
        x2Var.a("===Device Info===").a(com.moloco.sdk.acm.b.d, q7.d()).a("GAID", strA).a("App Set ID", str).a(ExifInterface.TAG_MODEL, mapP.get(DeviceRequestsHelper.DEVICE_INFO_MODEL)).a("Locale", mapP.get(Constants.LOCALE)).a("Emulator", mapP.get("sim")).a("Tablet", mapP.get("is_tablet"));
        x2Var.a("===App Info===").a("Application ID", mapM.get(CampaignEx.JSON_KEY_PACKAGE_NAME)).a("Target SDK", mapM.get("target_sdk"));
        x2Var.a("===SDK Settings===").a("SDK Key", this.g.k0()).a("Mediation Provider", this.g.X()).a("TG", p7.a(this.g)).a("MD", this.g.a(z4.t)).a("Test Mode On", Boolean.valueOf(this.g.u0().c())).a("Verbose Logging On", Boolean.valueOf(zC));
        x2Var.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(q0.a(a()));
        x2Var.a("===MAX Terms and Privcay Policy Flow===");
        v0 v0VarY = this.g.y();
        boolean zJ = v0VarY.j();
        x2Var.a("Enabled", Boolean.valueOf(zJ));
        if (zJ) {
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.g.w().getConsentFlowUserGeography();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyD = v0VarY.d();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography2 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            String str2 = "Other";
            x2Var.a("Consent Flow Geography", consentFlowUserGeography == consentFlowUserGeography2 ? "GDPR" : consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN);
            if (q7.c(this.g)) {
                if (consentFlowUserGeographyD == consentFlowUserGeography2) {
                    str2 = "GDPR";
                } else if (consentFlowUserGeography != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) {
                    str2 = "None";
                }
                x2Var.a("Debug User Geography", str2);
            }
        }
        x2Var.a("Privacy Policy URI", v0VarY.f()).a("Terms of Service URI", v0VarY.h());
        x2Var.a("===CMP (CONSENT MANAGEMENT PLATFORM)===").a(this.g.t0().i());
        x2Var.a();
        com.applovin.impl.sdk.p.g("AppLovinSdk", x2Var.toString());
    }

    private void h() {
        Long l = (Long) this.g.a(z4.y);
        if (l.longValue() < 0) {
            return;
        }
        Boolean bool = (Boolean) c5.a(b5.i, Boolean.FALSE, com.applovin.impl.sdk.l.p());
        Boolean bool2 = (Boolean) this.g.a(z4.z);
        if (!bool.booleanValue() || bool2.booleanValue()) {
            this.g.P().a(l.longValue()).a(this.g.s0().a("lv_task"), new u4.b() { // from class: com.applovin.impl.e6$$ExternalSyntheticLambda1
                @Override // com.applovin.impl.u4.b
                public final void a(boolean z, Object obj, Object obj2) {
                    this.f$0.a(z, (r2) obj, (Exception) obj2);
                }
            });
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        com.applovin.impl.sdk.p pVar;
        String str;
        StringBuilder sbAppend;
        String str2 = AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Initializing AppLovin SDK v" + AppLovinSdk.VERSION + "...");
        }
        try {
            this.g.I().b(a());
            this.g.I().e(a());
            this.g.s0().a((k5) new l5(this.g), f6.b.OTHER);
            this.g.B().a0();
            this.g.n0().c();
            this.g.z().l();
            if (q7.c(this.g)) {
                this.g.a();
            }
            this.g.Z0();
            g();
            f();
            this.g.a(true);
            h();
            this.g.h0().b();
            this.g.l().maybeFireAppKilledWhilePlayingAdPostback();
            if (((Boolean) this.g.a(z4.E2)).booleanValue()) {
                this.g.Z().maybeFireAppKilledWhilePlayingMediatedAdPostback();
            }
            this.g.G().maybeTrackAppOpenEvent();
            this.g.A().a();
            if (((Boolean) this.g.a(z4.R2)).booleanValue()) {
                this.g.z0().b();
            }
            if (((Boolean) this.g.a(z4.Z0)).booleanValue()) {
                this.g.i().b();
            } else {
                this.g.i().g();
            }
            if (this.g.W().g() || (((Boolean) this.g.a(t3.w7)).booleanValue() && q7.c(this.g) && this.g.I0())) {
                this.g.W().e();
            }
            this.g.g0().i();
        } catch (Throwable th) {
            try {
                com.applovin.impl.sdk.p.c("AppLovinSdk", "Failed to initialize SDK!", th);
                this.g.a(false);
                a(th);
                if (((Boolean) this.g.a(z4.i)).booleanValue()) {
                    this.g.h0().a();
                }
                if (((Boolean) this.g.a(z4.h)).booleanValue()) {
                    this.g.V0();
                }
                this.g.g0().i();
                if (!com.applovin.impl.sdk.p.a()) {
                    return;
                }
                pVar = this.c;
                str = this.b;
                sbAppend = new StringBuilder().append("AppLovin SDK ").append(AppLovinSdk.VERSION).append(" initialization ");
                if (!this.g.D0()) {
                }
            } catch (Throwable th2) {
                this.g.g0().i();
                if (com.applovin.impl.sdk.p.a()) {
                    com.applovin.impl.sdk.p pVar2 = this.c;
                    String str3 = this.b;
                    StringBuilder sbAppend2 = new StringBuilder("AppLovin SDK ").append(AppLovinSdk.VERSION).append(" initialization ");
                    if (!this.g.D0()) {
                        str2 = "failed";
                    }
                    pVar2.a(str3, sbAppend2.append(str2).append(" in ").append(System.currentTimeMillis() - jCurrentTimeMillis).append("ms").toString());
                }
                throw th2;
            }
        }
        if (com.applovin.impl.sdk.p.a()) {
            pVar = this.c;
            str = this.b;
            sbAppend = new StringBuilder().append("AppLovin SDK ").append(AppLovinSdk.VERSION).append(" initialization ");
            if (!this.g.D0()) {
                str2 = "failed";
            }
            pVar.a(str, sbAppend.append(str2).append(" in ").append(System.currentTimeMillis() - jCurrentTimeMillis).append("ms").toString());
        }
    }
}
