package com.bytedance.sdk.openadsdk.common;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.mmj;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class tV implements vSq.IlO {
    private EO Cc;
    private int DmF;
    private WebView EO;
    private final oeT IlO;
    private final boolean MY;
    private long NV;
    private boolean bWL;
    private long ea;
    private int es;
    private int hp;
    private float lEW;
    private final com.bytedance.sdk.component.DmF.vCE tV;
    private String xF;
    private boolean zPa;
    private String vCE = "landingpage";
    private final Handler Bc = new vSq(com.bytedance.sdk.openadsdk.core.bWL.MY().getLooper(), this);
    private final AtomicBoolean EV = new AtomicBoolean(false);
    private Pattern rp = null;
    private long cL = -1;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private final List<Integer> f5371cl = new ArrayList();

    public tV(oeT oet, com.bytedance.sdk.component.DmF.vCE vce, String str, boolean z) {
        this.IlO = oet;
        this.tV = vce;
        this.MY = z;
        MY();
    }

    public void IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.vCE = str;
    }

    private void MY() {
        com.bytedance.sdk.component.DmF.vCE vce = this.tV;
        if (vce != null) {
            this.EO = vce.getWebView();
            View arbitrageLoadingView = this.tV.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof EO) {
                this.Cc = (EO) arbitrageLoadingView;
            }
        }
        this.DmF = com.bytedance.sdk.openadsdk.core.settings.hp.aP().uI();
        this.lEW = com.bytedance.sdk.openadsdk.core.settings.hp.aP().cJK();
    }

    public void IlO(WebView webView, String str, boolean z) {
        if (z && vCE()) {
            IlO();
        }
    }

    public void IlO(WebView webView, String str) {
        oeT oet = this.IlO;
        if (oet == null || !com.bytedance.sdk.component.DmF.MY.IlO(oet.cl().MY(), str)) {
            return;
        }
        this.hp++;
        com.bytedance.sdk.component.utils.DmF.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.tV.1
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.vCE()) {
                    tV.this.IlO();
                }
            }
        });
    }

    public void IlO(WebView webView, int i) {
        EO eo = this.Cc;
        if (eo != null) {
            eo.IlO(i);
        }
        if (this.zPa) {
            if (IlO(i, 30)) {
                IlO(30, webView);
            }
            if (IlO(i, 50)) {
                IlO(50, webView);
            }
            if (IlO(i, 70)) {
                IlO(70, webView);
            }
        }
        if (this.Cc == null || i != 100) {
            return;
        }
        IlO(1);
    }

    public void MY(WebView webView, String str, boolean z) {
        if (!z || this.Cc == null) {
            return;
        }
        IlO(1);
    }

    public void EO(WebView webView, String str, boolean z) {
        this.f5371cl.clear();
        this.zPa = z;
        if (z) {
            this.bWL = true;
        }
        this.es = Bc();
    }

    private void EO() {
        Handler handler = this.Bc;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, this.DmF);
        }
    }

    private void tV() {
        Handler handler = this.Bc;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void IlO() {
        if (mmj.vCE()) {
            Cc();
        } else {
            com.bytedance.sdk.component.utils.DmF.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.tV.2
                @Override // java.lang.Runnable
                public void run() {
                    tV.this.Cc();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cc() {
        this.bWL = false;
        if (this.EV.getAndSet(true)) {
            return;
        }
        this.NV = SystemClock.elapsedRealtime();
        this.ea = System.currentTimeMillis();
        lEW();
        if (this.Cc == null) {
            return;
        }
        WebView webView = this.EO;
        if (webView != null) {
            String url = webView.getUrl();
            this.xF = url;
            new Object[]{"showLoadingUrl is:", url};
        }
        this.Cc.setVisibility(0);
        this.Cc.IlO(this.IlO);
        this.Cc.IlO();
        this.Cc.setAlpha(this.lEW);
        this.Cc.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.common.tV.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        tV();
        EO();
    }

    private void IlO(final int i) {
        WebView webView = this.EO;
        if (webView != null && i == 1) {
            String url = webView.getUrl();
            new Object[]{"destroyLoadingUrl is:", url};
            if (TextUtils.isEmpty(url) || url.equals(this.xF)) {
                return;
            }
        }
        com.bytedance.sdk.component.utils.DmF.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.tV.4
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.Cc != null) {
                    tV.this.EV.set(false);
                    tV.this.Cc.IlO(tV.this.IlO, tV.this.vCE, i, tV.this.xF, tV.this.NV, tV.this.bWL, tV.this.hp, tV.this.ea);
                    tV.this.hp = 0;
                }
            }
        });
        tV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean vCE() {
        return Bc() > 0 && !this.EV.get();
    }

    private int Bc() {
        try {
            return this.EO.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.vSq.IlO
    public void IlO(Message message) {
        if (message.what == 1) {
            IlO(0);
        }
    }

    public void IlO(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.cL = SystemClock.elapsedRealtime();
        }
    }

    private boolean IlO(int i, int i2) {
        if (i < i2 || this.f5371cl.contains(Integer.valueOf(i2)) || this.es < 2) {
            return false;
        }
        this.f5371cl.add(Integer.valueOf(i2));
        return true;
    }

    private void IlO(int i, WebView webView) {
        new Object[]{Integer.valueOf(i)};
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.tV.EO.EO(this.IlO, this.vCE, jSONObject);
    }

    private void lEW() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.cL);
            jSONObject.put("loading_show_timestamp", this.ea);
            WebView webView = this.EO;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.tV.EO.MY(this.IlO, this.vCE, jSONObject);
    }
}
