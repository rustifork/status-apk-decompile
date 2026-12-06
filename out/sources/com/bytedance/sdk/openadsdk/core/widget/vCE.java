package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends com.bytedance.sdk.openadsdk.core.Cc.tV {
    private float IlO;
    private int MY;

    public vCE(Context context) {
        super(context);
        this.IlO = 2.25f;
        this.MY = 12;
        IlO();
    }

    public vCE(Context context, int i, float f) {
        super(context);
        this.IlO = f;
        this.MY = i;
        IlO();
    }

    private void IlO() {
        setBackground(tV.IlO());
        setImageResource(pP.tV(getContext(), "tt_close_btn"));
        int iMY = BS.MY(getContext(), this.IlO);
        setPadding(iMY, iMY, iMY, iMY);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Cc.tV, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int iMY = BS.MY(getContext(), this.MY);
            layoutParams.width = iMY;
            layoutParams.height = iMY;
        }
        super.setLayoutParams(layoutParams);
    }

    public static com.bytedance.sdk.openadsdk.core.Cc.tV IlO(Context context) {
        return new vCE(context);
    }

    public static com.bytedance.sdk.openadsdk.core.Cc.tV MY(Context context) {
        return new vCE(context, 28, 5.0f);
    }
}
