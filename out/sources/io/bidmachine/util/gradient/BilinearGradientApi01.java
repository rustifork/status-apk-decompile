package io.bidmachine.util.gradient;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.RectF;
import android.graphics.Shader;
import io.bidmachine.util.ColorUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BilinearGradientApi01.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\n"}, d2 = {"Lio/bidmachine/util/gradient/BilinearGradientApi01;", "Landroid/graphics/BitmapShader;", "bounds", "Landroid/graphics/RectF;", "colors", "", "config", "Landroid/graphics/Bitmap$Config;", "(Landroid/graphics/RectF;[ILandroid/graphics/Bitmap$Config;)V", "Companion", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BilinearGradientApi01 extends BitmapShader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ BilinearGradientApi01(RectF rectF, int[] iArr, Bitmap.Config config, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(rectF, iArr, (i & 4) != 0 ? Bitmap.Config.ARGB_8888 : config);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BilinearGradientApi01(RectF bounds, int[] colors, Bitmap.Config config) {
        super(INSTANCE.createBitmap(bounds, colors, config), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX INFO: compiled from: BilinearGradientApi01.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0002J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\rH\u0003¨\u0006\u000e"}, d2 = {"Lio/bidmachine/util/gradient/BilinearGradientApi01$Companion;", "", "()V", "bilinearGradient", "", "bounds", "Landroid/graphics/RectF;", "colors", "withAlpha", "", "createBitmap", "Landroid/graphics/Bitmap;", "config", "Landroid/graphics/Bitmap$Config;", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        static /* synthetic */ Bitmap createBitmap$default(Companion companion, RectF rectF, int[] iArr, Bitmap.Config config, int i, Object obj) {
            if ((i & 4) != 0) {
                config = Bitmap.Config.ARGB_8888;
            }
            return companion.createBitmap(rectF, iArr, config);
        }

        private final int[] bilinearGradient(RectF bounds, int[] colors, boolean withAlpha) {
            int iWidth = (int) bounds.width();
            int iHeight = (int) bounds.height();
            int[] iArr = new int[iWidth * iHeight];
            for (int i = 0; i < iHeight; i++) {
                float f = iHeight == 1 ? 0.0f : i / (iHeight - 1);
                for (int i2 = 0; i2 < iWidth; i2++) {
                    iArr[(i * iWidth) + i2] = ColorUtils.INSTANCE.blerp(colors[0], colors[1], colors[2], colors[3], iWidth == 1 ? 0.0f : i2 / (iWidth - 1), f, withAlpha);
                }
            }
            return iArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap createBitmap(RectF bounds, int[] colors, Bitmap.Config config) {
            Bitmap bitmapCreateBitmap;
            try {
                Companion companion = this;
                int iWidth = (int) bounds.width();
                int iHeight = (int) bounds.height();
                bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, config);
                bitmapCreateBitmap.setPixels(BilinearGradientApi01.INSTANCE.bilinearGradient(bounds, colors, bitmapCreateBitmap.hasAlpha()), 0, iWidth, 0, 0, iWidth, iHeight);
            } catch (Throwable unused) {
                bitmapCreateBitmap = null;
            }
            if (bitmapCreateBitmap != null) {
                return bitmapCreateBitmap;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(1, 1, config);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(1, 1, config)");
            return bitmapCreateBitmap2;
        }
    }
}
