package com.applovin.impl;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.adview.AppLovinFullscreenImmersiveActivity;
import com.applovin.impl.adview.a;
import com.applovin.impl.adview.e;
import com.applovin.impl.f6;
import com.applovin.impl.j0;
import com.applovin.impl.p0;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.j;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u4;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bouncycastle.i18n.ErrorBundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class y1 implements AppLovinBroadcastManager.Receiver, a.b {
    protected int A;
    protected boolean B;
    private ContentObserver C;
    private Float D;
    protected AppLovinAdClickListener E;
    protected AppLovinAdDisplayListener F;
    protected AppLovinAdVideoPlaybackListener G;
    protected j7 H;
    protected j7 I;
    protected boolean J;
    private final j0 K;
    private boolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.ad.b f5129a;
    protected final com.applovin.impl.sdk.l b;
    protected final com.applovin.impl.sdk.p c;
    protected Activity d;
    private final int e;
    private final Handler f;
    private final com.applovin.impl.b g;
    private final j.a h;
    private AppLovinAdView i;
    protected com.applovin.impl.adview.k j;
    protected final com.applovin.impl.adview.g k;
    protected final com.applovin.impl.adview.g l;
    protected final long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f5130n;
    private final AtomicBoolean o;
    private boolean p;
    protected long q;
    protected long r;
    private boolean s;
    protected boolean t;
    protected int u;
    protected boolean v;
    private int w;
    private final ArrayList x;
    protected int y;
    protected int z;

    class a implements AppLovinAdDisplayListener {
        a() {
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            com.applovin.impl.sdk.p pVar = y1.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                y1.this.c.a("AppLovinFullscreenActivity", "Web content rendered");
            }
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            com.applovin.impl.sdk.p pVar = y1.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                y1.this.c.a("AppLovinFullscreenActivity", "Closing from WebView");
            }
            y1.this.a("web_view");
        }
    }

    class b implements j.a {
        b() {
        }

        @Override // com.applovin.impl.sdk.j.a
        public void a(int i) {
            y1 y1Var = y1.this;
            if (y1Var.A != com.applovin.impl.sdk.j.h) {
                y1Var.B = true;
            }
            com.applovin.impl.adview.b bVarF = y1Var.i.getController().f();
            if (bVarF == null) {
                com.applovin.impl.sdk.p pVar = y1.this.c;
                if (com.applovin.impl.sdk.p.a()) {
                    y1.this.c.k("AppLovinFullscreenActivity", "Unable to handle ringer mode change: no valid web view.");
                }
            } else if (com.applovin.impl.sdk.j.a(i) && !com.applovin.impl.sdk.j.a(y1.this.A)) {
                bVarF.a("javascript:al_muteSwitchOn();");
            } else if (i == 2) {
                bVarF.a("javascript:al_muteSwitchOff();");
            }
            y1.this.A = i;
        }
    }

    class c extends com.applovin.impl.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.l f5133a;

        c(com.applovin.impl.sdk.l lVar) {
            this.f5133a = lVar;
        }

        private boolean a(Activity activity) {
            return activity.getClass().getName().equals(q7.a(activity.getApplicationContext(), "AppLovinFullscreenActivity", this.f5133a));
        }

        @Override // com.applovin.impl.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (!y1.this.z() && a(activity)) {
                y1.this.d();
            }
        }

        @Override // com.applovin.impl.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (y1.this.z() && a(activity)) {
                y1.this.d();
            }
        }
    }

    class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.l f5134a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Handler handler, com.applovin.impl.sdk.l lVar) {
            super(handler);
            this.f5134a = lVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            Float fB = this.f5134a.q().b();
            if (fB == null || y1.this.D == null || fB.equals(y1.this.D)) {
                return;
            }
            String str = fB.floatValue() > y1.this.D.floatValue() ? "volume_up" : "volume_down";
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putDouble(jSONObject, "volume", fB.floatValue());
            y1.this.e("javascript:al_onVolumeChangedEvent('" + str + "'," + jSONObject + ");");
            y1.this.D = fB;
        }
    }

    class e extends com.applovin.impl.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u4 f5135a;

        e(u4 u4Var) {
            this.f5135a = u4Var;
        }

        @Override // com.applovin.impl.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity instanceof AppLovinFullscreenActivity) {
                this.f5135a.b(null);
                y1.this.b.e().b(this);
            }
        }
    }

    public interface g {
        void a(y1 y1Var);

        void a(String str, Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class h implements AppLovinAdClickListener, View.OnClickListener {
        private h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            y1.this.q = SystemClock.elapsedRealtime();
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            com.applovin.impl.sdk.p pVar = y1.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                y1.this.c.a("AppLovinFullscreenActivity", "Clicking through graphic");
            }
            v2.a(y1.this.E, appLovinAd);
            y1.this.z++;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y1 y1Var = y1.this;
            if (view != y1Var.k || !((Boolean) y1Var.b.a(z4.Z1)).booleanValue()) {
                com.applovin.impl.sdk.p pVar = y1.this.c;
                if (com.applovin.impl.sdk.p.a()) {
                    y1.this.c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
                    return;
                }
                return;
            }
            y1.f(y1.this);
            if (y1.this.f5129a.I0()) {
                y1.this.e("javascript:al_onCloseButtonTapped(" + y1.this.w + com.amazon.a.a.o.b.f.f4369a + y1.this.y + com.amazon.a.a.o.b.f.f4369a + y1.this.z + ");");
            }
            List listF = y1.this.f5129a.F();
            com.applovin.impl.sdk.p pVar2 = y1.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                y1.this.c.a("AppLovinFullscreenActivity", "Handling close button tap " + y1.this.w + " with multi close delay: " + listF);
            }
            if (listF == null || listF.size() <= y1.this.w) {
                y1.this.a("native_close_button");
                return;
            }
            y1.this.x.add(Long.valueOf(SystemClock.elapsedRealtime() - y1.this.q));
            List listD = y1.this.f5129a.D();
            if (listD != null && listD.size() > y1.this.w) {
                y1 y1Var2 = y1.this;
                y1Var2.k.a((e.a) listD.get(y1Var2.w));
            }
            com.applovin.impl.sdk.p pVar3 = y1.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                y1.this.c.a("AppLovinFullscreenActivity", "Scheduling next close button with delay: " + listF.get(y1.this.w));
            }
            y1.this.k.setVisibility(8);
            y1 y1Var3 = y1.this;
            y1Var3.a(y1Var3.k, ((Integer) listF.get(y1Var3.w)).intValue(), new Runnable() { // from class: com.applovin.impl.y1$h$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        }

        /* synthetic */ h(y1 y1Var, a aVar) {
            this();
        }
    }

    y1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.l lVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f = handler;
        this.m = SystemClock.elapsedRealtime();
        this.f5130n = new AtomicBoolean();
        this.o = new AtomicBoolean();
        this.q = -1L;
        this.w = 0;
        this.x = new ArrayList();
        this.y = 0;
        this.z = 0;
        this.A = com.applovin.impl.sdk.j.h;
        this.L = false;
        this.f5129a = bVar;
        this.b = lVar;
        this.c = lVar.Q();
        this.d = activity;
        this.e = bVar.R();
        this.E = appLovinAdClickListener;
        this.F = appLovinAdDisplayListener;
        this.G = appLovinAdVideoPlaybackListener;
        this.K = new j0(lVar);
        h hVar = new h(this, null);
        if (((Boolean) lVar.a(z4.p2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
        }
        if (((Boolean) lVar.a(z4.v2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.al_onPoststitialShow_evaluation_error"));
        }
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_shown"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_hidden"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_failure"));
        w1 w1Var = new w1(lVar.A0(), AppLovinAdSize.INTERSTITIAL, activity);
        this.i = w1Var;
        w1Var.setAdClickListener(hVar);
        this.i.setAdDisplayListener(new a());
        bVar.h().putString("ad_view_address", g8.a(this.i));
        this.i.getController().a(this);
        e2 e2Var = new e2(map, lVar);
        if (e2Var.c()) {
            this.j = new com.applovin.impl.adview.k(e2Var, activity);
        }
        lVar.l().trackImpression(bVar);
        List listF = bVar.F();
        if (bVar.r() >= 0 || listF != null) {
            com.applovin.impl.adview.g gVar = new com.applovin.impl.adview.g(bVar.p(), activity);
            this.k = gVar;
            gVar.setVisibility(8);
            gVar.setOnClickListener(hVar);
        } else {
            this.k = null;
        }
        com.applovin.impl.adview.g gVar2 = new com.applovin.impl.adview.g(e.a.WHITE_ON_TRANSPARENT, activity);
        this.l = gVar2;
        gVar2.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(view);
            }
        });
        if (bVar.P0()) {
            this.h = new b();
        } else {
            this.h = null;
        }
        this.g = new c(lVar);
        if (bVar.L0()) {
            this.D = lVar.q().b();
            this.C = new d(handler, lVar);
            activity.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI.buildUpon().appendPath("volume_music_speaker").build(), false, this.C);
        }
    }

    private void B() {
        if (this.h != null) {
            this.b.q().a(this.h);
        }
        if (this.g != null) {
            this.b.e().a(this.g);
        }
    }

    static /* synthetic */ int f(y1 y1Var) {
        int i = y1Var.w;
        y1Var.w = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        if (this.f5129a.R() <= this.e && !com.applovin.impl.d.d(this.d)) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.d("AppLovinFullscreenActivity", "Ad reshow timed out. Will attempt to bring existing ad activity to front.");
            }
            this.p = false;
            long jC = this.f5129a.c();
            if (jC > 0) {
                a(jC).a(u4.i, new u4.b() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda1
                    @Override // com.applovin.impl.u4.b
                    public final void a(boolean z, Object obj, Object obj2) {
                        this.f$0.a(z, (Void) obj, (Void) obj2);
                    }
                });
            } else {
                f("app_relaunch_reshow_timed_out");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        if (this.f5129a.v0().getAndSet(true)) {
            return;
        }
        this.b.s0().a((k5) new p6(this.f5129a, this.b), f6.b.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z() {
        return a() >= 0;
    }

    protected abstract void A();

    public abstract void a(ViewGroup viewGroup);

    public abstract void b(long j);

    protected boolean h() {
        return AppLovinAdType.INCENTIVIZED == this.f5129a.getType();
    }

    protected boolean i() {
        return this.d instanceof AppLovinFullscreenActivity;
    }

    protected void l() {
        if (!this.p && this.o.compareAndSet(false, true)) {
            v2.b(this.F, this.f5129a);
            this.b.J().b(this.f5129a);
            HashMap map = new HashMap();
            com.applovin.impl.sdk.ad.b bVar = this.f5129a;
            if (bVar != null) {
                CollectionUtils.putStringIfValid("source", bVar.v(), map);
                CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, h2.b(this.f5129a), map);
            }
            this.b.g().a(f2.G, this.f5129a, map);
        }
    }

    protected abstract void m();

    protected void n() {
        j7 j7Var = this.H;
        if (j7Var != null) {
            j7Var.d();
        }
    }

    protected void o() {
        j7 j7Var = this.H;
        if (j7Var != null) {
            j7Var.e();
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        action.hashCode();
        switch (action) {
            case "com.applovin.al_onPoststitialShow_evaluation_error":
                e();
                break;
            case "com.applovin.custom_intent_launch_failure":
            case "com.applovin.custom_intent_launch_success":
                a(action, map);
                break;
            case "com.applovin.external_redirect_success":
            case "com.applovin.external_redirect_failure":
                c(action, map);
                break;
            case "com.applovin.custom_tabs_failure":
            case "com.applovin.custom_tabs_hidden":
            case "com.applovin.custom_tabs_shown":
                b(action, map);
                break;
            case "com.applovin.render_process_gone":
                if (!this.t) {
                    f();
                    break;
                }
                break;
            case "com.applovin.preload_success":
            case "com.applovin.preload_failure":
                d(action, map);
                break;
        }
    }

    protected void p() {
        com.applovin.impl.adview.b bVarF;
        if (this.i == null || !this.f5129a.p0() || (bVarF = this.i.getController().f()) == null) {
            return;
        }
        this.K.a(bVarF, new f());
    }

    public void q() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "onBackPressed()");
        }
        if (this.L) {
            a("back_button");
        }
        if (this.f5129a.I0()) {
            e("javascript:onBackPressed();");
        }
    }

    public void r() {
        AppLovinAdView appLovinAdView = this.i;
        if (appLovinAdView != null) {
            ViewParent parent = appLovinAdView.getParent();
            this.i.destroy();
            this.i = null;
            if ((parent instanceof ViewGroup) && i()) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        m();
        l();
        this.E = null;
        this.F = null;
        this.G = null;
        this.d = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public void s() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "onPause()");
        }
        d("javascript:al_onAppPaused();");
        n();
    }

    public void t() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "onResume()");
        }
        d("javascript:al_onAppResumed();");
        o();
    }

    public void u() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "onStop()");
        }
    }

    public abstract void v();

    public abstract void w();

    protected void x() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "Setting ad fully watched");
        }
        this.J = true;
    }

    public boolean y() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        com.applovin.impl.sdk.p.h("AppLovinFullscreenActivity", "Dismissing on-screen ad due to " + str);
        try {
            a(str);
        } catch (Throwable th) {
            com.applovin.impl.sdk.p.c("AppLovinFullscreenActivity", "Failed to dismiss ad.", th);
            try {
                l();
            } catch (Throwable unused) {
            }
        }
    }

    private void f(final String str) {
        if (this.o.get()) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(str);
            }
        });
    }

    public AppLovinAdView b() {
        return this.i;
    }

    public void d(boolean z) {
        this.p = z;
    }

    public void e(String str) {
        a(str, 0L);
    }

    public boolean g() {
        return this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (z()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.d("AppLovinFullscreenActivity", "App relaunch detected with launcher activity. Will attempt to re-show the ad");
            }
            this.p = true;
            long jF = this.f5129a.f();
            if (jF < 0) {
                return;
            }
            a(new Runnable() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.j();
                }
            }, jF);
            return;
        }
        f("app_relaunch");
    }

    public void b(boolean z) {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "onWindowFocusChanged(boolean) - " + z);
        }
        d("javascript:al_onWindowFocusChanged( " + z + " );");
        j7 j7Var = this.I;
        if (j7Var != null) {
            if (z) {
                j7Var.e();
            } else {
                j7Var.d();
            }
        }
    }

    public void e() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "Handling al_onPoststitialShow evaluation error");
        }
    }

    class f implements j0.c {
        f() {
        }

        @Override // com.applovin.impl.j0.c
        public void a(int i, int i2) {
            Map mapA = h2.a((AppLovinAdImpl) y1.this.f5129a);
            mapA.putAll(h2.a(y1.this.f5129a));
            mapA.put(ErrorBundle.DETAIL_ENTRY, "detection_count=" + i + ",total_checks=" + i2);
            y1.this.b.E().d(f2.R0, mapA);
        }

        @Override // com.applovin.impl.j0.c
        public void a(int i, int i2, int i3) {
            Map mapA = h2.a((AppLovinAdImpl) y1.this.f5129a);
            mapA.putAll(h2.a(y1.this.f5129a));
            mapA.put(ErrorBundle.DETAIL_ENTRY, "detections_to_report=" + i + ",detection_count=" + i2 + ",total_checks=" + i3);
            y1.this.b.E().d(f2.S0, mapA);
            if (((Boolean) y1.this.b.a(z4.v6)).booleanValue()) {
                y1.this.x();
            }
            if (((Boolean) y1.this.b.a(z4.Q0)).booleanValue()) {
                y1.this.b.I().c(y1.this.f5129a, com.applovin.impl.sdk.l.p());
            }
            if (((Boolean) y1.this.b.a(z4.r6)).booleanValue()) {
                y1.this.a("black_view_auto_dismiss");
                return;
            }
            y1 y1Var = y1.this;
            y1Var.L = ((Boolean) y1Var.b.a(z4.s6)).booleanValue();
            if (((Boolean) y1.this.b.a(z4.t6)).booleanValue()) {
                y1.this.A();
            }
        }
    }

    public static void a(com.applovin.impl.sdk.ad.b bVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, Map map, com.applovin.impl.sdk.l lVar, Activity activity, g gVar) {
        y1 b2Var;
        if (bVar instanceof r7) {
            try {
                b2Var = new b2(bVar, activity, map, lVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th) {
                gVar.a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + lVar + " and throwable: " + th.getMessage(), th);
                return;
            }
        } else if (bVar.hasVideoUrl()) {
            try {
                b2Var = new c2(bVar, activity, map, lVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th2) {
                gVar.a("Failed to create FullscreenVideoAdPresenter with sdk: " + lVar + " and throwable: " + th2.getMessage(), th2);
                return;
            }
        } else {
            try {
                b2Var = new z1(bVar, activity, map, lVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th3) {
                gVar.a("Failed to create FullscreenGraphicAdPresenter with sdk: " + lVar + " and throwable: " + th3.getMessage(), th3);
                return;
            }
        }
        b2Var.B();
        gVar.a(b2Var);
    }

    public void f() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "Handling render process crash");
        }
        this.t = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        com.applovin.impl.adview.b bVarF;
        AppLovinAdView appLovinAdView = this.i;
        if (appLovinAdView == null || (bVarF = appLovinAdView.getController().f()) == null) {
            return;
        }
        bVarF.a(str);
    }

    protected void c(boolean z) {
        a(z, ((Long) this.b.a(z4.o2)).longValue());
        if (!this.f5129a.o0()) {
            v2.a(this.F, this.f5129a);
        }
        this.b.J().a(this.f5129a);
        if (!this.f5129a.o0() && (this.f5129a.hasVideoUrl() || h())) {
            v2.a(this.G, this.f5129a);
        }
        new p4(this.d).a(this.f5129a);
        this.f5129a.setHasShown(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(final com.applovin.impl.adview.g gVar, final Runnable runnable) {
        g8.a(gVar, 400L, new Runnable() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                y1.a(gVar, runnable);
            }
        });
    }

    private void b(String str, Map map) {
        e(p8.b(str, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(final com.applovin.impl.adview.g gVar, final Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                y1.b(gVar, runnable);
            }
        });
    }

    protected int c() {
        int iT = this.f5129a.t();
        return (iT <= 0 && ((Boolean) this.b.a(z4.n2)).booleanValue()) ? this.u + 1 : iT;
    }

    protected void d(String str) {
        if (this.f5129a.r0()) {
            a(str, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a("backup_close_button");
    }

    private void d(String str, Map map) {
        e(p8.d(str, map));
    }

    protected void c(long j) {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a("AppLovinFullscreenActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(j) + " seconds...");
        }
        this.H = j7.a(j, this.b, new Runnable() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.k();
            }
        });
    }

    public long a() {
        com.applovin.impl.sdk.ad.b bVar = this.f5129a;
        if (bVar == null) {
            return -1L;
        }
        return bVar.g();
    }

    private void c(String str, Map map) {
        e(p8.c(str, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Void r2, Void r3) {
        if (z) {
            return;
        }
        f("app_relaunch_bring_to_front_failed");
    }

    private u4 a(long j) {
        final u4 u4Var = new u4("bringAdActivityToFront");
        final e eVar = new e(u4Var);
        this.b.e().a(eVar);
        Intent intent = new Intent(this.d, (Class<?>) (this.f5129a.F0() ? AppLovinFullscreenImmersiveActivity.class : AppLovinFullscreenActivity.class));
        intent.setFlags(131072);
        this.d.startActivity(intent);
        a(new Runnable() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(eVar, u4Var);
            }
        }, j);
        return u4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.b bVar, u4 u4Var) {
        this.b.e().b(bVar);
        if (u4Var.d()) {
            return;
        }
        u4Var.a((Object) null);
    }

    protected boolean a(boolean z) {
        List listA = q7.a(z, this.f5129a, this.b, this.d);
        if (listA.isEmpty()) {
            return false;
        }
        if (((Boolean) this.b.a(z4.X0)).booleanValue() && !q7.a(listA, this.f5129a)) {
            a(listA, (com.applovin.impl.sdk.ad.a) this.f5129a);
            return false;
        }
        String str = "Missing ad resources: " + listA;
        Map mapA = h2.a((AppLovinAdImpl) this.f5129a);
        if (((Boolean) this.b.a(z4.X5)).booleanValue()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b("AppLovinFullscreenActivity", "Dismissing ad due to missing resources: " + listA);
            }
            if (((Boolean) this.b.a(z4.a6)).booleanValue()) {
                AppLovinAdDisplayListener appLovinAdDisplayListener = this.F;
                if (appLovinAdDisplayListener instanceof n2) {
                    v2.a(appLovinAdDisplayListener, "Missing ad resources");
                }
            } else {
                p2.a(this.f5129a, this.F, "Missing ad resources", (Throwable) null, (AppLovinFullscreenActivity) null);
            }
            a("missing_ad_resources");
            a(str, "Failing ad display", mapA);
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", "missingCachedAdResources");
            CollectionUtils.putStringIfValid("error_message", str, mapHashMap);
            this.b.g().a(f2.F, this.f5129a, mapHashMap);
            return ((Boolean) this.b.a(z4.Z5)).booleanValue();
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.b("AppLovinFullscreenActivity", "Streaming ad due to missing ad resources: " + listA);
        }
        this.f5129a.A0();
        a(str, "Streaming ad", mapA);
        return false;
    }

    private void a(List list, com.applovin.impl.sdk.ad.a aVar) {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a("AppLovinFullscreenActivity", "Restoring original URLs for missing non-required cached resources: " + list);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        aVar.a(list);
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, list.toString(), mapHashMap);
        this.b.g().a(f2.K, aVar, mapHashMap);
    }

    public void a(p0.a aVar, p0.a aVar2, p0.a aVar3) {
        if (((Boolean) this.b.a(z4.H4)).booleanValue()) {
            HashMap map = new HashMap();
            map.put("orientation", q7.b(this.d));
            if (aVar != null) {
                map.put("display_cutout_insets", aVar.e());
            }
            if (aVar2 != null) {
                map.put("status_bar_insets", aVar2.e());
            }
            if (aVar3 != null) {
                map.put("nav_bar_insets", aVar3.e());
            }
            e(p8.a(map));
        }
    }

    public void a(String str) {
        this.s = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.m;
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "Dismissing ad after " + TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime) + " seconds from source: " + str);
        }
        com.applovin.impl.sdk.ad.b bVar = this.f5129a;
        if (bVar != null) {
            bVar.getAdEventTracker().f();
        }
        this.f.removeCallbacksAndMessages(null);
        a("javascript:al_onPoststitialDismiss();", this.f5129a != null ? r0.w() : 0L);
        if (((Boolean) this.b.a(z4.R6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar2 = this.f5129a;
            if (bVar2 != null) {
                bVar2.a(str);
            }
            m();
        }
        l();
        this.K.b();
        if (this.h != null) {
            this.b.q().b(this.h);
        }
        if (this.g != null) {
            this.b.e().b(this.g);
        }
        if (this.C != null) {
            this.d.getContentResolver().unregisterContentObserver(this.C);
            this.C = null;
        }
        if (i()) {
            this.d.finish();
            return;
        }
        this.b.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.b.Q().a("AppLovinFullscreenActivity", "Fullscreen ad shown in container view dismissed, destroying the presenter.");
        }
        r();
    }

    public void a(Configuration configuration) {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "onConfigurationChanged(Configuration) -  " + configuration);
        }
    }

    public void a(int i, KeyEvent keyEvent) {
        if (this.c == null || !com.applovin.impl.sdk.p.a()) {
            return;
        }
        this.c.d("AppLovinFullscreenActivity", "onKeyDown(int, KeyEvent) -  " + i + ", " + keyEvent);
    }

    protected void a(final String str, long j) {
        if (j < 0 || !StringUtils.isValidString(str)) {
            return;
        }
        a(new Runnable() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(str);
            }
        }, j);
    }

    protected void a(final com.applovin.impl.adview.g gVar, long j, final Runnable runnable) {
        if (j >= ((Long) this.b.a(z4.Y1)).longValue()) {
            return;
        }
        this.I = j7.a(TimeUnit.SECONDS.toMillis(j), this.b, new Runnable() { // from class: com.applovin.impl.y1$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                y1.c(gVar, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.applovin.impl.adview.g gVar, Runnable runnable) {
        gVar.bringToFront();
        runnable.run();
    }

    protected void a(int i, boolean z, boolean z2, long j) {
        if (!this.p && this.f5130n.compareAndSet(false, true)) {
            if (this.f5129a.hasVideoUrl() || h()) {
                v2.a(this.G, this.f5129a, i, z2);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.m;
            this.b.l().trackVideoEnd(this.f5129a, TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime), i, z);
            long jElapsedRealtime2 = this.q != -1 ? SystemClock.elapsedRealtime() - this.q : -1L;
            this.b.l().trackFullScreenAdClosed(this.f5129a, jElapsedRealtime2, this.x, j, this.B, this.A);
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a("AppLovinFullscreenActivity", "Video ad ended at percent: " + i + "%, elapsedTime: " + jElapsedRealtime + "ms, skipTimeMillis: " + j + "ms, closeTimeMillis: " + jElapsedRealtime2 + "ms");
            }
        }
    }

    private void a(String str, String str2, Map map) {
        HashMap map2 = new HashMap(map);
        CollectionUtils.putStringIfValid("error_message", str, map2);
        CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, str2, map2);
        this.b.E().a(f2.T0, "missingCachedAdResources", map2);
    }

    @Override // com.applovin.impl.adview.a.b
    public void a(com.applovin.impl.adview.a aVar) {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a("AppLovinFullscreenActivity", "Fully watched from ad web view...");
        }
        this.J = true;
    }

    protected void a(boolean z, long j) {
        if (this.f5129a.D0()) {
            a(z ? "javascript:al_mute();" : "javascript:al_unmute();", j);
        }
    }

    private void a(String str, Map map) {
        e(p8.a(str, map));
    }

    protected void a(Runnable runnable, long j) {
        AppLovinSdkUtils.runOnUiThreadDelayed(runnable, j, this.f);
    }
}
