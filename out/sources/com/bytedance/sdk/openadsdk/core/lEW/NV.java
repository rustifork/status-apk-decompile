package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.tV.DmF;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.google.common.net.HttpHeaders;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class NV extends com.bytedance.sdk.openadsdk.core.widget.IlO.Cc {
    public ArrayList<Integer> IlO;
    private final com.bytedance.sdk.openadsdk.core.model.oeT MY;
    private com.bytedance.sdk.component.adexpress.MY.hp NV;

    public NV(Context context, vSq vsq, com.bytedance.sdk.openadsdk.core.model.oeT oet, com.bytedance.sdk.openadsdk.tV.EV ev, com.bytedance.sdk.component.adexpress.MY.hp hpVar) {
        super(context, vsq, oet.ED(), ev, false);
        this.IlO = new ArrayList<>();
        this.MY = oet;
        this.NV = hpVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.Cc, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    public int IlO() {
        for (Integer num : this.IlO) {
            if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == -1) {
                return num.intValue();
            }
        }
        return TextUtils.isEmpty(tV()) ? -1 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.Cc, android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        String str2;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.IlO.MY.IlO IlO = IlO(webView, str);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (IlO != null) {
                int i = IlO.IlO() != null ? 1 : 2;
                str2 = str;
                try {
                    IlO(jCurrentTimeMillis, jCurrentTimeMillis2, str2, i);
                    if (IlO != null && IlO.MY() != 5) {
                        IlO.MY();
                        this.IlO.add(Integer.valueOf(IlO.MY()));
                    }
                    if (IlO != null && IlO.IlO() != null) {
                        new Object[]{"return WebResourceResponse by cache, url is:", str2};
                        return IlO.IlO();
                    }
                } catch (Throwable th) {
                    th = th;
                    com.bytedance.sdk.component.utils.oeT.IlO("ExpressClient", "shouldInterceptRequest error2", th);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            str2 = str;
        }
        return super.shouldInterceptRequest(webView, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.Cc, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.Bc = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.Cc, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.lEW = false;
        super.onPageStarted(webView, str, bitmap);
    }

    private com.bytedance.sdk.component.adexpress.IlO.MY.IlO IlO(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.zPa zpa = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        new Object[]{"url is:", str};
        if (str.equals("local://pag_open_icon_id") || str.equals(com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO)) {
            com.bytedance.sdk.component.adexpress.IlO.MY.IlO ilO = new com.bytedance.sdk.component.adexpress.IlO.MY.IlO();
            ilO.IlO(5);
            ilO.IlO(Cc());
            return ilO;
        }
        oeT.IlO ilOUvo = this.MY.uvo();
        if (ilOUvo != null && !TextUtils.isEmpty(str) && str.equals(ilOUvo.tV())) {
            com.bytedance.sdk.component.adexpress.IlO.MY.IlO ilO2 = new com.bytedance.sdk.component.adexpress.IlO.MY.IlO();
            ilO2.IlO(5);
            WebResourceResponse webResourceResponseCc = Cc(str);
            ilO2.IlO(webResourceResponseCc);
            boolean z = webResourceResponseCc != null;
            new Object[]{"webview cache result is:", Boolean.valueOf(z)};
            com.bytedance.sdk.openadsdk.core.tV.IlO.IlO().IlO(z);
            return ilO2;
        }
        DmF.IlO IlO = com.bytedance.sdk.component.adexpress.tV.DmF.IlO(str);
        if (IlO != DmF.IlO.IMAGE) {
            Iterator<com.bytedance.sdk.openadsdk.core.model.zPa> it = this.MY.Hg().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.bytedance.sdk.openadsdk.core.model.zPa next = it.next();
                if (!TextUtils.isEmpty(next.IlO()) && !TextUtils.isEmpty(str)) {
                    String strIlO = next.IlO();
                    if (strIlO.startsWith("https")) {
                        strIlO = strIlO.replaceFirst("https", "http");
                    }
                    if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(strIlO)) {
                        zpa = next;
                        break;
                    }
                }
            }
        }
        if (IlO == DmF.IlO.IMAGE || zpa != null) {
            com.bytedance.sdk.component.adexpress.IlO.MY.IlO ilO3 = new com.bytedance.sdk.component.adexpress.IlO.MY.IlO();
            ilO3.IlO(5);
            ilO3.IlO(IlO(str, com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO(this.MY, str)));
            return ilO3;
        }
        return com.bytedance.sdk.component.adexpress.IlO.MY.MY.IlO(str, IlO, "", tV());
    }

    private String tV() {
        com.bytedance.sdk.openadsdk.core.model.oeT oet = this.MY;
        if (oet == null) {
            return null;
        }
        if (oet.uvo() != null) {
            return this.MY.uvo().hp();
        }
        if (this.MY.Ea() != null) {
            return "v3";
        }
        return null;
    }

    private WebResourceResponse Cc() {
        InputStream inputStreamOpenRawResource;
        int iDmF = com.bytedance.sdk.openadsdk.core.DmF.MY().DmF();
        if (iDmF == 0) {
            return null;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.cl.IlO().getResources();
        if (resources != null) {
            try {
                inputStreamOpenRawResource = resources.openRawResource(iDmF);
            } catch (Resources.NotFoundException e) {
                com.bytedance.sdk.component.utils.oeT.EO("ExpressClient", e.toString());
                inputStreamOpenRawResource = null;
            }
        } else {
            inputStreamOpenRawResource = null;
        }
        if (inputStreamOpenRawResource != null) {
            return new WebResourceResponse(DmF.IlO.IMAGE.IlO(), "UTF-8", inputStreamOpenRawResource);
        }
        return null;
    }

    private WebResourceResponse Cc(String str) {
        InputStream inputStreamIlO;
        if (TextUtils.isEmpty(str) || (inputStreamIlO = com.bytedance.sdk.openadsdk.core.tV.IlO.IlO().IlO(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", "UTF-8", inputStreamIlO);
        IlO(webResourceResponse);
        return webResourceResponse;
    }

    private WebResourceResponse IlO(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamIlO = com.bytedance.sdk.openadsdk.DmF.tV.IlO(str, str2);
            if (inputStreamIlO == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(DmF.IlO.IMAGE.IlO(), "utf-8", inputStreamIlO);
            try {
                IlO(webResourceResponse2);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        com.bytedance.sdk.component.utils.oeT.IlO("ExpressClient", "get image WebResourceResponse error", th);
        return webResourceResponse;
    }

    private void IlO(long j, long j2, String str, int i) {
        if (this.vCE == null || this.vCE.MY() == null) {
            return;
        }
        DmF.IlO IlO = com.bytedance.sdk.component.adexpress.tV.DmF.IlO(str);
        if (IlO == DmF.IlO.HTML) {
            this.vCE.MY().IlO(str, j, j2, i);
        } else if (IlO == DmF.IlO.JS) {
            this.vCE.MY().MY(str, j, j2, i);
        }
    }

    private void IlO(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "*");
        webResourceResponse.setResponseHeaders(map);
    }
}
