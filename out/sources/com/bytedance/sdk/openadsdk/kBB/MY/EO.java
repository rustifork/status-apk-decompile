package com.bytedance.sdk.openadsdk.kBB.MY;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.kBB.MY.Cc;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends MY {
    private int tV;

    @Override // com.bytedance.sdk.openadsdk.kBB.MY.MY
    protected void MY(int i) {
    }

    public EO(Integer num, View view, oeT oet, Cc.IlO ilO) {
        super(num, view, oet, 1000, ilO);
        this.tV = -1;
        MY(view);
    }

    @Override // com.bytedance.sdk.openadsdk.kBB.MY.MY
    protected boolean EO() {
        if (this.IlO == null || this.IlO.get() == null) {
            return false;
        }
        View view = this.IlO.get();
        if (this.tV == -1) {
            MY(view);
        }
        return vCE.IlO(view, this.tV == 1, this.MY.fHv());
    }

    private void MY(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.tV = width * height >= 242500 ? 1 : 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.kBB.MY.MY
    protected void tV() {
        super.tV();
    }

    @Override // com.bytedance.sdk.openadsdk.kBB.MY.MY
    public int vCE() {
        return (this.MY != null && this.MY.WIv() && this.MY.OyN() == 1) ? 1000 : 100;
    }
}
