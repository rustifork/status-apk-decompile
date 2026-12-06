package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.wPn;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.nvX;
import com.bytedance.sdk.openadsdk.core.pP;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.core.widget.IlO.vCE;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.EO;
import com.bytedance.sdk.openadsdk.tV.EV;
import com.bytedance.sdk.openadsdk.tV.NV;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseLandingPageActivity implements com.bytedance.sdk.openadsdk.NV.tV {
    protected vCE.IlO AK;
    protected EV BS;
    protected Context Cc;
    protected int DM;
    protected String DmF;
    protected ImageView EO;
    protected int EV;
    protected String HSR;
    protected com.bytedance.sdk.component.DmF.vCE IlO;
    protected ImageView MY;
    protected vSq NV;
    protected bWL OOq;
    protected com.bytedance.sdk.openadsdk.core.rp.MY.vCE bWL;
    protected String dY;
    protected long ea;
    private int fdM;
    private int hL;
    protected com.bytedance.sdk.openadsdk.core.widget.IlO kBB;
    protected String lEW;
    protected com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE oc;
    protected RelativeLayout oeT;
    protected TextView pP;
    protected FrameLayout rp;
    protected TextView tV;
    protected TextView tl;
    private ILoader uvo;
    protected TextView vAh;
    protected int vCE;
    protected Button wPn;
    protected com.bytedance.sdk.openadsdk.multipro.MY.IlO zLG;
    protected oeT zPa;
    protected int hp = -1;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    protected int f5369cl = 0;
    protected int cL = 0;
    protected int es = 0;
    protected int xF = 0;
    protected String AXM = "ダウンロード";
    protected boolean vSq = false;
    protected boolean lMM = false;
    protected boolean nvX = true;
    protected boolean YA = false;
    protected String mmj = null;
    protected AtomicBoolean ssS = new AtomicBoolean(true);
    protected JSONArray gQ = null;
    private final AtomicInteger KC = new AtomicInteger(0);
    private final AtomicInteger Ea = new AtomicInteger(0);
    private final AtomicInteger Dxv = new AtomicInteger(0);
    protected com.bytedance.sdk.openadsdk.core.MY.IlO quf = null;
    private final EO.MY Jz = new EO.MY() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.MY
        public void IlO(boolean z) {
            TTVideoLandingPageActivity.this.vSq = z;
            if (TTVideoLandingPageActivity.this.isFinishing()) {
                return;
            }
            if (z) {
                BS.IlO((View) TTVideoLandingPageActivity.this.IlO, 8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.rp.getLayoutParams();
                TTVideoLandingPageActivity.this.cL = marginLayoutParams.leftMargin;
                TTVideoLandingPageActivity.this.f5369cl = marginLayoutParams.topMargin;
                TTVideoLandingPageActivity.this.es = marginLayoutParams.width;
                TTVideoLandingPageActivity.this.xF = marginLayoutParams.height;
                marginLayoutParams.width = -1;
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.leftMargin = 0;
                TTVideoLandingPageActivity.this.rp.setLayoutParams(marginLayoutParams);
                return;
            }
            BS.IlO((View) TTVideoLandingPageActivity.this.IlO, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.rp.getLayoutParams();
            marginLayoutParams2.width = TTVideoLandingPageActivity.this.es;
            marginLayoutParams2.height = TTVideoLandingPageActivity.this.xF;
            marginLayoutParams2.leftMargin = TTVideoLandingPageActivity.this.cL;
            marginLayoutParams2.topMargin = TTVideoLandingPageActivity.this.f5369cl;
            TTVideoLandingPageActivity.this.rp.setLayoutParams(marginLayoutParams2);
        }
    };
    private final wPn.IlO wD = new wPn.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        @Override // com.bytedance.sdk.component.utils.wPn.IlO
        public void IlO(Context context, Intent intent, boolean z, final int i) {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    IlO(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void IlO(int i) {
            if (TTVideoLandingPageActivity.this.DM == 0 && i != 0 && TTVideoLandingPageActivity.this.IlO != null && TTVideoLandingPageActivity.this.mmj != null) {
                TTVideoLandingPageActivity.this.IlO.a_(TTVideoLandingPageActivity.this.mmj);
            }
            if (TTVideoLandingPageActivity.this.bWL != null && TTVideoLandingPageActivity.this.bWL.getNativeVideoController() != null && !TTVideoLandingPageActivity.this.lMM && TTVideoLandingPageActivity.this.DM != i) {
                TTVideoLandingPageActivity.this.bWL.getNativeVideoController().EO(i);
            }
            TTVideoLandingPageActivity.this.DM = i;
        }
    };

    protected abstract boolean Cc();

    protected abstract View IlO();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.bWL.Cc()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            cl.MY(this);
        } catch (Throwable unused2) {
        }
        this.DM = xF.EO(getApplicationContext());
        try {
            setContentView(IlO());
            this.Cc = this;
            Intent intent = getIntent();
            this.vCE = intent.getIntExtra("sdk_version", 1);
            this.lEW = intent.getStringExtra("adid");
            this.DmF = intent.getStringExtra("log_extra");
            this.EV = intent.getIntExtra("source", -1);
            this.mmj = intent.getStringExtra("url");
            String stringExtra = intent.getStringExtra("web_title");
            this.dY = intent.getStringExtra("event_tag");
            this.HSR = intent.getStringExtra("gecko_id");
            this.YA = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.ea = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.zPa = com.bytedance.sdk.openadsdk.core.MY.IlO(new JSONObject(stringExtra3));
                    } catch (Exception unused3) {
                    }
                }
                oeT oet = this.zPa;
                if (oet != null) {
                    this.hp = oet.uI();
                }
            } else {
                oeT oetMY = pP.IlO().MY();
                this.zPa = oetMY;
                if (oetMY != null) {
                    this.hp = oetMY.uI();
                }
                pP.IlO().vCE();
            }
            if (this.zPa == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.HSR)) {
                this.uvo = com.bytedance.sdk.openadsdk.Bc.MY.IlO().MY();
                int iIlO = com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(this.uvo, this.HSR);
                this.fdM = iIlO;
                this.hL = iIlO > 0 ? 2 : 0;
            }
            if (stringExtra2 != null) {
                try {
                    this.zLG = com.bytedance.sdk.openadsdk.multipro.MY.IlO.IlO(new JSONObject(stringExtra2));
                } catch (Exception unused4) {
                }
                com.bytedance.sdk.openadsdk.multipro.MY.IlO ilO = this.zLG;
                if (ilO != null) {
                    this.ea = ilO.Bc;
                }
            }
            if (bundle != null) {
                String string = bundle.getString("material_meta");
                if (this.zPa == null) {
                    try {
                        this.zPa = com.bytedance.sdk.openadsdk.core.MY.IlO(new JSONObject(string));
                    } catch (Throwable unused5) {
                    }
                }
                long j = bundle.getLong("video_play_position");
                if (j > 0) {
                    this.ea = j;
                }
            }
            EO();
            DmF();
            hp();
            IlO(4);
            if (this.IlO != null) {
                com.bytedance.sdk.openadsdk.core.widget.IlO.EO.IlO(this.Cc).IlO(true).MY(false).IlO(this.IlO.getWebView());
                EV evMY = new EV(this.zPa, this.IlO.getWebView(), new NV() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.tV.NV
                    public void IlO(int i) {
                        EO.IlO.IlO(TTVideoLandingPageActivity.this.fdM, TTVideoLandingPageActivity.this.Dxv.get(), TTVideoLandingPageActivity.this.Ea.get(), TTVideoLandingPageActivity.this.KC.get() - TTVideoLandingPageActivity.this.Ea.get(), TTVideoLandingPageActivity.this.zPa, "landingpage_split_screen", i);
                    }
                }, this.hL).MY(true);
                this.BS = evMY;
                this.AK = evMY.IlO;
                this.BS.IlO("landingpage_split_screen");
            }
            com.bytedance.sdk.component.DmF.vCE vce = this.IlO;
            if (vce != null) {
                vce.setLandingPage(true);
                this.IlO.setTag("landingpage_split_screen");
                this.IlO.setMaterialMeta(this.zPa.Ct());
                this.IlO.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.Cc(this.Cc, this.NV, this.lEW, this.BS, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.Cc, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        try {
                            if (!TextUtils.isEmpty(TTVideoLandingPageActivity.this.HSR)) {
                                TTVideoLandingPageActivity.this.KC.incrementAndGet();
                                WebResourceResponseModel webResourceResponseModelIlO = com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(TTVideoLandingPageActivity.this.uvo, TTVideoLandingPageActivity.this.HSR, str);
                                if (webResourceResponseModelIlO != null && webResourceResponseModelIlO.getWebResourceResponse() != null) {
                                    TTVideoLandingPageActivity.this.Ea.incrementAndGet();
                                    return webResourceResponseModelIlO.getWebResourceResponse();
                                }
                                if (webResourceResponseModelIlO != null && webResourceResponseModelIlO.getMsg() == 2) {
                                    TTVideoLandingPageActivity.this.Dxv.incrementAndGet();
                                }
                                return super.shouldInterceptRequest(webView, str);
                            }
                            return super.shouldInterceptRequest(webView, str);
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.oeT.IlO("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str);
                        }
                    }
                });
                com.bytedance.sdk.component.DmF.vCE vce2 = this.IlO;
                vce2.setUserAgentString(com.bytedance.sdk.openadsdk.utils.xF.IlO(vce2.getWebView(), this.vCE));
            }
            com.bytedance.sdk.component.DmF.vCE vce3 = this.IlO;
            if (vce3 != null) {
                vce3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.tV.EO.IlO(this.zPa, "landingpage_split_screen", this.hL);
            com.bytedance.sdk.openadsdk.utils.oeT.IlO(this.IlO, this.mmj);
            this.IlO.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.tV(this.NV, this.BS) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.tV, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                }
            });
            this.IlO.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    if (TTVideoLandingPageActivity.this.oc != null) {
                        TTVideoLandingPageActivity.this.oc.tV();
                    }
                }
            });
            TextView textView = this.tV;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra)) {
                    stringExtra = com.bytedance.sdk.component.utils.pP.IlO(this, "tt_web_title_default");
                }
                textView.setText(stringExtra);
            }
            NV();
            tV();
            rp();
            EO.IlO.IlO(SystemClock.elapsedRealtime() - jElapsedRealtime, this.zPa, "landingpage_split_screen", this.uvo, this.HSR);
        } catch (Throwable unused6) {
            finish();
        }
    }

    private void rp() {
        oeT oet = this.zPa;
        if (oet == null || oet.Jz() != 4) {
            return;
        }
        this.OOq.setVisibility(0);
        Button button = (Button) findViewById(zPa.VH);
        this.wPn = button;
        if (button != null) {
            IlO(MY());
            this.wPn.setOnClickListener(this.quf);
            this.wPn.setOnTouchListener(this.quf);
        }
    }

    protected String MY() {
        oeT oet = this.zPa;
        if (oet != null && !TextUtils.isEmpty(oet.aa())) {
            this.AXM = this.zPa.aa();
        }
        return this.AXM;
    }

    private void IlO(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.wPn) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                if (TTVideoLandingPageActivity.this.wPn == null || TTVideoLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.wPn.setText(str);
            }
        });
    }

    protected void EO() {
        this.OOq = (bWL) findViewById(zPa.wD);
        this.IlO = (com.bytedance.sdk.component.DmF.vCE) findViewById(zPa.quf);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.MY = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTVideoLandingPageActivity.this.IlO != null) {
                        if (TTVideoLandingPageActivity.this.AK != null) {
                            TTVideoLandingPageActivity.this.AK.IlO();
                        }
                        if (!TTVideoLandingPageActivity.this.IlO.DmF()) {
                            if (TTVideoLandingPageActivity.this.cl()) {
                                TTVideoLandingPageActivity.this.onBackPressed();
                                return;
                            } else {
                                com.bytedance.sdk.openadsdk.tV.EO.IlO(TTVideoLandingPageActivity.this.zPa, "embeded_ad", "detail_back", TTVideoLandingPageActivity.this.vCE(), TTVideoLandingPageActivity.this.Bc(), (TTVideoLandingPageActivity.this.bWL == null || TTVideoLandingPageActivity.this.bWL.getNativeVideoController() == null) ? null : zLG.IlO(TTVideoLandingPageActivity.this.zPa, TTVideoLandingPageActivity.this.bWL.getNativeVideoController().vCE(), TTVideoLandingPageActivity.this.bWL.getNativeVideoController().NV()), (Bc) null);
                                TTVideoLandingPageActivity.this.finish();
                                return;
                            }
                        }
                        TTVideoLandingPageActivity.this.IlO.NV();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce != null) {
            vce.setIsAutoPlay(this.YA);
        }
        ImageView imageView2 = (ImageView) findViewById(zPa.zLG);
        this.EO = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTVideoLandingPageActivity.this.bWL != null) {
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(TTVideoLandingPageActivity.this.zPa, "embeded_ad", "detail_skip", TTVideoLandingPageActivity.this.vCE(), TTVideoLandingPageActivity.this.Bc(), TTVideoLandingPageActivity.this.bWL.getNativeVideoController() != null ? zLG.IlO(TTVideoLandingPageActivity.this.zPa, TTVideoLandingPageActivity.this.bWL.getNativeVideoController().vCE(), TTVideoLandingPageActivity.this.bWL.getNativeVideoController().NV()) : null, (Bc) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.tV = (TextView) findViewById(zPa.KT);
        this.rp = (FrameLayout) findViewById(zPa.DM);
        this.oeT = (RelativeLayout) findViewById(zPa.BS);
        this.vAh = (TextView) findViewById(zPa.gQ);
        this.pP = (TextView) findViewById(zPa.HSR);
        this.tl = (TextView) findViewById(zPa.AK);
        this.kBB = (com.bytedance.sdk.openadsdk.core.widget.IlO) findViewById(zPa.ssS);
        lEW();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rp();
    }

    protected void tV() {
        if (Cc()) {
            try {
                com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = new com.bytedance.sdk.openadsdk.core.rp.MY.vCE(this.Cc, this.zPa, true, null);
                this.bWL = vce;
                if (vce.getNativeVideoController() != null) {
                    this.bWL.getNativeVideoController().IlO(false);
                }
                if (this.lMM) {
                    this.rp.setVisibility(0);
                    this.rp.removeAllViews();
                    this.rp.addView(this.bWL);
                    this.bWL.MY(true);
                } else {
                    if (!this.YA) {
                        this.ea = 0L;
                    }
                    if (this.zLG != null && this.bWL.getNativeVideoController() != null) {
                        this.bWL.getNativeVideoController().EO(this.zLG.Bc);
                        this.bWL.getNativeVideoController().tV(this.zLG.Cc);
                        this.bWL.IlO(cl.tV().MY(String.valueOf(this.zPa.hFV())), "landingPageInit");
                    }
                    if (this.bWL.IlO(this.ea, this.nvX, this.lMM)) {
                        this.rp.setVisibility(0);
                        this.rp.removeAllViews();
                        this.rp.addView(this.bWL);
                    }
                    if (this.bWL.getNativeVideoController() != null) {
                        this.bWL.getNativeVideoController().IlO(false);
                        this.bWL.getNativeVideoController().IlO(this.Jz);
                    }
                }
                String strIlO = this.zPa.Hg().get(0).IlO();
                com.bytedance.sdk.openadsdk.DmF.tV.IlO().IlO(strIlO).IlO(this.zPa.Hg().get(0).MY()).MY(this.zPa.Hg().get(0).EO()).Cc(BS.Cc(cl.IlO())).tV(BS.EO(cl.IlO())).EO(2).IlO(new com.bytedance.sdk.openadsdk.DmF.MY(this.zPa, strIlO, new com.bytedance.sdk.component.Cc.zPa() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.Cc.zPa
                    public void IlO(int i, String str, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.Cc.zPa
                    public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
                        try {
                            Object objMY = ev.MY();
                            if (objMY instanceof Bitmap) {
                                new IlO((Bitmap) objMY, TTVideoLandingPageActivity.this.bWL.getNativeVideoController().EV()).execute(new Void[0]);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.bWL.findViewById(520093726).setOnTouchListener(null);
                this.bWL.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.EO("TTVideoLandingPage", e.getMessage());
                if (this.bWL == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e);
                }
            }
            if (this.DM == 0) {
                try {
                    Toast.makeText(this, com.bytedance.sdk.component.utils.pP.IlO(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    protected long vCE() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce == null || vce.getNativeVideoController() == null) {
            return 0L;
        }
        return this.bWL.getNativeVideoController().lEW();
    }

    protected int Bc() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce == null || vce.getNativeVideoController() == null) {
            return 0;
        }
        return this.bWL.getNativeVideoController().DmF();
    }

    protected void lEW() {
        String strHL;
        oeT oet = this.zPa;
        if (oet == null || oet.Jz() != 4) {
            return;
        }
        BS.IlO((View) this.oeT, 0);
        if (!TextUtils.isEmpty(this.zPa.dm())) {
            strHL = this.zPa.dm();
        } else if (!TextUtils.isEmpty(this.zPa.gm())) {
            strHL = this.zPa.gm();
        } else if (TextUtils.isEmpty(this.zPa.hL())) {
            strHL = "";
        } else {
            strHL = this.zPa.hL();
        }
        if (this.zPa.HTA() != null && this.zPa.HTA().IlO() != null) {
            BS.IlO((View) this.kBB, 0);
            BS.IlO((View) this.vAh, 4);
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.zPa.HTA(), this.kBB, this.zPa);
        } else if (!TextUtils.isEmpty(strHL)) {
            BS.IlO((View) this.kBB, 4);
            BS.IlO((View) this.vAh, 0);
            this.vAh.setText(strHL.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.zPa.aa())) {
            this.tl.setText(this.zPa.aa());
        }
        if (!TextUtils.isEmpty(strHL)) {
            this.pP.setText(strHL);
        }
        BS.IlO((View) this.pP, 0);
        BS.IlO((View) this.tl, 0);
    }

    public void DmF() {
        oeT oet = this.zPa;
        if (oet == null) {
            return;
        }
        this.oc = com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc.IlO(this, oet, this.dY);
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO = new com.bytedance.sdk.openadsdk.core.MY.IlO(this, this.zPa, this.dY, this.EV);
        this.quf = ilO;
        ilO.IlO(false);
        this.quf.EO(true);
        this.tl.setOnClickListener(this.quf);
        this.tl.setOnTouchListener(this.quf);
        this.quf.IlO(this.oc);
    }

    private void hp() {
        vSq vsq = new vSq(this);
        this.NV = vsq;
        vsq.MY(this.IlO).EO(this.lEW).tV(this.DmF).MY(this.EV).IlO(this.zPa).IlO(this.zPa.quf()).IlO(this.IlO).MY("landingpage_split_screen").Cc(this.zPa.tcT());
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce;
        if (this.vSq && (vce = this.bWL) != null && vce.getNativeVideoController() != null) {
            this.bWL.getNativeVideoController().Cc(null, null);
            this.vSq = false;
        } else if (cl() && !this.ssS.getAndSet(true)) {
            cL();
            IlO(0);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        oeT oet = this.zPa;
        bundle.putString("material_meta", oet != null ? oet.eDn().toString() : null);
        bundle.putLong("video_play_position", this.ea);
        bundle.putBoolean("is_complete", this.lMM);
        long jCc = this.ea;
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce != null && vce.getNativeVideoController() != null) {
            jCc = this.bWL.getNativeVideoController().Cc();
        }
        bundle.putLong("video_play_position", jCc);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.nvX) {
            bWL();
        }
        this.nvX = false;
        vSq vsq = this.NV;
        if (vsq != null) {
            vsq.EV();
        }
        EV ev = this.BS;
        if (ev != null) {
            ev.Bc();
        }
    }

    private void bWL() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce == null || vce.getNativeVideoController() == null || zPa()) {
            return;
        }
        this.bWL.bWL();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        ea();
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce == null || vce.getNativeVideoController() == null) {
            return;
        }
        IlO(this.bWL.getNativeVideoController());
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        EV ev = this.BS;
        if (ev != null) {
            ev.lEW();
        }
    }

    private void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo) {
        this.lMM = this.lMM || eo.rp();
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.TRUE);
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_isfromvideodetailpage", Boolean.TRUE);
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.lMM));
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(eo.Cc()));
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(eo.lEW() + eo.vCE()));
        com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_duration", Long.valueOf(eo.lEW()));
    }

    private void ea() {
        if (this.bWL == null || zPa()) {
            return;
        }
        this.bWL.bWL();
    }

    private boolean zPa() {
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce = this.bWL;
        if (vce == null || vce.getNativeVideoController() == null) {
            return true;
        }
        return this.bWL.getNativeVideoController().rp();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        EV();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.zPa.vCE(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.DmF.vCE vce = this.IlO;
        if (vce != null) {
            nvX.IlO(vce.getWebView());
        }
        this.IlO = null;
        vSq vsq = this.NV;
        if (vsq != null) {
            vsq.rp();
        }
        com.bytedance.sdk.openadsdk.core.rp.MY.vCE vce2 = this.bWL;
        if (vce2 != null && vce2.getNativeVideoController() != null) {
            this.bWL.getNativeVideoController().tV();
        }
        this.bWL = null;
        this.zPa = null;
        EV ev = this.BS;
        if (ev != null) {
            ev.tV(true);
        }
        if (!TextUtils.isEmpty(this.HSR)) {
            EO.IlO.IlO(this.Ea.get(), this.KC.get(), this.zPa);
        }
        com.bytedance.sdk.openadsdk.Bc.MY.IlO().IlO(this.uvo);
    }

    protected void NV() {
        wPn.IlO(this.wD, this.Cc);
    }

    protected void EV() {
        try {
            wPn.IlO(this.wD);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cl() {
        return !TextUtils.isEmpty(this.mmj) && this.mmj.contains("__luban_sdk");
    }

    private void IlO(final int i) {
        if (this.EO == null || !cl()) {
            return;
        }
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                BS.IlO((View) TTVideoLandingPageActivity.this.EO, i);
            }
        });
    }

    private void cL() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.NV.IlO("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.NV.tV
    public void IlO(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.gQ = jSONArray;
    }

    private static class IlO extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap IlO;
        private final WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY> MY;

        private IlO(Bitmap bitmap, com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my) {
            this.IlO = bitmap;
            this.MY = new WeakReference<>(my);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap bitmapIlO = com.bytedance.sdk.component.adexpress.tV.IlO.IlO(cl.IlO(), this.IlO, 25);
                if (bitmapIlO == null) {
                    return null;
                }
                return new BitmapDrawable(cl.IlO().getResources(), bitmapIlO);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.EO("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY> weakReference;
            if (drawable == null || (weakReference = this.MY) == null || weakReference.get() == null) {
                return;
            }
            this.MY.get().IlO(drawable);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.tV.IlO(this, this.zPa);
    }
}
