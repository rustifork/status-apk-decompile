package com.bytedance.sdk.openadsdk.EO;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class EV extends View {
    private final int IlO;

    public EV(Context context) {
        this(context, Color.parseColor("#25000000"));
    }

    public EV(Context context, int i) {
        super(context);
        setBackgroundColor(i);
        this.IlO = BS.MY(getContext(), 0.66f);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), this.IlO);
    }
}
