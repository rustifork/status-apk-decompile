package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils;

import android.content.res.Resources;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.IntSize;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f9424a = new c();
    public static final int b = 0;

    public final float a(int i) {
        return i / Resources.getSystem().getDisplayMetrics().density;
    }

    public final a.AbstractC1650a.g b(LayoutCoordinates layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "<this>");
        return new a.AbstractC1650a.g(a(IntSize.m8096getWidthimpl(layoutCoordinates.mo6601getSizeYbymL2g())), a(IntSize.m8095getHeightimpl(layoutCoordinates.mo6601getSizeYbymL2g())));
    }

    public final a.AbstractC1650a.f a(LayoutCoordinates layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "<this>");
        return new a.AbstractC1650a.f(a((int) Offset.m4932getXimpl(LayoutCoordinatesKt.positionInRoot(layoutCoordinates))), a((int) Offset.m4933getYimpl(LayoutCoordinatesKt.positionInRoot(layoutCoordinates))));
    }

    public final a.AbstractC1650a.f a(long j) {
        return new a.AbstractC1650a.f(a((int) Offset.m4932getXimpl(j)), a((int) Offset.m4933getYimpl(j)));
    }

    public final a.AbstractC1650a.c a(LayoutCoordinates layoutCoordinates, a.AbstractC1650a.c.EnumC1652a buttonType) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "<this>");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        return new a.AbstractC1650a.c(buttonType, a(layoutCoordinates), b(layoutCoordinates));
    }

    public final boolean a(a.AbstractC1650a.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return cVar.f().c() > 0.0f && cVar.f().d() > 0.0f;
    }
}
