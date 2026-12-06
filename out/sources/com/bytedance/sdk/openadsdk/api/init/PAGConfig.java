package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bykv.vk.openvk.IlO.IlO.IlO.EO;
import com.bytedance.sdk.component.Bc.EO.EO;
import com.bytedance.sdk.component.utils.ea;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.core.wPn;
import com.bytedance.sdk.openadsdk.utils.zLG;

/* JADX INFO: loaded from: classes9.dex */
public final class PAGConfig implements InitConfig {
    private static String NV;
    private boolean Bc;
    private String DmF;
    private int EO;
    private String EV;
    private String IlO;
    private boolean MY;
    private String lEW;
    private int tV = -1;
    private int Cc = -1;
    private int vCE = 0;

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isUseTextureView() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getData() {
        return this.DmF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(String str) {
        this.DmF = str;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAppId() {
        return this.IlO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(String str) {
        this.IlO = str;
    }

    public boolean getDebugLog() {
        return this.MY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(boolean z) {
        this.MY = z;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getAppIconId() {
        return this.EO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(int i) {
        this.EO = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(int i) {
        if (i < -1 || i > 1) {
            i = -1;
        }
        this.tV = i;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getGdpr() {
        return this.tV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(int i) {
        this.Cc = i;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getPA() {
        return this.Cc;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getTitleBarTheme() {
        return this.vCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public void tV(int i) {
        this.vCE = i;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isSupportMultiProcess() {
        return this.Bc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(boolean z) {
        this.Bc = z;
        EO.IlO(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(String str) {
        this.lEW = str;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getPackageName() {
        if (TextUtils.isEmpty(this.lEW)) {
            return NV;
        }
        return this.lEW;
    }

    public static void setGDPRConsent(int i) {
        zLG.DmF("setGdpr");
        if (i < -1 || i > 1) {
            i = -1;
        }
        wPn.IlO().MY(i);
    }

    public static int getGDPRConsent() {
        if (!zLG.DmF("getGdpr")) {
            return -1;
        }
        int iMY = wPn.IlO().MY();
        if (iMY == 1) {
            return 0;
        }
        if (iMY == 0) {
            return 1;
        }
        return iMY;
    }

    public static void setPAConsent(int i) {
        if (zLG.DmF("setPAConsent")) {
            if (i == 1 || i == 0) {
                wPn.IlO().Cc(i);
            } else {
                wPn.IlO().Cc(-2);
            }
        }
    }

    public static int getPAConsent() {
        if (zLG.DmF("getPAConsent")) {
            return wPn.IlO().Cc();
        }
        return -1;
    }

    public static void debugLog(boolean z) {
        if (wPn.IlO() != null) {
            if (z) {
                wPn.IlO().EO(1);
                wPn.IlO().IlO();
                return;
            }
            wPn.IlO().EO(0);
            com.bytedance.sdk.component.Bc.EO.EO.IlO(EO.IlO.OFF);
            ea.EO();
            com.bykv.vk.openvk.IlO.IlO.IlO.Bc.EO.MY();
            oeT.MY();
        }
    }

    public static void setAppIconId(int i) {
        if (wPn.IlO() != null) {
            wPn.IlO().tV(i);
        }
    }

    public static void setUserData(String str) {
        if (wPn.IlO() != null) {
            wPn.IlO().MY(str);
        }
    }

    public static void setPackageName(String str) {
        NV = str;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAdxId() {
        return this.EV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tV(String str) {
        this.EV = str;
    }

    public static class Builder {
        private String DmF;
        private int EO;
        private String IlO;
        private boolean MY;
        private String NV;
        private String[] lEW;
        private int tV = -1;
        private int Cc = -1;
        private int vCE = 0;
        private boolean Bc = false;
        private String EV = "";

        public Builder useTextureView(boolean z) {
            return this;
        }

        public Builder setUserData(String str) {
            this.NV = str;
            return this;
        }

        public Builder appId(String str) {
            this.IlO = str;
            return this;
        }

        public Builder debugLog(boolean z) {
            this.MY = z;
            return this;
        }

        public Builder appIcon(int i) {
            this.EO = i;
            return this;
        }

        public Builder setGDPRConsent(int i) {
            this.tV = i;
            return this;
        }

        public Builder setPAConsent(int i) {
            if (i == 0 || i == 1) {
                this.Cc = i;
                return this;
            }
            this.Cc = -2;
            return this;
        }

        public Builder setAdxId(String str) {
            this.EV = str;
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.vCE = i;
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.Bc = z;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.lEW = strArr;
            return this;
        }

        public Builder setPackageName(String str) {
            this.DmF = str;
            return this;
        }

        public PAGConfig build() {
            PAGConfig pAGConfig = new PAGConfig();
            pAGConfig.MY(this.IlO);
            pAGConfig.IlO(this.EO);
            pAGConfig.tV(this.vCE);
            pAGConfig.MY(this.Bc);
            pAGConfig.MY(this.tV);
            pAGConfig.EO(this.Cc);
            pAGConfig.IlO(this.MY);
            pAGConfig.EO(this.DmF);
            pAGConfig.IlO(this.NV);
            pAGConfig.tV(this.EV);
            return pAGConfig;
        }
    }
}
