package com.composeunstyled;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusRestorerKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: deprecated.TabGroup.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0001j\u0002`\u00052\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00050\u0007H\u0007¢\u0006\u0002\u0010\b\u001a=\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013\u001aw\u0010\u0014\u001a\u00020\n*\u00020\u00102\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\n0\u000f¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0084\u0001\u0010#\u001a\u00020\n*\u00020\u00102\n\u0010$\u001a\u00060\u0001j\u0002`\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010%\u001a\u00020\u001f2\b\b\u0002\u0010&\u001a\u00020'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\n0*¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b+\u0010,\u001a0\u0010-\u001a\u00020\n*\u00020\u00102\n\u0010$\u001a\u00060\u0001j\u0002`\u00052\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\n0*¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010.*\n\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006/"}, d2 = {"TabKey", "", "rememberTabGroupState", "Lcom/composeunstyled/TabGroupState;", "selectedTab", "Lcom/composeunstyled/TabKey;", "orderedTabs", "", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/Composer;I)Lcom/composeunstyled/TabGroupState;", "TabGroup", "", "state", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Lcom/composeunstyled/TabGroupScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/composeunstyled/TabGroupState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "TabList", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "activateOnFocus", "", "Landroidx/compose/foundation/layout/RowScope;", "TabList-LHOAhiI", "(Lcom/composeunstyled/TabGroupScope;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Tab", "key", "enabled", "indication", "Landroidx/compose/foundation/Indication;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Lkotlin/Function0;", "Tab-uPCbpMU", "(Lcom/composeunstyled/TabGroupScope;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/Indication;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/layout/PaddingValues;JJLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "TabPanel", "(Lcom/composeunstyled/TabGroupScope;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class Deprecated_TabGroupKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabGroup$lambda$4(TabGroupState tabGroupState, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        TabGroup(tabGroupState, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabList_LHOAhiI$lambda$9(TabGroupScope tabGroupScope, Modifier modifier, Shape shape, long j, long j2, PaddingValues paddingValues, Orientation orientation, boolean z, Function3 function3, int i, int i2, Composer composer, int i3) {
        m9867TabListLHOAhiI(tabGroupScope, modifier, shape, j, j2, paddingValues, orientation, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabPanel$lambda$25(TabGroupScope tabGroupScope, String str, Function2 function2, int i, Composer composer, int i2) {
        TabPanel(tabGroupScope, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tab_uPCbpMU$lambda$19(TabGroupScope tabGroupScope, String str, Modifier modifier, boolean z, Indication indication, MutableInteractionSource mutableInteractionSource, PaddingValues paddingValues, long j, long j2, Shape shape, Function2 function2, int i, int i2, int i3, Composer composer, int i4) {
        m9866TabuPCbpMU(tabGroupScope, str, modifier, z, indication, mutableInteractionSource, paddingValues, j, j2, shape, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    public static final void TabGroup(final TabGroupState state, Modifier modifier, final Function3<? super TabGroupScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1077944342);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1077944342, i3, -1, "com.composeunstyled.TabGroup (deprecated.TabGroup.kt:96)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new TabGroupScope(state);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            TabGroupScope tabGroupScope = (TabGroupScope) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            int i5 = i3 >> 3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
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
            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-971809971);
            content.invoke(tabGroupScope, composerStartRestartGroup, Integer.valueOf(i5 & 112));
            composerStartRestartGroup.endReplaceGroup();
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
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Deprecated_TabGroupKt.TabGroup$lambda$4(state, modifier2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    /* JADX INFO: renamed from: TabList-LHOAhiI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9867TabListLHOAhiI(final TabGroupScope TabList, Modifier modifier, Shape shape, long j, long j2, PaddingValues paddingValues, Orientation orientation, boolean z, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Shape rectangleShape;
        int i5;
        long jM5212getUnspecified0d7_KjU;
        int i6;
        int i7;
        PaddingValues paddingValues2;
        int i8;
        int i9;
        final Orientation orientation2;
        final boolean z2;
        long j3;
        final FocusManager focusManager;
        boolean zChangedInstance;
        Object objRememberedValue;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Shape shape2;
        Orientation orientation3;
        final PaddingValues paddingValues3;
        final long j4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(TabList, "$this$TabList");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(721972346);
        if ((Integer.MIN_VALUE & i2) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(TabList) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 2;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    rectangleShape = shape;
                    i3 |= composerStartRestartGroup.changed(rectangleShape) ? 256 : 128;
                }
                i5 = i2 & 4;
                if (i5 == 0) {
                    if ((i & 3072) == 0) {
                        jM5212getUnspecified0d7_KjU = j;
                        i3 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 2048 : 1024;
                    }
                    i6 = i2 & 8;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        i3 |= composerStartRestartGroup.changed(j2) ? 16384 : 8192;
                    }
                    i7 = i2 & 16;
                    if (i7 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        paddingValues2 = paddingValues;
                    } else {
                        paddingValues2 = paddingValues;
                        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= composerStartRestartGroup.changed(paddingValues2) ? 131072 : 65536;
                        }
                    }
                    i8 = i2 & 32;
                    if (i8 == 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        i3 |= composerStartRestartGroup.changed(orientation == null ? -1 : orientation.ordinal()) ? 1048576 : 524288;
                    }
                    i9 = i2 & 64;
                    if (i9 == 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i3 |= composerStartRestartGroup.changed(z) ? 8388608 : 4194304;
                    }
                    if ((i2 & 128) == 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        i3 |= composerStartRestartGroup.changedInstance(content) ? 67108864 : 33554432;
                    }
                    if ((38347923 & i3) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        if (i5 != 0) {
                            jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                        }
                        long jM5212getUnspecified0d7_KjU2 = i6 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j2;
                        PaddingValues paddingValuesM1161PaddingValues0680j_4 = i7 == 0 ? PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(0)) : paddingValues2;
                        orientation2 = i8 == 0 ? Orientation.Horizontal : orientation;
                        z2 = i9 == 0 ? true : z;
                        if (ComposerKt.isTraceInProgress()) {
                            j3 = jM5212getUnspecified0d7_KjU2;
                        } else {
                            j3 = jM5212getUnspecified0d7_KjU2;
                            ComposerKt.traceEventStart(721972346, i3, -1, "com.composeunstyled.TabList (deprecated.TabGroup.kt:126)");
                        }
                        ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localFocusManager);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        focusManager = (FocusManager) objConsume;
                        Modifier modifierFocusRestorer$default = FocusRestorerKt.focusRestorer$default(SelectableGroupKt.selectableGroup(modifier2), null, 1, null);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChangedInstance = composerStartRestartGroup.changedInstance(TabList);
                        int i11 = i3;
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Deprecated_TabGroupKt.TabList_LHOAhiI$lambda$6$lambda$5(TabList, (FocusState) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierFocusGroup = FocusableKt.focusGroup(FocusChangedModifierKt.onFocusChanged(modifierFocusRestorer$default, (Function1) objRememberedValue));
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(TabList) | ((i11 & 29360128) != 8388608) | composerStartRestartGroup.changedInstance(focusManager) | ((i11 & 3670016) != 1048576);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.Deprecated_TabGroupKt$TabList$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                    return m9868invokeZmokQxo(keyEvent.m6310unboximpl());
                                }

                                static /* synthetic */ void invoke_ZmokQxo$moveFocusTo$default(boolean z3, TabGroupScope tabGroupScope, String str, boolean z4, int i12, Object obj) {
                                    if ((i12 & 8) != 0) {
                                        z4 = z3;
                                    }
                                    invoke_ZmokQxo$moveFocusTo(z3, tabGroupScope, str, z4);
                                }

                                private static final void invoke_ZmokQxo$moveFocusTo(boolean z3, TabGroupScope tabGroupScope, String str, boolean z4) {
                                    FocusRequester.m4839requestFocus3ESFkO8$default((FocusRequester) MapsKt.getValue(tabGroupScope.getTabFocusRequesters$core_release(), str), 0, 1, null);
                                    if (z4) {
                                        tabGroupScope.getState().setSelectedTab(str);
                                    }
                                }

                                private static final void invoke_ZmokQxo$moveFocusToPrevious(TabGroupScope tabGroupScope, boolean z3) {
                                    String str;
                                    int iIndexOf = CollectionsKt.indexOf((List<? extends String>) tabGroupScope.getState().getTabs$core_release(), tabGroupScope.getState().getFocusedTab());
                                    if (iIndexOf == 0) {
                                        str = (String) CollectionsKt.last((List) tabGroupScope.getState().getTabs$core_release());
                                    } else {
                                        str = tabGroupScope.getState().getTabs$core_release().get(iIndexOf - 1);
                                    }
                                    invoke_ZmokQxo$moveFocusTo$default(z3, tabGroupScope, str, false, 8, null);
                                }

                                private static final void invoke_ZmokQxo$moveFocusToNext(TabGroupScope tabGroupScope, boolean z3) {
                                    String str;
                                    int iIndexOf = CollectionsKt.indexOf((List<? extends String>) tabGroupScope.getState().getTabs$core_release(), tabGroupScope.getState().getFocusedTab());
                                    if (iIndexOf == CollectionsKt.getLastIndex(tabGroupScope.getState().getTabs$core_release())) {
                                        str = (String) CollectionsKt.first((List) tabGroupScope.getState().getTabs$core_release());
                                    } else {
                                        str = tabGroupScope.getState().getTabs$core_release().get(iIndexOf + 1);
                                    }
                                    invoke_ZmokQxo$moveFocusTo$default(z3, tabGroupScope, str, false, 8, null);
                                }

                                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                public final Boolean m9868invokeZmokQxo(android.view.KeyEvent event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    long jM6321getKeyZmokQxo = KeyEvent_androidKt.m6321getKeyZmokQxo(event);
                                    boolean z3 = false;
                                    if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6249getTabEK5gGoQ())) {
                                        if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                            if (KeyEvent_androidKt.m6327isShiftPressedZmokQxo(event)) {
                                                boolean z4 = z2;
                                                TabGroupScope tabGroupScope = TabList;
                                                invoke_ZmokQxo$moveFocusTo(z4, tabGroupScope, (String) CollectionsKt.first((List) tabGroupScope.getState().getTabs$core_release()), false);
                                                focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4820getPreviousdhqQ8s());
                                            } else {
                                                boolean z5 = z2;
                                                TabGroupScope tabGroupScope2 = TabList;
                                                invoke_ZmokQxo$moveFocusTo(z5, tabGroupScope2, (String) CollectionsKt.last((List) tabGroupScope2.getState().getTabs$core_release()), false);
                                                focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4819getNextdhqQ8s());
                                            }
                                        }
                                    } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6128getHomeEK5gGoQ())) {
                                        if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                            boolean z6 = z2;
                                            TabGroupScope tabGroupScope3 = TabList;
                                            invoke_ZmokQxo$moveFocusTo$default(z6, tabGroupScope3, (String) CollectionsKt.first((List) tabGroupScope3.getState().getTabs$core_release()), false, 8, null);
                                        }
                                    } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6164getMoveEndEK5gGoQ())) {
                                        if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                            boolean z7 = z2;
                                            TabGroupScope tabGroupScope4 = TabList;
                                            invoke_ZmokQxo$moveFocusTo$default(z7, tabGroupScope4, (String) CollectionsKt.last((List) tabGroupScope4.getState().getTabs$core_release()), false, 8, null);
                                        }
                                    } else {
                                        if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6090getDirectionRightEK5gGoQ())) {
                                            if (orientation2 == Orientation.Horizontal) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    invoke_ZmokQxo$moveFocusToNext(TabList, z2);
                                                }
                                            }
                                        } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6086getDirectionDownEK5gGoQ())) {
                                            if (orientation2 == Orientation.Vertical) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    invoke_ZmokQxo$moveFocusToNext(TabList, z2);
                                                }
                                            }
                                        } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6089getDirectionLeftEK5gGoQ())) {
                                            if (orientation2 == Orientation.Horizontal) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    invoke_ZmokQxo$moveFocusToPrevious(TabList, z2);
                                                }
                                            }
                                        } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6091getDirectionUpEK5gGoQ()) && orientation2 == Orientation.Vertical) {
                                            if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                invoke_ZmokQxo$moveFocusToPrevious(TabList, z2);
                                            }
                                        }
                                        return Boolean.valueOf(z3);
                                    }
                                    z3 = true;
                                    return Boolean.valueOf(z3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierPadding = PaddingKt.padding(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(KeyInputModifierKt.onKeyEvent(modifierFocusGroup, (Function1) objRememberedValue2), rectangleShape), jM5212getUnspecified0d7_KjU, null, 2, null), paddingValuesM1161PaddingValues0680j_4);
                        Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, centerVertically, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Modifier modifier3 = modifier2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (!composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                        final RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j3)), ComposableLambdaKt.rememberComposableLambda(-838214498, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.Deprecated_TabGroupKt$TabList$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i12) {
                                if ((i12 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-838214498, i12, -1, "com.composeunstyled.TabList.<anonymous>.<anonymous> (deprecated.TabGroup.kt:253)");
                                }
                                content.invoke(rowScopeInstance, composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier3;
                        shape2 = rectangleShape;
                        orientation3 = orientation2;
                        paddingValues3 = paddingValuesM1161PaddingValues0680j_4;
                        j4 = j3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        orientation3 = orientation;
                        shape2 = rectangleShape;
                        paddingValues3 = paddingValues2;
                        j4 = j2;
                        z2 = z;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        final Modifier modifier4 = modifier2;
                        final long j5 = jM5212getUnspecified0d7_KjU;
                        final Orientation orientation4 = orientation3;
                        final boolean z3 = z2;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Deprecated_TabGroupKt.TabList_LHOAhiI$lambda$9(TabList, modifier4, shape2, j5, j4, paddingValues3, orientation4, z3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                jM5212getUnspecified0d7_KjU = j;
                i6 = i2 & 8;
                if (i6 == 0) {
                }
                i7 = i2 & 16;
                if (i7 == 0) {
                }
                i8 = i2 & 32;
                if (i8 == 0) {
                }
                i9 = i2 & 64;
                if (i9 == 0) {
                }
                if ((i2 & 128) == 0) {
                }
                if ((38347923 & i3) == 38347922) {
                    if (i10 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 == 0) {
                    }
                    if (i7 == 0) {
                    }
                    if (i8 == 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localFocusManager2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume2;
                    Modifier modifierFocusRestorer$default2 = FocusRestorerKt.focusRestorer$default(SelectableGroupKt.selectableGroup(modifier2), null, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChangedInstance = composerStartRestartGroup.changedInstance(TabList);
                    int i112 = i3;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Deprecated_TabGroupKt.TabList_LHOAhiI$lambda$6$lambda$5(TabList, (FocusState) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierFocusGroup2 = FocusableKt.focusGroup(FocusChangedModifierKt.onFocusChanged(modifierFocusRestorer$default2, (Function1) objRememberedValue));
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(TabList) | ((i112 & 29360128) != 8388608) | composerStartRestartGroup.changedInstance(focusManager) | ((i112 & 3670016) != 1048576);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue2 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.Deprecated_TabGroupKt$TabList$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                    return m9868invokeZmokQxo(keyEvent.m6310unboximpl());
                                }

                                static /* synthetic */ void invoke_ZmokQxo$moveFocusTo$default(boolean z32, TabGroupScope tabGroupScope, String str, boolean z4, int i12, Object obj) {
                                    if ((i12 & 8) != 0) {
                                        z4 = z32;
                                    }
                                    invoke_ZmokQxo$moveFocusTo(z32, tabGroupScope, str, z4);
                                }

                                private static final void invoke_ZmokQxo$moveFocusTo(boolean z32, TabGroupScope tabGroupScope, String str, boolean z4) {
                                    FocusRequester.m4839requestFocus3ESFkO8$default((FocusRequester) MapsKt.getValue(tabGroupScope.getTabFocusRequesters$core_release(), str), 0, 1, null);
                                    if (z4) {
                                        tabGroupScope.getState().setSelectedTab(str);
                                    }
                                }

                                private static final void invoke_ZmokQxo$moveFocusToPrevious(TabGroupScope tabGroupScope, boolean z32) {
                                    String str;
                                    int iIndexOf = CollectionsKt.indexOf((List<? extends String>) tabGroupScope.getState().getTabs$core_release(), tabGroupScope.getState().getFocusedTab());
                                    if (iIndexOf == 0) {
                                        str = (String) CollectionsKt.last((List) tabGroupScope.getState().getTabs$core_release());
                                    } else {
                                        str = tabGroupScope.getState().getTabs$core_release().get(iIndexOf - 1);
                                    }
                                    invoke_ZmokQxo$moveFocusTo$default(z32, tabGroupScope, str, false, 8, null);
                                }

                                private static final void invoke_ZmokQxo$moveFocusToNext(TabGroupScope tabGroupScope, boolean z32) {
                                    String str;
                                    int iIndexOf = CollectionsKt.indexOf((List<? extends String>) tabGroupScope.getState().getTabs$core_release(), tabGroupScope.getState().getFocusedTab());
                                    if (iIndexOf == CollectionsKt.getLastIndex(tabGroupScope.getState().getTabs$core_release())) {
                                        str = (String) CollectionsKt.first((List) tabGroupScope.getState().getTabs$core_release());
                                    } else {
                                        str = tabGroupScope.getState().getTabs$core_release().get(iIndexOf + 1);
                                    }
                                    invoke_ZmokQxo$moveFocusTo$default(z32, tabGroupScope, str, false, 8, null);
                                }

                                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                public final Boolean m9868invokeZmokQxo(android.view.KeyEvent event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    long jM6321getKeyZmokQxo = KeyEvent_androidKt.m6321getKeyZmokQxo(event);
                                    boolean z32 = false;
                                    if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6249getTabEK5gGoQ())) {
                                        if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                            if (KeyEvent_androidKt.m6327isShiftPressedZmokQxo(event)) {
                                                boolean z4 = z2;
                                                TabGroupScope tabGroupScope = TabList;
                                                invoke_ZmokQxo$moveFocusTo(z4, tabGroupScope, (String) CollectionsKt.first((List) tabGroupScope.getState().getTabs$core_release()), false);
                                                focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4820getPreviousdhqQ8s());
                                            } else {
                                                boolean z5 = z2;
                                                TabGroupScope tabGroupScope2 = TabList;
                                                invoke_ZmokQxo$moveFocusTo(z5, tabGroupScope2, (String) CollectionsKt.last((List) tabGroupScope2.getState().getTabs$core_release()), false);
                                                focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4819getNextdhqQ8s());
                                            }
                                        }
                                    } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6128getHomeEK5gGoQ())) {
                                        if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                            boolean z6 = z2;
                                            TabGroupScope tabGroupScope3 = TabList;
                                            invoke_ZmokQxo$moveFocusTo$default(z6, tabGroupScope3, (String) CollectionsKt.first((List) tabGroupScope3.getState().getTabs$core_release()), false, 8, null);
                                        }
                                    } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6164getMoveEndEK5gGoQ())) {
                                        if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                            boolean z7 = z2;
                                            TabGroupScope tabGroupScope4 = TabList;
                                            invoke_ZmokQxo$moveFocusTo$default(z7, tabGroupScope4, (String) CollectionsKt.last((List) tabGroupScope4.getState().getTabs$core_release()), false, 8, null);
                                        }
                                    } else {
                                        if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6090getDirectionRightEK5gGoQ())) {
                                            if (orientation2 == Orientation.Horizontal) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    invoke_ZmokQxo$moveFocusToNext(TabList, z2);
                                                }
                                            }
                                        } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6086getDirectionDownEK5gGoQ())) {
                                            if (orientation2 == Orientation.Vertical) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    invoke_ZmokQxo$moveFocusToNext(TabList, z2);
                                                }
                                            }
                                        } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6089getDirectionLeftEK5gGoQ())) {
                                            if (orientation2 == Orientation.Horizontal) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    invoke_ZmokQxo$moveFocusToPrevious(TabList, z2);
                                                }
                                            }
                                        } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6091getDirectionUpEK5gGoQ()) && orientation2 == Orientation.Vertical) {
                                            if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                invoke_ZmokQxo$moveFocusToPrevious(TabList, z2);
                                            }
                                        }
                                        return Boolean.valueOf(z32);
                                    }
                                    z32 = true;
                                    return Boolean.valueOf(z32);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            composerStartRestartGroup.endReplaceGroup();
                            Modifier modifierPadding2 = PaddingKt.padding(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(KeyInputModifierKt.onKeyEvent(modifierFocusGroup2, (Function1) objRememberedValue2), rectangleShape), jM5212getUnspecified0d7_KjU, null, 2, null), paddingValuesM1161PaddingValues0680j_4);
                            Arrangement.Horizontal start2 = Arrangement.INSTANCE.getStart();
                            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(start2, centerVertically2, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            Modifier modifier32 = modifier2;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (!composerStartRestartGroup.getInserting()) {
                            }
                            composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM4495constructorimpl.getInserting()) {
                                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                                final RowScope rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j3)), ComposableLambdaKt.rememberComposableLambda(-838214498, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.Deprecated_TabGroupKt$TabList$3$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                        invoke(composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i12) {
                                        if ((i12 & 3) == 2 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-838214498, i12, -1, "com.composeunstyled.TabList.<anonymous>.<anonymous> (deprecated.TabGroup.kt:253)");
                                        }
                                        content.invoke(rowScopeInstance2, composer2, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier2 = modifier32;
                                shape2 = rectangleShape;
                                orientation3 = orientation2;
                                paddingValues3 = paddingValuesM1161PaddingValues0680j_4;
                                j4 = j3;
                            }
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            rectangleShape = shape;
            i5 = i2 & 4;
            if (i5 == 0) {
            }
            jM5212getUnspecified0d7_KjU = j;
            i6 = i2 & 8;
            if (i6 == 0) {
            }
            i7 = i2 & 16;
            if (i7 == 0) {
            }
            i8 = i2 & 32;
            if (i8 == 0) {
            }
            i9 = i2 & 64;
            if (i9 == 0) {
            }
            if ((i2 & 128) == 0) {
            }
            if ((38347923 & i3) == 38347922) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 2;
        if (i4 == 0) {
        }
        rectangleShape = shape;
        i5 = i2 & 4;
        if (i5 == 0) {
        }
        jM5212getUnspecified0d7_KjU = j;
        i6 = i2 & 8;
        if (i6 == 0) {
        }
        i7 = i2 & 16;
        if (i7 == 0) {
        }
        i8 = i2 & 32;
        if (i8 == 0) {
        }
        i9 = i2 & 64;
        if (i9 == 0) {
        }
        if ((i2 & 128) == 0) {
        }
        if ((38347923 & i3) == 38347922) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabList_LHOAhiI$lambda$6$lambda$5(TabGroupScope tabGroupScope, FocusState it) {
        FocusRequester focusRequester;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getHasFocus() && (focusRequester = tabGroupScope.getTabFocusRequesters$core_release().get(tabGroupScope.getState().getSelectedTab())) != null) {
            FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012e  */
    /* JADX INFO: renamed from: Tab-uPCbpMU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9866TabuPCbpMU(final TabGroupScope Tab, final String key, Modifier modifier, boolean z, Indication indication, MutableInteractionSource mutableInteractionSource, PaddingValues paddingValues, long j, long j2, Shape shape, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        boolean z2;
        Indication indication2;
        int i6;
        int i7;
        PaddingValues paddingValuesM1161PaddingValues0680j_4;
        int i8;
        int i9;
        long jM5212getUnspecified0d7_KjU;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier.Companion companion;
        MutableInteractionSource mutableInteractionSource2;
        long jM5212getUnspecified0d7_KjU2;
        Shape rectangleShape;
        int i15;
        long j3;
        boolean z3;
        Object objRememberedValue;
        final FocusRequester focusRequester;
        boolean zChangedInstance;
        Object objRememberedValue2;
        boolean zChangedInstance2;
        Object objRememberedValue3;
        boolean zChangedInstance3;
        Object objRememberedValue4;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final PaddingValues paddingValues2;
        final long j4;
        Composer composer2;
        final MutableInteractionSource mutableInteractionSource3;
        final boolean z4;
        final Modifier modifier3;
        final Shape shape2;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2105944827);
        if ((Integer.MIN_VALUE & i3) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(Tab) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 1) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(key) ? 32 : 16;
        }
        int i16 = i3 & 2;
        if (i16 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    z2 = z;
                    i4 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    if ((i3 & 8) == 0) {
                        indication2 = indication;
                        int i17 = composerStartRestartGroup.changed(indication2) ? 16384 : 8192;
                        i4 |= i17;
                    } else {
                        indication2 = indication;
                    }
                    i4 |= i17;
                } else {
                    indication2 = indication;
                }
                i6 = i3 & 16;
                if (i6 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i4 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 131072 : 65536;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= 1572864;
                    paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                } else {
                    paddingValuesM1161PaddingValues0680j_4 = paddingValues;
                    if ((i & 1572864) == 0) {
                        i4 |= composerStartRestartGroup.changed(paddingValuesM1161PaddingValues0680j_4) ? 1048576 : 524288;
                    }
                }
                i8 = i3 & 64;
                if (i8 != 0) {
                    i4 |= 12582912;
                    i9 = i16;
                    jM5212getUnspecified0d7_KjU = j;
                } else {
                    i9 = i16;
                    jM5212getUnspecified0d7_KjU = j;
                    if ((i & 12582912) == 0) {
                        i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 8388608 : 4194304;
                    }
                }
                i10 = i3 & 128;
                if (i10 != 0) {
                    i4 |= 100663296;
                } else {
                    if ((i & 100663296) == 0) {
                        i11 = i4 | (composerStartRestartGroup.changed(j2) ? 67108864 : 33554432);
                    }
                    i12 = i3 & 256;
                    if (i12 != 0) {
                        if ((i & C.ENCODING_PCM_32BIT) == 0) {
                            i13 = i12;
                            i11 |= composerStartRestartGroup.changed(shape) ? 536870912 : 268435456;
                        }
                        if ((i3 & 512) != 0) {
                            i14 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            i14 = i2 | (composerStartRestartGroup.changedInstance(content) ? 4 : 2);
                        } else {
                            i14 = i2;
                        }
                        if ((i11 & 306783379) != 306783378 || (i14 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                companion = i9 == 0 ? Modifier.INSTANCE : modifier2;
                                if (i5 != 0) {
                                    z2 = true;
                                }
                                if ((i3 & 8) != 0) {
                                    ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = composerStartRestartGroup.consume(localIndication);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    i11 &= -57345;
                                    indication2 = (Indication) objConsume;
                                }
                                mutableInteractionSource2 = i6 == 0 ? null : mutableInteractionSource;
                                if (i7 != 0) {
                                    paddingValuesM1161PaddingValues0680j_4 = PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(0));
                                }
                                if (i8 != 0) {
                                    jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                }
                                jM5212getUnspecified0d7_KjU2 = i10 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j2;
                                rectangleShape = i13 == 0 ? RectangleShapeKt.getRectangleShape() : shape;
                                i15 = i11;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 8) != 0) {
                                    i11 &= -57345;
                                }
                                jM5212getUnspecified0d7_KjU2 = j2;
                                rectangleShape = shape;
                                companion = modifier2;
                                i15 = i11;
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                j3 = jM5212getUnspecified0d7_KjU;
                            } else {
                                j3 = jM5212getUnspecified0d7_KjU;
                                ComposerKt.traceEventStart(-2105944827, i15, i14, "com.composeunstyled.Tab (deprecated.TabGroup.kt:280)");
                            }
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            int i18 = i15 & 112;
                            z3 = i18 != 32;
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new FocusRequester();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            focusRequester = (FocusRequester) objRememberedValue;
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChangedInstance = composerStartRestartGroup.changedInstance(Tab) | (i18 != 32) | composerStartRestartGroup.changed(focusRequester);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Deprecated_TabGroupKt.Tab_uPCbpMU$lambda$13$lambda$12(Tab, key, focusRequester, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            EffectsKt.DisposableEffect(key, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, (i15 >> 3) & 14);
                            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(companion, focusRequester);
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            zChangedInstance2 = composerStartRestartGroup.changedInstance(Tab) | (i18 != 32);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function1() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Deprecated_TabGroupKt.Tab_uPCbpMU$lambda$15$lambda$14(Tab, key, (FocusState) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            Modifier modifierM593backgroundbw27NRU$default = BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue3), rectangleShape), j3, null, 2, null);
                            long j6 = j3;
                            boolean zAreEqual = Intrinsics.areEqual(Tab.getState().getSelectedTab(), key);
                            Role roleM7093boximpl = Role.m7093boximpl(Role.INSTANCE.m7107getTabo7Vup1c());
                            Modifier modifier4 = companion;
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            zChangedInstance3 = composerStartRestartGroup.changedInstance(Tab) | (i18 != 32);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Deprecated_TabGroupKt.Tab_uPCbpMU$lambda$17$lambda$16(Tab, key);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            Modifier modifierPadding = PaddingKt.padding(SelectableKt.m1495selectableO2vRcR0(modifierM593backgroundbw27NRU$default, zAreEqual, mutableInteractionSource2, indication2, z2, roleM7093boximpl, (Function0) objRememberedValue4), paddingValuesM1161PaddingValues0680j_4);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (!composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(jM5212getUnspecified0d7_KjU2)), ComposableLambdaKt.rememberComposableLambda(-350312705, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.Deprecated_TabGroupKt$Tab$4$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i19) {
                                    if ((i19 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-350312705, i19, -1, "com.composeunstyled.Tab.<anonymous>.<anonymous> (deprecated.TabGroup.kt:310)");
                                    }
                                    content.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            paddingValues2 = paddingValuesM1161PaddingValues0680j_4;
                            j4 = j6;
                            composer2 = composerStartRestartGroup;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            z4 = z2;
                            modifier3 = modifier4;
                            shape2 = rectangleShape;
                            j5 = jM5212getUnspecified0d7_KjU2;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            long j7 = jM5212getUnspecified0d7_KjU;
                            paddingValues2 = paddingValuesM1161PaddingValues0680j_4;
                            j4 = j7;
                            mutableInteractionSource3 = mutableInteractionSource;
                            composer2 = composerStartRestartGroup;
                            modifier3 = modifier2;
                            z4 = z2;
                            j5 = j2;
                            shape2 = shape;
                        }
                        final Indication indication3 = indication2;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return Deprecated_TabGroupKt.Tab_uPCbpMU$lambda$19(Tab, key, modifier3, z4, indication3, mutableInteractionSource3, paddingValues2, j4, j5, shape2, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i11 |= C.ENCODING_PCM_32BIT;
                    i13 = i12;
                    if ((i3 & 512) != 0) {
                    }
                    if ((i11 & 306783379) != 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i9 == 0) {
                            }
                            if (i5 != 0) {
                            }
                            if ((i3 & 8) != 0) {
                            }
                            if (i6 == 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i10 == 0) {
                            }
                            if (i13 == 0) {
                            }
                            i15 = i11;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            int i182 = i15 & 112;
                            if (i182 != 32) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z3) {
                                objRememberedValue = new FocusRequester();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                focusRequester = (FocusRequester) objRememberedValue;
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.startReplaceGroup(-1746271574);
                                zChangedInstance = composerStartRestartGroup.changedInstance(Tab) | (i182 != 32) | composerStartRestartGroup.changed(focusRequester);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChangedInstance) {
                                    objRememberedValue2 = new Function1() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Deprecated_TabGroupKt.Tab_uPCbpMU$lambda$13$lambda$12(Tab, key, focusRequester, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    composerStartRestartGroup.endReplaceGroup();
                                    EffectsKt.DisposableEffect(key, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, (i15 >> 3) & 14);
                                    Modifier modifierFocusRequester2 = FocusRequesterModifierKt.focusRequester(companion, focusRequester);
                                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                                    zChangedInstance2 = composerStartRestartGroup.changedInstance(Tab) | (i182 != 32);
                                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                    if (!zChangedInstance2) {
                                        objRememberedValue3 = new Function1() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Deprecated_TabGroupKt.Tab_uPCbpMU$lambda$15$lambda$14(Tab, key, (FocusState) obj);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierM593backgroundbw27NRU$default2 = BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(FocusChangedModifierKt.onFocusChanged(modifierFocusRequester2, (Function1) objRememberedValue3), rectangleShape), j3, null, 2, null);
                                        long j62 = j3;
                                        boolean zAreEqual2 = Intrinsics.areEqual(Tab.getState().getSelectedTab(), key);
                                        Role roleM7093boximpl2 = Role.m7093boximpl(Role.INSTANCE.m7107getTabo7Vup1c());
                                        Modifier modifier42 = companion;
                                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                                        zChangedInstance3 = composerStartRestartGroup.changedInstance(Tab) | (i182 != 32);
                                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                        if (!zChangedInstance3) {
                                            objRememberedValue4 = new Function0() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda4
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Deprecated_TabGroupKt.Tab_uPCbpMU$lambda$17$lambda$16(Tab, key);
                                                }
                                            };
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                            composerStartRestartGroup.endReplaceGroup();
                                            Modifier modifierPadding2 = PaddingKt.padding(SelectableKt.m1495selectableO2vRcR0(modifierM593backgroundbw27NRU$default2, zAreEqual2, mutableInteractionSource2, indication2, z2, roleM7093boximpl2, (Function0) objRememberedValue4), paddingValuesM1161PaddingValues0680j_4);
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding2);
                                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                            }
                                            composerStartRestartGroup.startReusableNode();
                                            if (!composerStartRestartGroup.getInserting()) {
                                            }
                                            composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                                            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (!composerM4495constructorimpl.getInserting()) {
                                                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                                CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(jM5212getUnspecified0d7_KjU2)), ComposableLambdaKt.rememberComposableLambda(-350312705, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.Deprecated_TabGroupKt$Tab$4$1
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                        invoke(composer3, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer composer3, int i19) {
                                                        if ((i19 & 3) == 2 && composer3.getSkipping()) {
                                                            composer3.skipToGroupEnd();
                                                            return;
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-350312705, i19, -1, "com.composeunstyled.Tab.<anonymous>.<anonymous> (deprecated.TabGroup.kt:310)");
                                                        }
                                                        content.invoke(composer3, 0);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                        }
                                                    }
                                                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                composerStartRestartGroup.endNode();
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                                if (ComposerKt.isTraceInProgress()) {
                                                }
                                                paddingValues2 = paddingValuesM1161PaddingValues0680j_4;
                                                j4 = j62;
                                                composer2 = composerStartRestartGroup;
                                                mutableInteractionSource3 = mutableInteractionSource2;
                                                z4 = z2;
                                                modifier3 = modifier42;
                                                shape2 = rectangleShape;
                                                j5 = jM5212getUnspecified0d7_KjU2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    final Indication indication32 = indication2;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i11 = i4;
                i12 = i3 & 256;
                if (i12 != 0) {
                }
                i13 = i12;
                if ((i3 & 512) != 0) {
                }
                if ((i11 & 306783379) != 306783378) {
                }
                final Indication indication322 = indication2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            z2 = z;
            if ((i & 24576) == 0) {
            }
            i6 = i3 & 16;
            if (i6 != 0) {
            }
            i7 = i3 & 32;
            if (i7 != 0) {
            }
            i8 = i3 & 64;
            if (i8 != 0) {
            }
            i10 = i3 & 128;
            if (i10 != 0) {
            }
            i11 = i4;
            i12 = i3 & 256;
            if (i12 != 0) {
            }
            i13 = i12;
            if ((i3 & 512) != 0) {
            }
            if ((i11 & 306783379) != 306783378) {
            }
            final Indication indication3222 = indication2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        z2 = z;
        if ((i & 24576) == 0) {
        }
        i6 = i3 & 16;
        if (i6 != 0) {
        }
        i7 = i3 & 32;
        if (i7 != 0) {
        }
        i8 = i3 & 64;
        if (i8 != 0) {
        }
        i10 = i3 & 128;
        if (i10 != 0) {
        }
        i11 = i4;
        i12 = i3 & 256;
        if (i12 != 0) {
        }
        i13 = i12;
        if ((i3 & 512) != 0) {
        }
        if ((i11 & 306783379) != 306783378) {
        }
        final Indication indication32222 = indication2;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult Tab_uPCbpMU$lambda$13$lambda$12(final TabGroupScope tabGroupScope, final String str, FocusRequester focusRequester, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        tabGroupScope.getTabFocusRequesters$core_release().put(str, focusRequester);
        return new DisposableEffectResult() { // from class: com.composeunstyled.Deprecated_TabGroupKt$Tab_uPCbpMU$lambda$13$lambda$12$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                tabGroupScope.getTabFocusRequesters$core_release().remove(str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tab_uPCbpMU$lambda$15$lambda$14(TabGroupScope tabGroupScope, String str, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isFocused()) {
            tabGroupScope.getState().setFocusedTab(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tab_uPCbpMU$lambda$17$lambda$16(TabGroupScope tabGroupScope, String str) {
        tabGroupScope.getState().setSelectedTab(str);
        return Unit.INSTANCE;
    }

    public static final void TabPanel(final TabGroupScope tabGroupScope, final String key, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(tabGroupScope, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-48118581);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(tabGroupScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(key) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-48118581, i2, -1, "com.composeunstyled.TabPanel (deprecated.TabGroup.kt:322)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(tabGroupScope) | (i3 == 32) | composerStartRestartGroup.changed(focusRequester);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Deprecated_TabGroupKt.TabPanel$lambda$23$lambda$22(tabGroupScope, key, focusRequester, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(key, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, (i2 >> 3) & 14);
            if (Intrinsics.areEqual(key, tabGroupScope.getState().getSelectedTab())) {
                Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFocusRequester);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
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
                Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                content.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 6) & 14));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.Deprecated_TabGroupKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Deprecated_TabGroupKt.TabPanel$lambda$25(tabGroupScope, key, content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TabPanel$lambda$23$lambda$22(final TabGroupScope tabGroupScope, final String str, FocusRequester focusRequester, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        tabGroupScope.getPanelFocusRequesters$core_release().put(str, focusRequester);
        return new DisposableEffectResult() { // from class: com.composeunstyled.Deprecated_TabGroupKt$TabPanel$lambda$23$lambda$22$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                tabGroupScope.getPanelFocusRequesters$core_release().remove(str);
            }
        };
    }

    @Deprecated(message = "")
    public static final TabGroupState rememberTabGroupState(String selectedTab, List<String> orderedTabs, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        Intrinsics.checkNotNullParameter(orderedTabs, "orderedTabs");
        composer.startReplaceGroup(86642736);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(86642736, i, -1, "com.composeunstyled.rememberTabGroupState (deprecated.TabGroup.kt:45)");
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new TabGroupState(selectedTab, orderedTabs);
            composer.updateRememberedValue(objRememberedValue);
        }
        TabGroupState tabGroupState = (TabGroupState) objRememberedValue;
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return tabGroupState;
    }
}
