package io.bidmachine.rendering.internal.view.privacy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import io.bidmachine.rendering.R;
import io.bidmachine.util.UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends Button {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setAllCaps(false);
        setMinHeight(UtilsKt.dpToPx(context, 40.0f));
        setMinWidth(0);
        setGravity(8388627);
        setIncludeFontPadding(false);
        setElevation(0.0f);
        setStateListAnimator(null);
        int iDpToPx = UtilsKt.dpToPx(context, 24.0f);
        int iDpToPx2 = UtilsKt.dpToPx(context, 10.0f);
        int iDpToPx3 = UtilsKt.dpToPx(context, 8.0f);
        setPadding(iDpToPx, iDpToPx2, iDpToPx, iDpToPx2);
        setCompoundDrawablePadding(iDpToPx3);
        setBackgroundResource(R.drawable.bm_bg_privacy_button);
        setTextColor(UtilsKt.getColorCompat(context, R.color.bm_privacy_button_text_color));
    }

    private final Drawable a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            int iDpToPx = UtilsKt.dpToPx(context, 24.0f);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width != iDpToPx || height != iDpToPx) {
                float f = iDpToPx;
                float f2 = width;
                float f3 = height;
                float fMin = Math.min(f / f2, f / f3);
                return new BitmapDrawable(getContext().getResources(), Bitmap.createScaledBitmap(bitmap, (int) (f2 * fMin), (int) (f3 * fMin), true));
            }
        }
        return drawable;
    }

    public final void setActionIcon(Drawable drawable) {
        Drawable drawableMutate;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int colorCompat = UtilsKt.getColorCompat(context, R.color.bm_privacy_button_icon_color);
        if (drawable != null) {
            drawableMutate = a(drawable).mutate();
            drawableMutate.setTint(colorCompat);
        } else {
            drawableMutate = null;
        }
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableMutate, (Drawable) null);
    }
}
