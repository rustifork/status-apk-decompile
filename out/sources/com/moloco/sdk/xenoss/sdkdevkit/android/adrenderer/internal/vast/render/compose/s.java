package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class s extends FrameLayout {
    public static final int l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0<Unit> f9682a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final int f;
    public final int g;
    public final LinearLayout h;
    public final ImageView i;
    public final Space j;
    public final TextView k;

    public static final class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), s.this.e);
        }
    }

    public /* synthetic */ s(Context context, String str, String str2, int i, int i2, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.b.a(context) : i, (i3 & 16) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.b.a(context) : i2, function0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.g), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    public final void setImageUri(String str) {
        if (str == null || str.length() == 0) {
            this.i.setVisibility(8);
            this.j.setVisibility(8);
        } else {
            this.i.setVisibility(0);
            this.j.setVisibility(0);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.k.a(this.i, str);
        }
    }

    public static final void a(s sVar, View view) {
        sVar.f9682a.invoke();
    }

    public final void a() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            setForeground(typedArrayObtainStyledAttributes.getDrawable(0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, String text, String str, int i, int i2, Function0<Unit> onCTAClick) {
        Drawable drawableMutate;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onCTAClick, "onCTAClick");
        this.f9682a = onCTAClick;
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.moloco.sdk.R.dimen.moloco_vast_cta_inner_padding);
        this.b = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(com.moloco.sdk.R.dimen.moloco_vast_cta_image_size);
        this.c = dimensionPixelSize2;
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(com.moloco.sdk.R.dimen.moloco_vast_cta_stroke_width);
        this.d = dimensionPixelSize3;
        this.e = getResources().getDimension(com.moloco.sdk.R.dimen.moloco_vast_cta_corner_radius);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(com.moloco.sdk.R.dimen.moloco_vast_cta_min_width);
        this.f = dimensionPixelSize4;
        this.g = getResources().getDimensionPixelSize(com.moloco.sdk.R.dimen.moloco_vast_cta_max_width);
        setLayoutParams(new FrameLayout.LayoutParams(-2, getResources().getDimensionPixelSize(com.moloco.sdk.R.dimen.moloco_vast_cta_height)));
        setMinimumWidth(dimensionPixelSize4);
        Drawable drawable = ContextCompat.getDrawable(context, com.moloco.sdk.R.drawable.moloco_vast_cta_background);
        Drawable drawable2 = null;
        drawable2 = null;
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                gradientDrawable.setStroke(dimensionPixelSize3, i);
            }
            drawable2 = drawableMutate;
        }
        setBackground(drawable2);
        a();
        setClickable(true);
        setFocusable(true);
        super.setOnClickListener(new View.OnClickListener() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.s$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s.a(this.f$0, view);
            }
        });
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        linearLayout.setLayoutTransition(layoutTransition);
        this.h = linearLayout;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2));
        imageView.setVisibility(8);
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new a());
        this.i = imageView;
        Space space = new Space(context);
        space.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, -1));
        space.setVisibility(8);
        this.j = space;
        TextView textView = new TextView(context);
        textView.setMaxLines(1);
        textView.setText(text);
        textView.setTextColor(i2);
        this.k = textView;
        linearLayout.addView(imageView);
        linearLayout.addView(space);
        linearLayout.addView(textView);
        addView(linearLayout, new FrameLayout.LayoutParams(-2, -1, 17));
        setImageUri(str);
    }
}
