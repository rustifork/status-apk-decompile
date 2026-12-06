package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.widget.ImageViewCompat;
import com.moloco.sdk.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes14.dex */
public final class y extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f9431a = 0;

    public static final class a extends ImageView {
        public a(Context context) {
            super(context);
        }

        @Override // android.widget.ImageView, android.view.View
        public void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth() / 2.0f, getHeight());
            super.onDraw(canvas);
            canvas.restore();
        }
    }

    public /* synthetic */ y(Context context, float f, int i, int i2, int i3, int i4, float f2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i5 & 2) != 0 ? 4.8f : f, (i5 & 4) != 0 ? 5 : i, (i5 & 8) != 0 ? 12 : i2, (i5 & 16) != 0 ? -1 : i3, (i5 & 32) != 0 ? -7829368 : i4, (i5 & 64) != 0 ? 9.0f : f2);
    }

    public final ImageView a(Context context, int i, int i2) {
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(i, i));
        imageView.setImageResource(R.drawable.moloco_star);
        ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(i2));
        return imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, float f, int i, int i2, int i3, int i4, float f2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(16);
        int iA = c.a(i2, context);
        int iFloor = (int) Math.floor(f);
        int iRoundToInt = MathKt.roundToInt(10.0f * f) - (iFloor * 10);
        if (1 <= i) {
            int i5 = 1;
            while (true) {
                if (i5 <= iFloor) {
                    addView(a(context, iA, i3));
                } else if (i5 != iFloor + 1 || 1 > iRoundToInt || iRoundToInt >= 10) {
                    addView(a(context, iA, i4));
                } else {
                    addView(a(context, iA, i3, i4));
                }
                if (i5 == i) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        Space space = new Space(context);
        space.setLayoutParams(new LinearLayout.LayoutParams(c.a(4, context), 0));
        addView(space);
        TextView textView = new TextView(context);
        textView.setText(String.valueOf(f));
        textView.setTextColor(-1);
        textView.setTextSize(f2);
        textView.setMaxLines(1);
        addView(textView);
    }

    public final FrameLayout a(Context context, int i, int i2, int i3) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(i, i));
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        imageView.setImageResource(R.drawable.moloco_star);
        ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(i3));
        frameLayout.addView(imageView);
        a aVar = new a(context);
        aVar.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        aVar.setImageResource(R.drawable.moloco_star);
        ImageViewCompat.setImageTintList(aVar, ColorStateList.valueOf(i2));
        frameLayout.addView(aVar);
        return frameLayout;
    }
}
