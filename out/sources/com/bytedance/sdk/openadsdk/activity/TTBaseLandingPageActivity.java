package com.bytedance.sdk.openadsdk.activity;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes9.dex */
public class TTBaseLandingPageActivity extends TTBaseActivity {
    private long IlO;
    private long MY;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (com.bytedance.sdk.openadsdk.utils.Cc.EO()) {
            this.MY = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.MY > 0) {
            this.IlO += SystemClock.elapsedRealtime() - this.MY;
            this.MY = 0L;
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        long j = this.IlO;
        if (j > 0) {
            com.bytedance.sdk.openadsdk.utils.Cc.IlO(j);
        }
    }
}
