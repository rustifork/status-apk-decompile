package com.inmobi.media;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Q7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6109a;

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0126 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(View rootView, View adView, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adView, "adView");
        ViewParent parent = rootView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        boolean z4 = viewGroup == null || a(viewGroup, adView, i);
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int iIndexOfChild = viewGroup.indexOfChild(rootView) + 1; iIndexOfChild < childCount; iIndexOfChild++) {
                View childAt = viewGroup.getChildAt(iIndexOfChild);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                if (childAt.getVisibility() == 0) {
                    if (adView instanceof Ej) {
                        if (!(childAt instanceof C4553id)) {
                            if (!(childAt instanceof Mj)) {
                                Map<View, FriendlyObstructionPurpose> friendlyViews = ((Ej) adView).getFriendlyViews();
                                if (!(friendlyViews != null ? friendlyViews.containsKey(childAt) : false)) {
                                    Rect rect = new Rect();
                                    adView.getGlobalVisibleRect(rect);
                                    Rect rect2 = new Rect();
                                    childAt.getGlobalVisibleRect(rect2);
                                    Rect rect3 = new Rect();
                                    boolean intersect = rect3.setIntersect(rect, rect2);
                                    Intrinsics.checkNotNullParameter(rect, "<this>");
                                    int i2 = (rect.bottom - rect.top) * (rect.right - rect.left);
                                    Intrinsics.checkNotNullParameter(rect3, "<this>");
                                    int i3 = i2 - ((rect3.bottom - rect3.top) * (rect3.right - rect3.left));
                                    float configuredArea = (i / 100) * r10.getConfiguredArea();
                                    if (intersect && i3 < configuredArea) {
                                        if (childAt.getAlpha() > 0.3f) {
                                            if (!(childAt instanceof ImageView) || ((ImageView) childAt).getDrawable() == null) {
                                                if (childAt.getBackground() instanceof ColorDrawable) {
                                                    Drawable background = childAt.getBackground();
                                                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                                                    z2 = ((ColorDrawable) background).getColor() == 0;
                                                } else if (childAt.getBackground() == null) {
                                                }
                                                if (childAt.getForeground() instanceof ColorDrawable) {
                                                    Drawable foreground = childAt.getForeground();
                                                    Intrinsics.checkNotNull(foreground, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                                                    z3 = ((ColorDrawable) foreground).getColor() == 0;
                                                } else if (childAt.getForeground() == null) {
                                                }
                                                if (z2 && z3) {
                                                    z = true;
                                                }
                                                if (z) {
                                                    return false;
                                                }
                                            }
                                            z = false;
                                            if (z) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return z4;
    }

    public final boolean b(View view, View view2, int i) {
        if (view2 != null && view2.getVisibility() == 0) {
            if ((view != null ? view.getParent() : null) != null && view2.isShown()) {
                Ej ej = view2 instanceof Ej ? (Ej) view2 : null;
                if (ej == null) {
                    return false;
                }
                if (ej.getPlacementType() != 1 && (ej.getHeight() <= 0 || ej.getWidth() <= 0)) {
                    return false;
                }
                Rect rect = new Rect();
                if (!ej.getGlobalVisibleRect(rect)) {
                    return false;
                }
                this.f6109a = ((long) rect.height()) * ((long) rect.width());
                if (ej.getPlacementType() == 1) {
                    ej.setConfiguredArea(ej.getHeight() * ej.getWidth());
                }
                if (ej.getArea() > 0) {
                    if (((long) 100) * this.f6109a >= ej.getConfiguredArea() * ((long) i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
