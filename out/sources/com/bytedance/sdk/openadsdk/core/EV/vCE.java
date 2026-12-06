package com.bytedance.sdk.openadsdk.core.EV;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.core.cl;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    final Set<Pair<View, FriendlyObstructionPurpose>> IlO = new HashSet();
    private Bc MY;

    private vCE() {
        Cc.IlO(cl.IlO());
    }

    private Handler Cc() {
        return com.bytedance.sdk.component.utils.DmF.MY();
    }

    public static vCE IlO() {
        return new vCE();
    }

    public void IlO(final WebView webView) {
        if (webView == null || this.MY != null) {
            return;
        }
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            MY(webView);
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.1
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.MY(webView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(WebView webView) {
        try {
            if (this.MY == null) {
                this.MY = lEW.IlO(webView);
            }
        } catch (Throwable th) {
            oeT.EO("createWebViewSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createWebViewSession");
            map.put("message", th.getMessage());
            Cc.IlO(map);
        }
    }

    public void IlO(final View view, final Set<NV> set) {
        if (this.MY != null || view == null || set == null) {
            return;
        }
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            MY(view, set);
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.4
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.MY(view, (Set<NV>) set);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(View view, Set<NV> set) {
        try {
            if (this.MY == null) {
                this.MY = lEW.IlO(view, set);
            }
        } catch (Throwable th) {
            oeT.EO("createVideoSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createVideoSession");
            map.put("message", th.getMessage());
            Cc.IlO(map);
        }
    }

    public void MY() {
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            vCE();
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.5
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.vCE();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vCE() {
        if (this.MY != null) {
            try {
                IlO((View) null, (FriendlyObstructionPurpose) null);
                this.MY.MY();
            } catch (Throwable unused) {
            }
        }
    }

    public void IlO(final boolean z, final float f) {
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            MY(z, f);
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.6
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.MY(z, f);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(boolean z, float f) {
        if (this.MY != null) {
            try {
                IlO((View) null, (FriendlyObstructionPurpose) null);
                this.MY.IlO(z, f);
            } catch (Throwable unused) {
            }
        }
    }

    public void EO() {
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            Bc();
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.7
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.Bc();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bc() {
        Bc bc = this.MY;
        if (bc != null) {
            try {
                bc.tV();
            } catch (Throwable unused) {
            }
        }
    }

    public void tV() {
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            lEW();
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.8
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.lEW();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lEW() {
        Bc bc = this.MY;
        if (bc != null) {
            try {
                bc.EO();
            } catch (Throwable unused) {
            }
        }
    }

    public void IlO(final View view, final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            MY(view, friendlyObstructionPurpose);
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.9
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.MY(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        Bc bc = this.MY;
        try {
            if (bc == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.IlO.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                bc.IlO(view, friendlyObstructionPurpose);
            }
            if (this.IlO.size() > 0) {
                bc.IlO(this.IlO);
                this.IlO.clear();
            }
        } catch (Throwable unused) {
        }
    }

    public void IlO(final long j, final boolean z) {
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            MY(j, z);
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.10
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.MY(j, z);
                }
            });
        }
    }

    public void MY(long j, boolean z) {
        Bc bc = this.MY;
        if (bc != null) {
            try {
                bc.IlO(j / 1000.0f, z);
            } catch (Throwable unused) {
            }
        }
    }

    public void IlO(final boolean z) {
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            MY(z);
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.2
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.MY(z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(boolean z) {
        Bc bc = this.MY;
        if (bc != null) {
            try {
                bc.IlO(z);
            } catch (Throwable unused) {
            }
        }
    }

    public void IlO(final int i) {
        if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
            MY(i);
        } else {
            Cc().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EV.vCE.3
                @Override // java.lang.Runnable
                public void run() {
                    vCE.this.MY(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(int i) {
        Bc bc = this.MY;
        if (bc != null) {
            try {
                bc.MY(i);
            } catch (Throwable unused) {
            }
        }
    }
}
