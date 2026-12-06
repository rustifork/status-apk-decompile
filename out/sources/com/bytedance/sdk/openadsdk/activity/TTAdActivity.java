package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.pP;
import com.bytedance.sdk.openadsdk.utils.ea;

/* JADX INFO: loaded from: classes9.dex */
public class TTAdActivity extends TTBaseActivity {
    private MY IlO;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilOEO = pP.IlO().EO();
        com.bytedance.sdk.openadsdk.IlO.EO.MY myTV = pP.IlO().tV();
        oeT oetIlO = com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.rp.tV.MY) null);
        if (oetIlO != null) {
            MY my = new MY(this, oetIlO);
            this.IlO = my;
            my.IlO(this, bundle, ilOEO, myTV);
            com.bytedance.sdk.openadsdk.utils.MY.IlO(oetIlO);
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        MY my = this.IlO;
        if (my != null) {
            my.IlO(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MY my = this.IlO;
        if (my != null) {
            my.IlO((Activity) this);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        MY my = this.IlO;
        if (my != null) {
            my.tV(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        MY my = this.IlO;
        if (my != null) {
            my.EO(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        MY my = this.IlO;
        if (my != null) {
            my.MY(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        MY my = this.IlO;
        if (my != null) {
            my.IlO(z);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        MY my = this.IlO;
        if (my != null) {
            my.Cc(this);
        }
        pP.IlO().IlO((com.bytedance.sdk.openadsdk.IlO.Cc.IlO) null);
        pP.IlO().IlO((com.bytedance.sdk.openadsdk.IlO.EO.MY) null);
        ea.IlO();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        MY my = this.IlO;
        if (my != null) {
            my.IlO(this, bundle);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        MY my = this.IlO;
        if (my == null) {
            super.onBackPressed();
        } else {
            my.vCE();
        }
    }
}
