package com.ironsource.adqualitysdk.sdk.i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class L0 implements InterfaceC0451 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ M0 f268;

    public L0(M0 m0) {
        this.f268 = m0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0451
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10761(WebView webView, String str, String str2) {
        WeakReference weakReference;
        String strSubstring = str2.substring(0, str2.indexOf(63));
        String strSubstring2 = str2.substring(str2.indexOf(63) + 1);
        if (strSubstring.equals(StringFog.decrypt("RwtzuHnc\n", "NH8R2xi532M=\n"))) {
            this.f268.m10765(webView);
            return;
        }
        if (strSubstring.equals(StringFog.decrypt("IS/phOLa\n", "UluL54O42Rg=\n"))) {
            JSONObject jSONObjectM10763 = M0.m10763(this.f268, strSubstring2);
            M0 m0 = this.f268;
            m0.mo10766(jSONObjectM10763, webView, m0.mo10767(webView));
            return;
        }
        if (strSubstring.equals(StringFog.decrypt("STiXuM4m\n", "Okz1269HHJk=\n"))) {
            JSONObject jSONObjectM107632 = M0.m10763(this.f268, strSubstring2);
            M0 m02 = this.f268;
            Y0 y0 = m02.f274;
            m02.mo10787(jSONObjectM107632, webView, (y0 == null || (weakReference = y0.f389.f290) == null) ? null : (Q0) weakReference.get(), this.f268.mo10767(webView));
            return;
        }
        if (strSubstring.equals(StringFog.decrypt("3dsZNx6m\n", "rq97VH/FCJg=\n"))) {
            JSONObject jSONObjectM107633 = M0.m10763(this.f268, strSubstring2);
            jSONObjectM107633.remove(AbstractC1232.f3801);
            M0 m03 = this.f268;
            m03.mo10782(jSONObjectM107633, webView, m03.mo10767(webView));
            return;
        }
        if (strSubstring.equals(StringFog.decrypt("pssX8GWG\n", "1b91kwTiBZM=\n"))) {
            JSONObject jSONObjectM107634 = M0.m10763(this.f268, strSubstring2);
            try {
                AbstractC1303.m11316(jSONObjectM107634.optString(StringFog.decrypt("EbgK\n", "ZdltXBH4RvY=\n")), jSONObjectM107634.optString(StringFog.decrypt("VmZ9wkM=\n", "MxQQsSS1DOg=\n")), jSONObjectM107634.optString(StringFog.decrypt("TKUmZ7c1\n", "KddFCNNQMx8=\n")), jSONObjectM107634.optString(StringFog.decrypt("TELoLP8=\n", "KTCbWJRJfkA=\n")));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0451
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10762(WebView webView, String str, boolean z) {
        AbstractC5073n.m10819(new I0(this, webView, str, z));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0451
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10759(WebView webView) {
        this.f268.m10765(webView);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0451
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10760(WebView webView, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC1232.f3797, str);
            jSONObject.put(AbstractC1232.f3796, AbstractC1232.f3795);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(AbstractC1232.f3798, jSONObject);
            M0 m0 = this.f268;
            m0.mo10791(jSONObject2, webView, this, m0.mo10767(webView));
        } catch (Exception e) {
            AbstractC1303.m11318(StringFog.decrypt("i/9ari6Rllq40lmWI5iEaQ==\n", "3Jo4+Ef04Rs=\n"), StringFog.decrypt("Entd1/clzz0yaFvR62KMODRqD93zYMI7d2Nc1+s=\n", "VwkvuIUFrE8=\n"), (Throwable) e, false);
        }
    }
}
