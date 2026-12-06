package expo.modules.devmenu.compose.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.unit.Dp;
import expo.modules.devmenu.compose.newtheme.NewAppTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DevMenuScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$DevMenuScreenKt {
    public static final ComposableSingletons$DevMenuScreenKt INSTANCE = new ComposableSingletons$DevMenuScreenKt();

    /* JADX INFO: renamed from: lambda$-586806337, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f4194lambda$586806337 = ComposableLambdaKt.composableLambdaInstance(-586806337, false, new Function2<Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.ComposableSingletons$DevMenuScreenKt$lambda$-586806337$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C49@1629L6,49@1589L60:DevMenuScreen.kt#aaq0h9");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-586806337, i, -1, "expo.modules.devmenu.compose.ui.ComposableSingletons$DevMenuScreenKt.lambda$-586806337.<anonymous> (DevMenuScreen.kt:49)");
            }
            MenuIcons.INSTANCE.m14113Reload8s8adOk(Dp.m7925constructorimpl(20), NewAppTheme.INSTANCE.getColors(composer, 6).getIcon().getDefault(), null, composer, 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1901712984, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f4193lambda$1901712984 = ComposableLambdaKt.composableLambdaInstance(-1901712984, false, new Function2<Composer, Integer, Unit>() { // from class: expo.modules.devmenu.compose.ui.ComposableSingletons$DevMenuScreenKt$lambda$-1901712984$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C56@1866L6,56@1828L58:DevMenuScreen.kt#aaq0h9");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1901712984, i, -1, "expo.modules.devmenu.compose.ui.ComposableSingletons$DevMenuScreenKt.lambda$-1901712984.<anonymous> (DevMenuScreen.kt:56)");
            }
            MenuIcons.INSTANCE.m14109Home8s8adOk(Dp.m7925constructorimpl(20), NewAppTheme.INSTANCE.getColors(composer, 6).getIcon().getDefault(), null, composer, 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1901712984$expo_dev_menu_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m14089getLambda$1901712984$expo_dev_menu_release() {
        return f4193lambda$1901712984;
    }

    /* JADX INFO: renamed from: getLambda$-586806337$expo_dev_menu_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m14090getLambda$586806337$expo_dev_menu_release() {
        return f4194lambda$586806337;
    }
}
