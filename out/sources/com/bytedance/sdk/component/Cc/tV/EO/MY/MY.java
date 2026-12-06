package com.bytedance.sdk.component.Cc.tV.EO.MY;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static final ImageView.ScaleType IlO = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config MY = Bitmap.Config.ARGB_4444;
    private final int Bc;
    private int Cc;
    private final Bitmap.Config EO;
    private final ImageView.ScaleType lEW;
    private int tV;
    private final int vCE;
    private final int DmF = 1280;
    private final int NV = 83886080;

    private static int IlO(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        }
        if (i2 == 0) {
            return i;
        }
        double d = ((double) i4) / ((double) i3);
        double d2 = i2;
        return ((double) i) * d > d2 ? (int) (d2 / d) : i;
    }

    public MY(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.EO = config;
        this.tV = i;
        this.Cc = i2;
        this.lEW = scaleType;
        this.vCE = i3;
        this.Bc = i4;
        IlO(i, i2);
    }

    static int IlO(int i, int i2, int i3, int i4, int i5, int i6) {
        double dMin = Math.min(((double) i) / ((double) i3), ((double) i2) / ((double) i4));
        if (i5 > 0 && i6 > 0) {
            dMin = Math.max(dMin, Math.min(((double) Math.max(i, i2)) / ((double) Math.max(i5, i6)), ((double) Math.min(i, i2)) / ((double) Math.min(i5, i6))));
        }
        return Integer.highestOneBit((int) dMin);
    }

    public Bitmap IlO(byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.tV == 0 && this.Cc == 0) {
            options.inPreferredConfig = this.EO;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int iIlO = IlO(this.tV, this.Cc, i, i2);
            int iIlO2 = IlO(this.Cc, this.tV, i2, i);
            options.inJustDecodeBounds = false;
            options.inSampleSize = IlO(i, i2, iIlO, iIlO2, this.vCE, this.Bc);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iIlO || bitmapDecodeByteArray.getHeight() > iIlO2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iIlO, iIlO2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 83886080) {
            int width = bitmapDecodeByteArray.getWidth() / 2;
            int height = bitmapDecodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                if (bitmapCreateScaledBitmap2 != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateScaledBitmap2;
            }
        }
        return bitmapDecodeByteArray;
    }

    private void IlO(int i, int i2) {
        if (i > 1280 && i2 > 1280) {
            if (i > i2) {
                this.tV = 1280;
                this.Cc = (i2 * 1280) / i;
                return;
            } else {
                this.tV = (i * 1280) / i2;
                this.Cc = 1280;
                return;
            }
        }
        if (i > 1280) {
            this.tV = 1280;
            this.Cc = (i2 * 1280) / i;
        } else if (i2 > 1280) {
            this.tV = (i * 1280) / i2;
            this.Cc = 1280;
        }
    }
}
