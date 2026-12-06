package com.mbridge.msdk.config.activity;

import android.os.Bundle;
import android.view.ViewGroup;
import com.mbridge.msdk.foundation.tools.i0;

/* JADX INFO: loaded from: classes13.dex */
public class MBRewardVideoActivity extends BaseActivity {
    ViewGroup b;

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.mbridge.msdk.config.activity.BaseActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(i0.a(getApplicationContext(), "mbridge_activity", "layout"), (ViewGroup) null);
        this.b = viewGroup;
        setContentView(viewGroup);
        this.f6977a = new a(this, this.b);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
