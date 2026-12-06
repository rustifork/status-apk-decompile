package com.bytedance.sdk.openadsdk.EO;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends com.bytedance.sdk.openadsdk.core.Cc.lEW {
    private boolean EO;
    private Paint IlO;
    private float MY;
    private int tV;

    public IlO(Context context) {
        super(context);
        IlO();
    }

    private void IlO() {
        this.MY = BS.IlO(getContext(), 8.0f);
        this.IlO = new Paint();
    }

    public void setMinTextSize(float f) {
        if (f <= 0.0f) {
            return;
        }
        this.MY = f;
    }

    private void IlO(String str, int i) {
        if (!this.EO && i > 0) {
            float textSize = getTextSize();
            this.IlO.set(getPaint());
            int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
            float fIlO = IlO(textSize, str);
            while (fIlO > paddingLeft) {
                textSize -= 1.0f;
                this.IlO.setTextSize(textSize);
                if (textSize <= this.MY) {
                    break;
                } else {
                    fIlO = IlO(textSize, str);
                }
            }
            setTextSize(0, textSize);
            this.EO = true;
        }
    }

    private float IlO(float f, String str) {
        this.IlO.setTextSize(f);
        return this.IlO.measureText(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Cc.lEW, android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.tV = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, this.tV);
        } else {
            layoutParams.height = this.tV;
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Cc.lEW, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        int i = this.tV;
        if (i == 0 || layoutParams == null) {
            return;
        }
        layoutParams.height = i;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        IlO(getText().toString(), getWidth());
    }
}
