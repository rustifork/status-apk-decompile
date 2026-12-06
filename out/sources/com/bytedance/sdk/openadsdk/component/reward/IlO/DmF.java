package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.xF.Bc;
import expo.modules.devlauncher.launcher.manifest.DevLauncherOrientation;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class DmF implements Handler.Callback {
    private static final Bc.IlO NV = new Bc.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.1
    };
    private HomeWatcherReceiver AXM;
    private boolean DmF;
    private volatile boolean EV;
    private final String bWL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private es f5374cl;
    private final IlO ea;
    private com.bytedance.sdk.openadsdk.core.widget.NV es;
    private final oeT hp;
    private volatile boolean kBB;
    private boolean lEW;
    private com.bytedance.sdk.openadsdk.xF.lEW oeT;
    private boolean pP;
    private final Activity rp;
    private boolean tl;
    private boolean vAh;
    protected final AtomicBoolean IlO = new AtomicBoolean(false);
    private final Handler zPa = new Handler(this);
    boolean MY = false;
    boolean EO = false;
    long tV = 0;
    int Cc = 0;
    int vCE = 0;
    int Bc = 0;
    private int cL = 1;
    private boolean xF = true;
    private final com.bytedance.sdk.openadsdk.rp.Cc OOq = new com.bytedance.sdk.openadsdk.rp.Cc() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.8
        @Override // com.bytedance.sdk.openadsdk.rp.Cc
        public void IlO(int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.rp.Cc
        public void MY() {
        }

        @Override // com.bytedance.sdk.openadsdk.rp.Cc
        public void IlO() {
            if (!DmF.this.ea.BS.isFinishing() && DmF.this.ea.MY.VFH() && OOq.zPa(DmF.this.ea.MY)) {
                DmF.this.zPa.removeMessages(800);
                DmF.this.zPa.sendMessage(DmF.IlO(1, 0));
            }
        }
    };

    public DmF(IlO ilO) {
        this.lEW = true;
        this.ea = ilO;
        this.rp = ilO.BS;
        this.bWL = ilO.Cc;
        oeT oet = ilO.MY;
        this.hp = oet;
        this.lEW = OOq.Bc(oet);
    }

    public static Message IlO(int i, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 800;
        messageObtain.arg1 = i;
        if (i == 3) {
            messageObtain.arg2 = i2;
        }
        return messageObtain;
    }

    public void IlO(int i) {
        if (this.lEW) {
            if (i == 5) {
                this.DmF = true;
                if (OOq.vAh(this.hp)) {
                    this.zPa.removeMessages(900);
                    this.ea.HSR.sendEmptyMessage(600);
                }
            }
            this.zPa.sendMessage(IlO(i, 0));
        }
    }

    public void IlO() {
        if (this.lEW && !this.vAh) {
            this.vAh = true;
            this.f5374cl = this.ea.lMM;
            this.cL = this.ea.fdM;
            AXM();
            if (oeT() && OOq.cL(this.hp) && OOq.zPa(this.hp)) {
                Handler handler = this.zPa;
                handler.sendMessageDelayed(handler.obtainMessage(800, 2, OOq.IlO(2)), OOq.xF(this.hp) * 1000);
            }
        }
    }

    public void IlO(final com.bytedance.sdk.openadsdk.rp.vCE vce, boolean z) {
        com.bytedance.sdk.openadsdk.ea.MY my;
        com.bytedance.sdk.component.IlO.cl clVarMY;
        com.bytedance.sdk.openadsdk.xF.lEW lewCc;
        if (this.lEW && OOq.Bc(this.hp) && this.ea.AK) {
            if (com.bytedance.sdk.openadsdk.core.DmF.MY().es()) {
                com.bytedance.sdk.openadsdk.xF.Bc.IlO(NV);
            }
            com.bytedance.sdk.openadsdk.xF.IlO ilO = new com.bytedance.sdk.openadsdk.xF.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.2
                @Override // com.bytedance.sdk.openadsdk.xF.IlO
                public void IlO(int i, String str) {
                    super.IlO(i, str);
                    if (DmF.this.es == null || !DmF.this.es.isShown()) {
                        return;
                    }
                    DmF.this.zPa.sendMessage(DmF.IlO(3, OOq.IlO(i)));
                }

                @Override // com.bytedance.sdk.openadsdk.xF.IlO
                public com.bytedance.sdk.openadsdk.xF.tV IlO() {
                    return DmF.xF();
                }

                @Override // com.bytedance.sdk.openadsdk.xF.IlO
                public void MY() {
                    DmF.this.ea.lMM.rp().EO(true);
                    com.bytedance.sdk.openadsdk.rp.vCE vce2 = vce;
                    if (vce2 != null) {
                        vce2.IlO();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.xF.IlO
                public void IlO(JSONObject jSONObject) {
                    com.bytedance.sdk.openadsdk.tV.EO.MY(DmF.this.hp, DmF.this.bWL, "playable_track", jSONObject);
                }
            };
            com.bytedance.sdk.openadsdk.xF.EO eo = new com.bytedance.sdk.openadsdk.xF.EO() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.3
                @Override // com.bytedance.sdk.openadsdk.xF.EO
                public void IlO(String str, JSONObject jSONObject) {
                    DmF.this.ea.lMM.rp().IlO(str, jSONObject);
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cid", this.hp.ED());
                jSONObject.put("log_extra", this.hp.KT());
                lewCc = com.bytedance.sdk.openadsdk.xF.lEW.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO(), this.ea.lMM.NV().getWebView(), eo, ilO).Bc(this.ea.lMM.pP()).Cc(com.bytedance.sdk.openadsdk.common.MY.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO())).IlO(com.bytedance.sdk.openadsdk.common.MY.IlO()).EO(jSONObject).IlO("sdkEdition", com.bytedance.sdk.openadsdk.common.MY.EO()).MY(com.bytedance.sdk.openadsdk.common.MY.Cc()).tV(com.bytedance.sdk.openadsdk.common.MY.tV()).tV(false).IlO(z).IlO(OOq.xF(this.hp)).MY(OOq.xF(this.hp)).Cc(OOq.cL(this.hp));
                this.oeT = lewCc;
            } catch (Exception unused) {
                if (this.oeT == null) {
                    my = new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.4
                        @Override // com.bytedance.sdk.openadsdk.ea.MY
                        public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("PlayablePlugin_init").MY(jSONObject2.toString());
                        }
                    };
                }
            } catch (Throwable th) {
                if (this.oeT == null) {
                    com.bytedance.sdk.openadsdk.ea.EO.IlO("PlayablePlugin_init", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.4
                        @Override // com.bytedance.sdk.openadsdk.ea.MY
                        public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("PlayablePlugin_init").MY(jSONObject2.toString());
                        }
                    });
                }
                throw th;
            }
            if (lewCc == null) {
                my = new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.4
                    @Override // com.bytedance.sdk.openadsdk.ea.MY
                    public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("PlayablePlugin_is_null", true);
                        return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("PlayablePlugin_init").MY(jSONObject2.toString());
                    }
                };
                com.bytedance.sdk.openadsdk.ea.EO.IlO("PlayablePlugin_init", false, my);
            }
            if (this.oeT != null && !TextUtils.isEmpty(OOq.EV(this.hp))) {
                this.oeT.EO(OOq.EV(this.hp));
            }
            com.bytedance.sdk.openadsdk.xF.lEW lew = this.oeT;
            if (lew != null) {
                Set<String> setEV = lew.EV();
                final WeakReference weakReference = new WeakReference(this.oeT);
                for (String str : setEV) {
                    if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (clVarMY = this.ea.lMM.rp().MY()) != null) {
                        clVarMY.IlO(str, new com.bytedance.sdk.component.IlO.Cc<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.5
                            @Override // com.bytedance.sdk.component.IlO.Cc
                            public JSONObject IlO(JSONObject jSONObject2, com.bytedance.sdk.component.IlO.vCE vce2) {
                                try {
                                    com.bytedance.sdk.openadsdk.xF.lEW lew2 = (com.bytedance.sdk.openadsdk.xF.lEW) weakReference.get();
                                    if (lew2 == null) {
                                        return null;
                                    }
                                    return lew2.tV(IlO(), jSONObject2);
                                } catch (Throwable unused2) {
                                    return null;
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.xF.tV xF() {
        String strVCE = com.bytedance.sdk.openadsdk.common.MY.vCE();
        strVCE.hashCode();
        switch (strVCE) {
            case "2g":
                return com.bytedance.sdk.openadsdk.xF.tV.TYPE_2G;
            case "3g":
                return com.bytedance.sdk.openadsdk.xF.tV.TYPE_3G;
            case "4g":
                return com.bytedance.sdk.openadsdk.xF.tV.TYPE_4G;
            case "5g":
                return com.bytedance.sdk.openadsdk.xF.tV.TYPE_5G;
            case "wifi":
                return com.bytedance.sdk.openadsdk.xF.tV.TYPE_WIFI;
            default:
                return com.bytedance.sdk.openadsdk.xF.tV.TYPE_UNKNOWN;
        }
    }

    private void AXM() {
        if (this.lEW) {
            this.es = (com.bytedance.sdk.openadsdk.core.widget.NV) this.ea.zLG.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.jk);
        }
    }

    private boolean oeT() {
        if (this.es == null) {
            return false;
        }
        if (this.hp.VFH() && OOq.cL(this.hp)) {
            this.es.MY(this.hp, this.cL);
            return true;
        }
        this.es.EO();
        return false;
    }

    public void MY() {
        if (this.lEW && !this.IlO.getAndSet(true)) {
            this.f5374cl.YA();
            if (OOq.lEW(this.hp)) {
                this.f5374cl.Bc();
            }
        }
    }

    public void IlO(DownloadListener downloadListener) {
        com.bytedance.sdk.component.DmF.vCE vceEV;
        if (this.lEW && (vceEV = this.f5374cl.EV()) != null) {
            String strVAh = vAh();
            if (TextUtils.isEmpty(strVAh)) {
                return;
            }
            vceEV.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.Cc(this.rp, this.f5374cl.hp(), this.hp.ED(), null, false) { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.6
                @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.Cc, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    if (DmF.this.xF) {
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), DmF.this.hp, DmF.this.bWL, "loading_h5_success");
                    }
                    super.onPageFinished(webView, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.Cc, android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    DmF.this.xF = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.Cc, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    DmF.this.xF = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.Cc, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                    DmF.this.xF = false;
                }
            });
            vceEV.a_(strVAh);
            vceEV.setDisplayZoomControls(false);
            vceEV.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.tV(this.f5374cl.hp(), this.f5374cl.bWL()));
            vceEV.setDownloadListener(downloadListener);
        }
    }

    private String vAh() {
        String strIlO;
        String strKBB = com.bytedance.sdk.openadsdk.core.cl.tV().kBB();
        if (TextUtils.isEmpty(strKBB) || this.hp.VH() == null) {
            return strKBB;
        }
        String strMY = this.hp.VH().MY();
        double dTV = this.hp.VH().tV();
        int iCc = this.hp.VH().Cc();
        if (this.hp.HTA() != null && !TextUtils.isEmpty(this.hp.HTA().IlO())) {
            strIlO = this.hp.HTA().IlO();
        } else {
            strIlO = "";
        }
        String strED = this.hp.ED();
        String strEO = this.hp.VH().EO();
        String strIlO2 = this.hp.VH().IlO();
        String strMY2 = this.hp.VH().MY();
        String strDm = this.hp.dm();
        StringBuilder sb = new StringBuilder("appname=");
        sb.append(URLEncoder.encode(strMY)).append("&stars=").append(dTV).append("&comments=").append(iCc).append("&icon=").append(URLEncoder.encode(strIlO)).append("&downloading=true&id=").append(URLEncoder.encode(strED)).append("&packageName=").append(URLEncoder.encode(strEO)).append("&downloadUrl=").append(URLEncoder.encode(strIlO2)).append("&name=").append(URLEncoder.encode(strMY2)).append("&orientation=").append(this.cL == 1 ? DevLauncherOrientation.PORTRAIT : DevLauncherOrientation.LANDSCAPE).append("&apptitle=").append(URLEncoder.encode(strDm));
        return strKBB + "?" + ((Object) sb);
    }

    public void EO() {
        if (this.lEW && !this.tl) {
            this.tl = true;
            EO(false);
            IlO(this.rp.getApplicationContext());
            com.bytedance.sdk.openadsdk.xF.lEW lew = this.oeT;
            if (lew != null) {
                lew.YA();
            }
            this.zPa.removeCallbacksAndMessages(null);
        }
    }

    public void IlO(boolean z) {
        if (this.lEW && z) {
            this.f5374cl.NV().setDomStorageEnabled(true);
        }
    }

    public void MY(boolean z) {
        if (this.lEW) {
            if (z) {
                try {
                    if (!TextUtils.isEmpty(this.f5374cl.pP()) && this.f5374cl.vAh() != 0) {
                        com.bytedance.sdk.openadsdk.ea.EO.IlO().IlO(this.f5374cl.pP(), this.f5374cl.vAh(), this.f5374cl.kBB());
                    }
                } catch (Throwable unused) {
                }
            }
            if (z) {
                try {
                    if (TextUtils.isEmpty(this.f5374cl.pP())) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.ea.EO.IlO().MY(this.f5374cl.pP());
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void tV() {
        if (this.lEW) {
            try {
                HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
                this.AXM = homeWatcherReceiver;
                homeWatcherReceiver.IlO(new HomeWatcherReceiver.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.DmF.7
                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.IlO
                    public void IlO() {
                        DmF.this.EO = true;
                    }

                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.IlO
                    public void MY() {
                        DmF.this.EO = true;
                    }
                });
                this.rp.getApplicationContext().registerReceiver(this.AXM, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Throwable unused) {
            }
        }
    }

    private void IlO(Context context) {
        if (this.lEW) {
            try {
                this.AXM.IlO(null);
                context.getApplicationContext().unregisterReceiver(this.AXM);
            } catch (Throwable unused) {
            }
        }
    }

    public void IlO(String str) {
        if (this.lEW && this.EO) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TypedValues.TransitionType.S_DURATION, System.currentTimeMillis() - this.tV);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RFPM", "sendPlayableEvent error", e);
            }
            com.bytedance.sdk.openadsdk.tV.EO.MY(this.hp, this.bWL, str, jSONObject);
            if ("return_foreground".equals(str)) {
                this.EO = false;
            }
        }
    }

    public void Cc() {
        if (this.lEW && this.tV <= 0) {
            this.tV = System.currentTimeMillis();
            Handler handler = this.zPa;
            handler.sendMessage(handler.obtainMessage(900, DmF(), 0));
            EO(true);
        }
    }

    public void IlO(JSONObject jSONObject) {
        if (this.lEW && jSONObject != null) {
            try {
                jSONObject.put(TypedValues.TransitionType.S_DURATION, System.currentTimeMillis() - this.tV);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RFPM", "endShow json error", e);
            }
        }
    }

    public void MY(int i) {
        com.bytedance.sdk.openadsdk.core.widget.NV nv;
        if (this.lEW && (nv = this.es) != null) {
            nv.setProgress(i);
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.Cc cc) {
        com.bytedance.sdk.openadsdk.core.widget.NV nv;
        if (!this.lEW || (nv = this.es) == null || nv.getDownloadButton() == null) {
            return;
        }
        if (OOq.cL(this.hp) || OOq.vAh(this.hp)) {
            this.es.getDownloadButton().setOnClickListener(cc);
            this.es.getDownloadButton().setOnTouchListener(cc);
        }
    }

    public void vCE() {
        com.bytedance.sdk.openadsdk.xF.lEW lew;
        if (this.lEW) {
            if (!OOq.lEW(this.hp) && this.es.isShown() && this.ea.ts != null) {
                this.ea.ts.IlO(DmF() * 1000);
            }
            if (OOq.es(this.hp) && this.es.isShown()) {
                this.ea.mmj.MY(this.ea.qz);
            }
            com.bytedance.sdk.openadsdk.core.widget.NV nv = this.es;
            if (nv != null) {
                nv.EO();
            }
            if (this.IlO.getAndSet(true)) {
                return;
            }
            if (this.ea.lMM.DM() && (lew = this.oeT) != null) {
                lew.IlO(1);
            }
            if (OOq.Bc(this.hp) && OOq.vAh(this.hp)) {
                if (this.ea.lMM != null && !this.ea.lMM.DM()) {
                    int i = !this.ea.lMM.cL() ? 2 : 3;
                    com.bytedance.sdk.openadsdk.xF.lEW lew2 = this.oeT;
                    if (lew2 != null) {
                        lew2.IlO(i);
                    }
                    if (OOq.cL(this.ea.MY)) {
                        IlO(this.ea.vCE, this.ea.MY, this.ea.MY.EJ());
                        Cc();
                        this.ea.ssS.EV();
                    }
                    this.ea.mmj.IlO(false);
                    this.ea.lMM.mmj();
                    this.kBB = true;
                    this.ea.YA.EO(false);
                    this.ea.pP.Cc(true);
                    this.ea.uvo = true;
                    if (OOq.es(this.hp)) {
                        this.zPa.removeMessages(900);
                        this.ea.YA.tV(false);
                        if (this.ea.HSR != null) {
                            this.ea.HSR.removeMessages(1);
                            this.ea.HSR.sendEmptyMessageDelayed(600, 1000L);
                        }
                    }
                    com.bytedance.sdk.openadsdk.xF.lEW lew3 = this.oeT;
                    if (lew3 != null) {
                        lew3.EO(true);
                        return;
                    }
                    return;
                }
                this.ea.mmj.IlO(this.ea.qz);
            }
        }
    }

    public void Bc() {
        if (this.lEW && !this.es.isShown()) {
            com.bytedance.sdk.openadsdk.core.widget.NV nv = this.es;
            if (nv != null) {
                nv.MY(this.hp, this.cL);
                this.es.setProgress(this.ea.lMM.NV() != null ? this.ea.lMM.NV().getProgress() : 0);
            }
            com.bytedance.sdk.openadsdk.xF.lEW lew = this.oeT;
            if (lew != null) {
                lew.oc();
            }
        }
    }

    public boolean lEW() {
        return this.EV;
    }

    public void EO(boolean z) {
        if (this.lEW) {
            this.EV = z;
            if (z) {
                return;
            }
            this.zPa.removeMessages(900);
        }
    }

    public int EO(int i) {
        return this.Bc - (this.vCE - i);
    }

    public int DmF() {
        return this.vCE;
    }

    public int NV() {
        return this.Cc;
    }

    public void IlO(int i, oeT oet, boolean z) {
        if (this.lEW && oet != null) {
            this.vCE = oet.XvI();
            this.Bc = com.bytedance.sdk.openadsdk.core.cl.tV().IlO(String.valueOf(i), z);
        }
    }

    public void tV(int i) {
        this.Cc = i - 1;
    }

    public void Cc(int i) {
        this.Cc = i;
    }

    public void EV() {
        if (this.lEW && this.oeT != null && BS.tV(this.ea.lMM.NV())) {
            this.oeT.EO(true);
        }
    }

    public void rp() {
        if (this.lEW) {
            com.bytedance.sdk.openadsdk.xF.lEW lew = this.oeT;
            if (lew != null) {
                lew.EO(false);
            }
            this.zPa.removeMessages(900);
        }
    }

    public void tV(boolean z) {
        com.bytedance.sdk.openadsdk.xF.lEW lew;
        if (this.lEW && (lew = this.oeT) != null) {
            lew.EO(z);
        }
    }

    public void Cc(boolean z) {
        com.bytedance.sdk.openadsdk.xF.lEW lew;
        if (this.lEW && (lew = this.oeT) != null) {
            lew.IlO(z);
        }
    }

    public void IlO(int i, String str, String str2) {
        if (this.lEW) {
            try {
                com.bytedance.sdk.openadsdk.xF.lEW lew = this.oeT;
                if (lew != null) {
                    lew.vCE(com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(this.hp));
                    this.oeT.IlO(i, str, str2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void IlO(boolean z, String str, int i) {
        if (this.lEW) {
            try {
                com.bytedance.sdk.openadsdk.xF.lEW lew = this.oeT;
                if (lew != null) {
                    lew.vCE(com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(this.hp));
                    this.oeT.IlO(z, str, i);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void MY(String str) {
        com.bytedance.sdk.openadsdk.xF.lEW lew = this.oeT;
        if (lew != null) {
            if (!this.lEW) {
                return;
            }
            lew.vCE(com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(this.hp));
            this.oeT.DmF(str);
        }
        if (ea()) {
            this.ea.lMM.Cc(true);
            this.ea.dY.IlO(true);
            this.ea.uvo = true;
        }
    }

    public void EO(String str) {
        com.bytedance.sdk.openadsdk.xF.lEW lew = this.oeT;
        if (lew == null || !this.lEW) {
            return;
        }
        lew.vCE(com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(this.hp));
        this.oeT.lEW(str);
    }

    public void hp() {
        if (this.lEW) {
            this.zPa.removeMessages(900);
            this.zPa.removeMessages(600);
        }
    }

    public void IlO(long j) {
        if (this.lEW) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            messageObtain.arg1 = NV();
            this.zPa.sendMessageDelayed(messageObtain, j);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        com.bytedance.sdk.openadsdk.core.widget.NV nv;
        if (message.what == 900) {
            if (!this.EV || !OOq.cL(this.ea.MY)) {
                return true;
            }
            int i = message.arg1;
            if (i > 0) {
                this.ea.YA.tV(true);
                int iMY = this.ea.pP.MY(i);
                if (iMY == i) {
                    this.ea.YA.IlO(String.valueOf(i), null);
                } else if (iMY > 0) {
                    this.ea.YA.IlO(String.valueOf(i), String.format(pP.IlO(this.ea.BS.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(iMY)));
                } else if (OOq.lEW(this.hp) && !ea()) {
                    this.ea.YA.IlO(String.valueOf(i), pP.IlO(this.ea.BS.getApplicationContext(), "tt_reward_screen_skip_tx"));
                    this.ea.YA.Cc(true);
                } else {
                    this.ea.es.set(true);
                    this.ea.qz.ea();
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                messageObtain.arg1 = i - 1;
                this.zPa.sendMessageDelayed(messageObtain, 1000L);
                tV(i);
            } else {
                if (OOq.lEW(this.hp) && (!OOq.vAh(this.hp) || !this.ea.pP.Bc())) {
                    this.ea.YA.EO();
                    this.ea.YA.Cc(true);
                } else {
                    this.ea.YA.tV(false);
                    this.ea.es.set(true);
                    this.ea.qz.ea();
                }
                if (!this.DmF) {
                    this.pP = true;
                }
            }
            this.ea.ssS.bWL();
        } else {
            if (message.what != 800 || ((nv = this.es) != null && (!nv.isShown() || this.es.tV()))) {
                return true;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                if (message.arg2 != 0) {
                    jSONObject.put("remove_loading_page_reason", message.arg2);
                }
                String strRp = OOq.rp(this.hp);
                IlO ilO = this.ea;
                if (ilO != null && ilO.lMM != null) {
                    String strPP = this.ea.lMM.pP();
                    if (!TextUtils.isEmpty(strPP)) {
                        strRp = strPP;
                    }
                }
                jSONObject.put("playable_url", strRp);
                com.bytedance.sdk.openadsdk.core.widget.NV nv2 = this.es;
                displayDuration = nv2 != null ? nv2.getDisplayDuration() : 0L;
                jSONObject.put(TypedValues.TransitionType.S_DURATION, displayDuration);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RFPM", "handleMessage json error", e);
            }
            com.bytedance.sdk.openadsdk.tV.EO.IlO(this.ea.MY, this.ea.Cc, "remove_loading_page", jSONObject, displayDuration);
            this.zPa.removeMessages(800);
            if (!this.rp.isFinishing()) {
                this.ea.pP.Cc();
            }
        }
        return true;
    }

    public com.bytedance.sdk.openadsdk.rp.Cc bWL() {
        return this.OOq;
    }

    public void vCE(boolean z) {
        if (this.lEW && z && !this.ea.pP.Bc()) {
            com.bytedance.sdk.openadsdk.xF.lEW lew = this.oeT;
            if (lew != null) {
                lew.IlO(1);
            }
            boolean zCL = OOq.cL(this.hp);
            if ((zCL || OOq.vAh(this.hp)) && this.hp.VFH() && !OOq.zPa(this.hp)) {
                Handler handler = this.zPa;
                handler.sendMessageDelayed(handler.obtainMessage(800, 0, 0), 1000L);
            }
            if (zCL) {
                this.ea.pP.lEW();
                this.ea.lMM.MY(true);
                this.ea.lMM.EO(true);
                com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), this.ea.MY, this.bWL, "py_loading_success");
            }
        }
    }

    public boolean ea() {
        return this.kBB;
    }

    public boolean zPa() {
        return this.pP;
    }

    public boolean cl() {
        com.bytedance.sdk.openadsdk.core.widget.NV nv = this.es;
        return nv != null && nv.isShown();
    }

    public com.bytedance.sdk.openadsdk.xF.lEW cL() {
        return this.oeT;
    }
}
