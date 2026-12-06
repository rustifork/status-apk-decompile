package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends MY {
    private final Bitmap EO;
    private final Rect MY = new Rect();
    private final Paint tV = new Paint(1);

    public IlO(Bitmap bitmap, MY my) {
        this.EO = bitmap;
        if (my != null) {
            this.IlO = my.IlO;
        }
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iHeight = rect.height();
        int iWidth = rect.width();
        int width = this.EO.getWidth();
        int height = this.EO.getHeight();
        this.MY.set(0, 0, width, height);
        if (height >= iHeight && width >= iWidth) {
            if (width > iWidth) {
                this.MY.left = (width - iWidth) / 2;
                Rect rect2 = this.MY;
                rect2.right = rect2.left + iWidth;
            }
            if (height > iHeight) {
                this.MY.top = (height - iHeight) / 2;
                Rect rect3 = this.MY;
                rect3.bottom = rect3.top + iHeight;
                return;
            }
            return;
        }
        float f = iHeight;
        float f2 = f * 1.0f;
        float f3 = height;
        float f4 = f2 / f3;
        float f5 = iWidth;
        float f6 = 1.0f * f5;
        float f7 = width;
        if (Math.max(f4, f6 / f7) > f4) {
            int i = (int) ((f2 / f5) * f7);
            this.MY.top = (height - i) / 2;
            Rect rect4 = this.MY;
            rect4.bottom = rect4.top + i;
            return;
        }
        int i2 = (int) ((f6 / f) * f3);
        this.MY.left = (width - i2) / 2;
        Rect rect5 = this.MY;
        rect5.right = rect5.left + i2;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MY
    protected void IlO(Canvas canvas) {
        canvas.drawBitmap(this.EO, this.MY, getBounds(), this.tV);
    }
}
