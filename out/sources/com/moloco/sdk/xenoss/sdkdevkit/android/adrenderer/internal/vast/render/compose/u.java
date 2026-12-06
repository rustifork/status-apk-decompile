package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.moloco.sdk.R;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class u extends FrameLayout {
    public static final int e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j f9695a;
    public final Function0<Unit> b;
    public final Function0<Unit> c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j resource, Function0<Unit> onDisplayed, Function0<Unit> onClick) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(onDisplayed, "onDisplayed");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.f9695a = resource;
        this.b = onDisplayed;
        this.c = onClick;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.moloco_vast_icon_max_size);
        this.d = dimensionPixelSize;
        if (resource instanceof j.a) {
            View viewA = z.a(context, (j.a) resource);
            if (viewA != null) {
                addView(viewA, new FrameLayout.LayoutParams(-1, -1));
                return;
            }
            return;
        }
        if (!(resource instanceof j.b)) {
            throw new NoWhenBranchMatchedException();
        }
        ImageView imageViewA = A.a(context, (j.b) resource);
        imageViewA.setLayoutParams(new ViewGroup.LayoutParams(Math.min(imageViewA.getLayoutParams().width, dimensionPixelSize), Math.min(imageViewA.getLayoutParams().height, dimensionPixelSize)));
        imageViewA.setOnClickListener(new View.OnClickListener() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.u$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u.a(this.f$0, view);
            }
        });
        addView(imageViewA);
    }

    public static final void a(u uVar, View view) {
        uVar.c.invoke();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.invoke();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(a(i, this.d), a(i2, this.d));
    }

    public final int a(int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), i2), View.MeasureSpec.getMode(i) == 1073741824 ? Integer.MIN_VALUE : View.MeasureSpec.getMode(i));
    }
}
