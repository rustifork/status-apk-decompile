package defpackage;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.draw.ScaleKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.composeunstyled.IconKt;
import com.google.common.net.HttpHeaders;
import defpackage.FloatingActionButtonContent;
import expo.modules.devmenu.R;
import expo.modules.devmenu.compose.newtheme.NewAppTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: FloatingActionButtonContentKt, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FloatingActionButtonContent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aA\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"FloatingActionButtonContent", "", "modifier", "Landroidx/compose/ui/Modifier;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "onRefreshPress", "Lkotlin/Function0;", "onEllipsisPress", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "VerticalActionPillPreview", "(Landroidx/compose/runtime/Composer;I)V", "expo-dev-menu_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FloatingActionButtonContent {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingActionButtonContent$lambda$7(Modifier modifier, MutableInteractionSource mutableInteractionSource, Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        FloatingActionButtonContent(modifier, mutableInteractionSource, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerticalActionPillPreview$lambda$9(int i, Composer composer, int i2) {
        VerticalActionPillPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FloatingActionButtonContent(Modifier modifier, MutableInteractionSource mutableInteractionSource, Function0<Unit> function0, Function0<Unit> function02, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        MutableInteractionSource mutableInteractionSource2;
        int i4;
        Function0<Unit> function03;
        int i5;
        Function0<Unit> function04;
        MutableInteractionSource mutableInteractionSource3;
        Function0<Unit> function05;
        Object objRememberedValue;
        Object objRememberedValue2;
        Object objRememberedValue3;
        final Modifier modifier3;
        final MutableInteractionSource mutableInteractionSource4;
        final Function0<Unit> function06;
        final Function0<Unit> function07;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-348550790);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FloatingActionButtonContent)P(1!1,3)36@1585L39,37@1657L2,38@1693L2,43@1838L27,44@1888L27,45@1930L24,52@2098L6,56@2202L6,60@2290L2293,47@1958L2625:FloatingActionButtonContent.kt");
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                i3 |= composerStartRestartGroup.changed(mutableInteractionSource2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    function03 = function0;
                    i3 |= composerStartRestartGroup.changedInstance(function03) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & 3072) == 0) {
                        function04 = function02;
                        i3 |= composerStartRestartGroup.changedInstance(function04) ? 2048 : 1024;
                    }
                    if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                        Modifier modifier4 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                        if (i7 == 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FloatingActionButtonContent.kt#9igjgp");
                            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (i4 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FloatingActionButtonContent.kt#9igjgp");
                            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function0() { // from class: FloatingActionButtonContentKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function03 = (Function0) objRememberedValue5;
                        }
                        if (i5 == 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FloatingActionButtonContent.kt#9igjgp");
                            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: FloatingActionButtonContentKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function05 = (Function0) objRememberedValue6;
                        } else {
                            function05 = function04;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-348550790, i3, -1, "FloatingActionButtonContent (FloatingActionButtonContent.kt:39)");
                        }
                        RoundedCornerShape RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                        float fM7925constructorimpl = Dp.m7925constructorimpl(14);
                        float fM7925constructorimpl2 = Dp.m7925constructorimpl(16);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FloatingActionButtonContent.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        Animatable animatable = (Animatable) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FloatingActionButtonContent.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = AnimatableKt.Animatable$default(1.0f, 0.0f, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Animatable animatable2 = (Animatable) objRememberedValue2;
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifier5 = modifier4;
                        RoundedCornerShape roundedCornerShape = RoundedCornerShape;
                        MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                        Function0<Unit> function08 = function03;
                        BoxWithConstraintsKt.BoxWithConstraints(ClipKt.clip(BackgroundKt.m592backgroundbw27NRU(BorderKt.m605borderxT4_qwU(ShadowKt.m4779shadows4CzXII$default(modifier5, Dp.m7925constructorimpl(6), roundedCornerShape, false, 0L, 0L, 28, null), Dp.m7925constructorimpl(1), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBorder().getDefault(), roundedCornerShape), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBackground().getDefault(), roundedCornerShape), roundedCornerShape), null, false, ComposableLambdaKt.rememberComposableLambda(-883714864, true, new AnonymousClass4(fM7925constructorimpl, modifier5, RoundedCornerShape, fM7925constructorimpl2, animatable, mutableInteractionSource5, function08, (CoroutineScope) objRememberedValue3, animatable2, function05), composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier5;
                        mutableInteractionSource4 = mutableInteractionSource5;
                        function06 = function08;
                        function07 = function05;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        mutableInteractionSource4 = mutableInteractionSource2;
                        function06 = function03;
                        function07 = function04;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: FloatingActionButtonContentKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FloatingActionButtonContent.FloatingActionButtonContent$lambda$7(modifier3, mutableInteractionSource4, function06, function07, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                function04 = function02;
                if ((i3 & 1171) == 1170) {
                    if (i6 == 0) {
                    }
                    if (i7 == 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    RoundedCornerShape RoundedCornerShape2 = RoundedCornerShapeKt.RoundedCornerShape(50);
                    float fM7925constructorimpl3 = Dp.m7925constructorimpl(14);
                    float fM7925constructorimpl22 = Dp.m7925constructorimpl(16);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FloatingActionButtonContent.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    Animatable animatable3 = (Animatable) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):FloatingActionButtonContent.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    Animatable animatable22 = (Animatable) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifier52 = modifier4;
                    RoundedCornerShape roundedCornerShape2 = RoundedCornerShape2;
                    MutableInteractionSource mutableInteractionSource52 = mutableInteractionSource3;
                    Function0<Unit> function082 = function03;
                    BoxWithConstraintsKt.BoxWithConstraints(ClipKt.clip(BackgroundKt.m592backgroundbw27NRU(BorderKt.m605borderxT4_qwU(ShadowKt.m4779shadows4CzXII$default(modifier52, Dp.m7925constructorimpl(6), roundedCornerShape2, false, 0L, 0L, 28, null), Dp.m7925constructorimpl(1), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBorder().getDefault(), roundedCornerShape2), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBackground().getDefault(), roundedCornerShape2), roundedCornerShape2), null, false, ComposableLambdaKt.rememberComposableLambda(-883714864, true, new AnonymousClass4(fM7925constructorimpl3, modifier52, RoundedCornerShape2, fM7925constructorimpl22, animatable3, mutableInteractionSource52, function082, (CoroutineScope) objRememberedValue3, animatable22, function05), composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = modifier52;
                    mutableInteractionSource4 = mutableInteractionSource52;
                    function06 = function082;
                    function07 = function05;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            function03 = function0;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            function04 = function02;
            if ((i3 & 1171) == 1170) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        mutableInteractionSource2 = mutableInteractionSource;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function03 = function0;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        function04 = function02;
        if ((i3 & 1171) == 1170) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: renamed from: FloatingActionButtonContentKt$FloatingActionButtonContent$4, reason: invalid class name */
    /* JADX INFO: compiled from: FloatingActionButtonContent.kt */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ Animatable<Float, AnimationVector1D> $animatedRotation;
        final /* synthetic */ Animatable<Float, AnimationVector1D> $animatedScale;
        final /* synthetic */ float $horizontalPadding;
        final /* synthetic */ MutableInteractionSource $interactionSource;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function0<Unit> $onEllipsisPress;
        final /* synthetic */ Function0<Unit> $onRefreshPress;
        final /* synthetic */ RoundedCornerShape $pillShape;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ float $verticalPadding;

        AnonymousClass4(float f, Modifier modifier, RoundedCornerShape roundedCornerShape, float f2, Animatable<Float, AnimationVector1D> animatable, MutableInteractionSource mutableInteractionSource, Function0<Unit> function0, CoroutineScope coroutineScope, Animatable<Float, AnimationVector1D> animatable2, Function0<Unit> function02) {
            this.$horizontalPadding = f;
            this.$modifier = modifier;
            this.$pillShape = roundedCornerShape;
            this.$verticalPadding = f2;
            this.$animatedRotation = animatable;
            this.$interactionSource = mutableInteractionSource;
            this.$onRefreshPress = function0;
            this.$scope = coroutineScope;
            this.$animatedScale = animatable2;
            this.$onEllipsisPress = function02;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function0 function0, CoroutineScope coroutineScope, Animatable animatable) {
            function0.invoke();
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FloatingActionButtonContentKt$FloatingActionButtonContent$4$1$1$1$1(animatable, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(Function0 function0, CoroutineScope coroutineScope, Animatable animatable) {
            function0.invoke();
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FloatingActionButtonContentKt$FloatingActionButtonContent$4$1$2$1$1(animatable, null), 3, null);
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation(composer, "C69@2568L6,63@2351L2228:FloatingActionButtonContent.kt");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-883714864, i2, -1, "FloatingActionButtonContent.<anonymous> (FloatingActionButtonContent.kt:61)");
            }
            float fM7925constructorimpl = Dp.m7925constructorimpl(BoxWithConstraints.mo1056getMaxWidthD9Ej5fM() - Dp.m7925constructorimpl(this.$horizontalPadding * 2));
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Modifier modifierM1169paddingVpY3zN4 = PaddingKt.m1169paddingVpY3zN4(SizeKt.fillMaxSize$default(BorderKt.m605borderxT4_qwU(this.$modifier, Dp.m7925constructorimpl(1), NewAppTheme.INSTANCE.getColors(composer, 6).getBorder().getDefault(), this.$pillShape), 0.0f, 1, null), this.$horizontalPadding, this.$verticalPadding);
            final Animatable<Float, AnimationVector1D> animatable = this.$animatedRotation;
            MutableInteractionSource mutableInteractionSource = this.$interactionSource;
            final Function0<Unit> function0 = this.$onRefreshPress;
            final CoroutineScope coroutineScope = this.$scope;
            final Animatable<Float, AnimationVector1D> animatable2 = this.$animatedScale;
            final Function0<Unit> function02 = this.$onEllipsisPress;
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(spaceBetween, centerHorizontally, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1169paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer);
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 793593239, "C76@2767L46,78@2882L6,85@3126L464,75@2743L867,103@3642L47,105@3764L6,113@4141L412,102@3618L955:FloatingActionButtonContent.kt");
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.refresh_round_icon, composer, 0);
            long tertiary = NewAppTheme.INSTANCE.getColors(composer, 6).getIcon().getTertiary();
            Modifier modifierRotate = RotateKt.rotate(SizeKt.m1220size3ABfNKs(Modifier.INSTANCE, fM7925constructorimpl), animatable.getValue().floatValue());
            composer.startReplaceGroup(-1746271574);
            ComposerKt.sourceInformation(composer, "CC(remember):FloatingActionButtonContent.kt#9igjgp");
            boolean zChanged = composer.changed(function0) | composer.changedInstance(coroutineScope) | composer.changedInstance(animatable);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: FloatingActionButtonContentKt$FloatingActionButtonContent$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FloatingActionButtonContent.AnonymousClass4.invoke$lambda$4$lambda$1$lambda$0(function0, coroutineScope, animatable);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            IconKt.m9883Iconww6aTOc(painterPainterResource, HttpHeaders.REFRESH, ClickableKt.m630clickableO2vRcR0$default(modifierRotate, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue, 28, null), tertiary, composer, 48, 0);
            Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R.drawable.ellipsis_horizontal, composer, 0);
            long tertiary2 = NewAppTheme.INSTANCE.getColors(composer, 6).getIcon().getTertiary();
            Modifier modifierScale = ScaleKt.scale(SizeKt.m1220size3ABfNKs(Modifier.INSTANCE, fM7925constructorimpl), animatable2.getValue().floatValue());
            composer.startReplaceGroup(-1746271574);
            ComposerKt.sourceInformation(composer, "CC(remember):FloatingActionButtonContent.kt#9igjgp");
            boolean zChanged2 = composer.changed(function02) | composer.changedInstance(coroutineScope) | composer.changedInstance(animatable2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: FloatingActionButtonContentKt$FloatingActionButtonContent$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FloatingActionButtonContent.AnonymousClass4.invoke$lambda$4$lambda$3$lambda$2(function02, coroutineScope, animatable2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            IconKt.m9883Iconww6aTOc(painterPainterResource2, "Open Dev Menu", ClickableKt.m630clickableO2vRcR0$default(modifierScale, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), tertiary2, composer, 48, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void VerticalActionPillPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-681932508);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VerticalActionPillPreview)140@4865L6,137@4781L244:FloatingActionButtonContent.kt");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-681932508, i, -1, "VerticalActionPillPreview (FloatingActionButtonContent.kt:134)");
            }
            Modifier modifierM593backgroundbw27NRU$default = BackgroundKt.m593backgroundbw27NRU$default(PaddingKt.m1168padding3ABfNKs(Modifier.INSTANCE, Dp.m7925constructorimpl(32)), NewAppTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getBorder().getDefault(), null, 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM593backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(iHashCode));
                composerM4495constructorimpl.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2091255858, "C143@4954L67:FloatingActionButtonContent.kt");
            FloatingActionButtonContent(SizeKt.m1222sizeVpY3zN4(Modifier.INSTANCE, Dp.m7925constructorimpl(46), Dp.m7925constructorimpl(92)), null, null, null, composerStartRestartGroup, 6, 14);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: FloatingActionButtonContentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FloatingActionButtonContent.VerticalActionPillPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
