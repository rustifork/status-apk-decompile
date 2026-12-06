package com.composeunstyled.theme;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ThemeKt {
    public static final ComposableSingletons$ThemeKt INSTANCE = new ComposableSingletons$ThemeKt();

    /* JADX INFO: renamed from: lambda$-463669463, reason: not valid java name */
    private static Function3<ThemeBuilder, Composer, Integer, Unit> f87lambda$463669463 = ComposableLambdaKt.composableLambdaInstance(-463669463, false, new Function3<ThemeBuilder, Composer, Integer, Unit>() { // from class: com.composeunstyled.theme.ComposableSingletons$ThemeKt$lambda$-463669463$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ThemeBuilder themeBuilder, Composer composer, Integer num) {
            invoke(themeBuilder, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ThemeBuilder themeBuilder, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(themeBuilder, "<this>");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-463669463, i, -1, "com.composeunstyled.theme.ComposableSingletons$ThemeKt.lambda$-463669463.<anonymous> (Theme.kt:52)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-463669463$core_release, reason: not valid java name */
    public final Function3<ThemeBuilder, Composer, Integer, Unit> m9927getLambda$463669463$core_release() {
        return f87lambda$463669463;
    }
}
