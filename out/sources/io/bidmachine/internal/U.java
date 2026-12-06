package io.bidmachine.internal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import io.bidmachine.util.gradient.GradientDrawable;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U f10790a = new U();

    private U() {
    }

    public static final C6217l a(Context context, C6216k disclaimerData, View baseAutoSizeView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(disclaimerData, "disclaimerData");
        Intrinsics.checkNotNullParameter(baseAutoSizeView, "baseAutoSizeView");
        C6217l c6217l = new C6217l(context.getApplicationContext());
        String strB = disclaimerData.b();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = strB.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
        c6217l.setText(upperCase);
        c6217l.setPadding(0, 0, 0, 0);
        c6217l.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, Color.argb(150, 0, 0, 0)}));
        c6217l.setTextColor(-1);
        c6217l.setLetterSpacing(0.0f);
        c6217l.setLineSpacing(0.0f, 1.0f);
        c6217l.setIncludeFontPadding(false);
        try {
            c6217l.setTypeface(Typeface.create("sans-serif-light", 0));
            Unit unit = Unit.INSTANCE;
        } catch (Throwable unused) {
        }
        c6217l.a(baseAutoSizeView, disclaimerData.a());
        return c6217l;
    }
}
