package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends GradientDrawable {
    protected Path IlO;
    private final Paint MY;

    public MY() {
        this.IlO = new Path();
        Paint paint = new Paint(1);
        this.MY = paint;
        paint.setColor(-1);
    }

    public MY(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.IlO = new Path();
        Paint paint = new Paint(1);
        this.MY = paint;
        paint.setColor(-1);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path = this.IlO;
        if (path == null || path.isEmpty()) {
            IlO(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.MY, 31);
        IlO(canvas);
        this.MY.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.IlO, this.MY);
        this.MY.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    protected void IlO(Canvas canvas) {
        super.draw(canvas);
    }

    public void IlO(int i, int i2, int i3, int i4) {
        this.IlO.addRect(i, i2, i3, i4, Path.Direction.CW);
        invalidateSelf();
    }
}
