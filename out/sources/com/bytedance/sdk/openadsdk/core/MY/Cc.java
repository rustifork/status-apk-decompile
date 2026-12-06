package com.bytedance.sdk.openadsdk.core.MY;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.MY.EO;
import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: classes9.dex */
public abstract class Cc extends IlO {
    protected abstract void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, int i, int i2, int i3, boolean z);

    public Cc(Context context, oeT oet, String str, int i) {
        super(context, oet, str, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.MY.IlO, com.bytedance.sdk.openadsdk.core.MY.MY, com.bytedance.sdk.openadsdk.core.MY.EO
    public void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        if (IlO(view, z)) {
            IlO(view, f, f2, f3, f4, sparseArray, this.oc, this.OOq, this.wPn, z);
        }
        super.IlO(view, f, f2, f3, f4, sparseArray, z);
    }
}
