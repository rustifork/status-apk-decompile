package com.applovin.adview;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
import android.webkit.WebView;
import android.window.OnBackInvokedCallback;
import androidx.core.view.ViewCompat;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.b5;
import com.applovin.impl.d;
import com.applovin.impl.e;
import com.applovin.impl.f2;
import com.applovin.impl.g;
import com.applovin.impl.g8;
import com.applovin.impl.h2;
import com.applovin.impl.i0;
import com.applovin.impl.o1;
import com.applovin.impl.p0;
import com.applovin.impl.p2;
import com.applovin.impl.q7;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.applovin.impl.z4;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bouncycastle.i18n.ErrorBundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class AppLovinFullscreenActivity extends Activity implements o1 {
    private static final Set m = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f4633n = new Object();
    public static p2 parentInterstitialWrapper;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f4634a;
    private y1 b;
    private final AtomicBoolean c = new AtomicBoolean(true);
    private com.applovin.impl.adview.activity.a d;
    private c e;
    private i0 f;
    private long g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;

    class a implements View.OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Boolean f4635a;

        a(Boolean bool) {
            this.f4635a = bool;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            if (this.f4635a.booleanValue()) {
                AppLovinFullscreenActivity.this.a(windowInsets);
            }
            if (!AppLovinFullscreenActivity.this.l) {
                Insets insets = windowInsets.getInsets(((Integer) AppLovinFullscreenActivity.this.f4634a.a(z4.w2)).intValue());
                view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
                return windowInsets;
            }
            int iIntValue = ((Integer) AppLovinFullscreenActivity.this.f4634a.a(z4.w2)).intValue();
            Insets insets2 = windowInsets.getInsets(AppLovinFullscreenActivity.this.k ? iIntValue & (~WindowInsets.Type.displayCutout()) : iIntValue | WindowInsets.Type.displayCutout());
            view.setPadding(insets2.left, insets2.top, insets2.right, insets2.bottom);
            return windowInsets;
        }
    }

    private static class c implements OnBackInvokedCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f4637a;

        protected c(Runnable runnable) {
            this.f4637a = runnable;
        }

        @Override // android.window.OnBackInvokedCallback
        public void onBackInvoked() {
            this.f4637a.run();
        }
    }

    public void configureSystemUiBars(boolean z, boolean z2, boolean z3, boolean z4) {
        this.l = z || z2 || z3;
        if (!p0.b() || !this.l) {
            getWindow().setFlags(1024, 1024);
            d.c(this);
            return;
        }
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        if (z3) {
            this.h = false;
            this.i = false;
        }
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        if (this.h) {
            d.b((Activity) this);
        } else {
            d.f(this);
        }
        if (this.i) {
            d.a((Activity) this);
        } else {
            d.e(this);
        }
    }

    @Override // com.applovin.impl.o1
    public void dismiss(String str) {
        if (p0.h() && this.e != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.e);
            this.e = null;
        }
        y1 y1Var = this.b;
        if (y1Var != null) {
            y1Var.a(str);
        } else {
            finish();
        }
    }

    public boolean isAllowingAdRenderingWithinDisplayCutout() {
        return this.k;
    }

    public boolean isHidingNavigationBar() {
        return this.i;
    }

    public boolean isHidingStatusBar() {
        return this.h;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        y1 y1Var = this.b;
        if (y1Var != null) {
            y1Var.a(configuration);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && parentInterstitialWrapper == null) {
            p.j("AppLovinFullscreenActivity", "Dismissing ad. Activity was destroyed while in background.");
            dismiss("activity_destroyed_while_in_background");
            return;
        }
        try {
            requestWindowFeature(1);
        } catch (Throwable th) {
            p.c("AppLovinFullscreenActivity", "Failed to request window feature", th);
        }
        getWindow().addFlags(16777216);
        getWindow().addFlags(128);
        View viewFindViewById = findViewById(R.id.content);
        viewFindViewById.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        if (TextUtils.isEmpty(getIntent().getStringExtra("com.applovin.interstitial.sdk_key"))) {
            p2 p2Var = parentInterstitialWrapper;
            if (p2Var != null && p2Var.f() != null) {
                p2.a(parentInterstitialWrapper.f(), parentInterstitialWrapper.c(), "Empty SDK key", (Throwable) null, this);
            }
            finish();
            return;
        }
        this.f4634a = AppLovinSdk.getInstance(this).a();
        p2 p2Var2 = parentInterstitialWrapper;
        com.applovin.impl.sdk.ad.b bVarF = p2Var2 != null ? p2Var2.f() : null;
        Boolean bool = (Boolean) this.f4634a.a(z4.H4);
        if (bVarF != null) {
            this.h = bVarF.O0();
            this.i = bVarF.M0();
            this.j = bVarF.N0();
            this.k = bVarF.B0();
            this.l = bVarF.F0();
        }
        if (p0.b() && (bool.booleanValue() || this.l)) {
            getWindow().setDecorFitsSystemWindows(false);
            viewFindViewById.setOnApplyWindowInsetsListener(new a(bool));
            configureSystemUiBars(this.h, this.i, this.j, this.k);
        } else {
            viewFindViewById.setFitsSystemWindows(true);
            if (p0.b()) {
                g8.a(viewFindViewById, this.f4634a);
            }
            configureSystemUiBars(this.h, this.i, this.j, this.k);
        }
        if (bVarF != null) {
            g.a(bVarF, this, this.f4634a);
        }
        if (p0.h() && ((Boolean) this.f4634a.a(z4.k6)).booleanValue()) {
            this.e = new c(new Runnable() { // from class: com.applovin.adview.AppLovinFullscreenActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c();
                }
            });
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.e);
        }
        a();
        b();
        Integer num = (Integer) this.f4634a.a(z4.J6);
        if (num.intValue() > 0) {
            synchronized (f4633n) {
                Set set = m;
                set.add(this);
                q7.a("AppLovinFullscreenActivity", set.size(), num.intValue(), this.f4634a.E());
            }
        }
        p2 p2Var3 = parentInterstitialWrapper;
        if (p2Var3 != null) {
            y1.a(p2Var3.f(), parentInterstitialWrapper.b(), parentInterstitialWrapper.c(), parentInterstitialWrapper.d(), parentInterstitialWrapper.h(), this.f4634a, this, new b());
            return;
        }
        Intent intent = new Intent(this, (Class<?>) FullscreenAdService.class);
        com.applovin.impl.adview.activity.a aVar = new com.applovin.impl.adview.activity.a(this, this.f4634a);
        this.d = aVar;
        bindService(intent, aVar, 1);
        if (p0.f()) {
            String str = this.f4634a.p0().getExtraParameters().get("disable_set_data_dir_suffix");
            if (StringUtils.isValidString(str) && Boolean.parseBoolean(str)) {
                return;
            }
            try {
                WebView.setDataDirectorySuffix(String.valueOf(Process.myPid()));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        l lVar = this.f4634a;
        if (lVar != null && ((Boolean) lVar.a(z4.z2)).booleanValue()) {
            this.f4634a.r0().b(b5.N);
            this.f4634a.r0().b(b5.P);
            this.f4634a.r0().b(b5.Q);
        }
        if (this.f != null) {
            this.f4634a.r0().b(b5.O);
            this.f.a();
            this.f = null;
        }
        com.applovin.impl.adview.activity.a aVar = this.d;
        if (aVar != null) {
            try {
                unbindService(aVar);
            } catch (Throwable unused) {
            }
        }
        y1 y1Var = this.b;
        if (y1Var != null) {
            if (y1Var.g()) {
                this.b.r();
            } else {
                long jA = this.b.a();
                if (jA >= 0) {
                    if (jA == 0) {
                        this.b.d(true);
                    }
                    final p2 p2Var = parentInterstitialWrapper;
                    AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.adview.AppLovinFullscreenActivity$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.a(p2Var);
                        }
                    }, jA);
                } else {
                    a(this.b, false, false);
                }
            }
        }
        parentInterstitialWrapper = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        y1 y1Var = this.b;
        if (y1Var != null) {
            y1Var.a(i, keyEvent);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        y1 y1Var = this.b;
        if (y1Var != null) {
            y1Var.s();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        y1 y1Var;
        try {
            super.onResume();
            if (this.c.get() || (y1Var = this.b) == null) {
                return;
            }
            y1Var.t();
        } catch (IllegalArgumentException e) {
            this.f4634a.Q();
            if (p.a()) {
                this.f4634a.Q().a("AppLovinFullscreenActivity", "Error was encountered in onResume().", e);
            }
            this.f4634a.E().a("AppLovinFullscreenActivity", "onResume", e);
            dismiss("activity_on_resume_error");
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        y1 y1Var = this.b;
        if (y1Var != null) {
            y1Var.u();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (this.b != null) {
            if (!this.c.getAndSet(false)) {
                this.b.b(z);
            }
            if (z) {
                configureSystemUiBars(this.h, this.i, this.j, this.k);
            }
        }
        super.onWindowFocusChanged(z);
    }

    public void setPresenter(y1 y1Var) {
        this.b = y1Var;
    }

    class b implements y1.g {
        b() {
        }

        @Override // com.applovin.impl.y1.g
        public void a(y1 y1Var) {
            AppLovinFullscreenActivity.this.b = y1Var;
            y1Var.w();
        }

        @Override // com.applovin.impl.y1.g
        public void a(String str, Throwable th) {
            com.applovin.impl.sdk.ad.b bVarF = AppLovinFullscreenActivity.parentInterstitialWrapper.f();
            p2.a(bVarF, AppLovinFullscreenActivity.parentInterstitialWrapper.c(), str, th, AppLovinFullscreenActivity.this);
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", "createAppLovinFullscreenActivity");
            CollectionUtils.putStringIfValid("error_message", str, mapHashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), mapHashMap);
            AppLovinFullscreenActivity.this.f4634a.g().a(f2.F, bVarF, mapHashMap);
        }
    }

    private void b() {
        l lVar = this.f4634a;
        if (lVar == null || !((Boolean) lVar.a(z4.A2)).booleanValue()) {
            return;
        }
        final Long l = (Long) this.f4634a.a(z4.B2);
        this.f = i0.a(l.longValue(), true, this.f4634a, new Runnable() { // from class: com.applovin.adview.AppLovinFullscreenActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(l);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        y1 y1Var = this.b;
        if (y1Var != null) {
            y1Var.q();
        }
        if (q7.g(getApplicationContext())) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(WindowInsets windowInsets) {
        p0.a aVarA = p0.a(windowInsets, this.f4634a);
        p0.a aVarC = p0.c(windowInsets, this.f4634a);
        p0.a aVarB = p0.b(windowInsets, this.f4634a);
        String strB = q7.b(this);
        p0.a(aVarA, strB);
        p0.c(aVarC, strB);
        p0.b(aVarB, strB);
        y1 y1Var = this.b;
        if (y1Var != null) {
            y1Var.a(aVarA, aVarC, aVarB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(p2 p2Var) {
        boolean zY = this.b.y();
        boolean zI = (p2Var == null || !zY) ? false : p2Var.i();
        if (!zI) {
            this.b.d(false);
        }
        a(this.b, zY, zI);
    }

    private void a(y1 y1Var, boolean z, boolean z2) {
        y1Var.a("activity_destroyed_by_app_relaunch");
        if (this.f4634a != null) {
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", "onDestroyAppLovinFullScreenActivity");
            p2 p2Var = parentInterstitialWrapper;
            com.applovin.impl.sdk.ad.b bVarF = p2Var != null ? p2Var.f() : null;
            mapHashMap.putAll(h2.a((AppLovinAdImpl) bVarF));
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putBoolean(jSONObject, "reshow_attempted", z);
            JsonUtils.putBoolean(jSONObject, "reshow_success", z2);
            if (bVarF != null) {
                JsonUtils.putInt(jSONObject, "reshow_count", bVarF.R());
            }
            mapHashMap.put(ErrorBundle.DETAIL_ENTRY, jSONObject.toString());
            this.f4634a.E().d(f2.J0, mapHashMap);
        }
        y1Var.r();
    }

    private void a() {
        p2 p2Var;
        l lVar = this.f4634a;
        if (lVar == null || !((Boolean) lVar.a(z4.z2)).booleanValue() || (p2Var = parentInterstitialWrapper) == null || p2Var.f() == null) {
            return;
        }
        com.applovin.impl.sdk.ad.b bVarF = parentInterstitialWrapper.f();
        List listJ = bVarF.j();
        if (CollectionUtils.isEmpty(listJ)) {
            return;
        }
        e eVar = (e) listJ.get(0);
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_url", eVar.c());
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_backup_url", eVar.a());
        this.f4634a.r0().b(b5.P, jSONObject.toString());
        this.f4634a.r0().b(b5.N, Long.valueOf(System.currentTimeMillis()));
        this.f4634a.r0().b(b5.Q, CollectionUtils.toJsonString(h2.a((AppLovinAdImpl) bVarF), "{}"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) {
        this.g += l.longValue();
        this.f4634a.r0().b(b5.O, Long.valueOf(this.g));
    }
}
