package com.composeunstyled;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Disclosure.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a?\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a \u0001\u0010\u0010\u001a\u00020\u0006*\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00060$¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b%\u0010&\u001a®\u0001\u0010\u0010\u001a\u00020\u0006*\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060$2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00060$¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b(\u0010)\u001aB\u0010*\u001a\u00020\u0006*\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00060$¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010/¨\u00060"}, d2 = {"rememberDisclosureState", "Lcom/composeunstyled/DisclosureState;", "initiallyExpanded", "", "(ZLandroidx/compose/runtime/Composer;II)Lcom/composeunstyled/DisclosureState;", "Disclosure", "", "state", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Lcom/composeunstyled/DisclosureScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/composeunstyled/DisclosureState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DisclosureHeading", "enabled", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", ViewProps.BORDER_COLOR, ViewProps.BORDER_WIDTH, "Landroidx/compose/ui/unit/Dp;", "indication", "Landroidx/compose/foundation/Indication;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Lkotlin/Function0;", "DisclosureHeading-6vk1a7w", "(Lcom/composeunstyled/DisclosureScope;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;JFLandroidx/compose/foundation/Indication;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", ViewProps.ON_CLICK, "DisclosureHeading-XMnMKNU", "(Lcom/composeunstyled/DisclosureScope;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;JFLandroidx/compose/foundation/Indication;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "DisclosurePanel", "enter", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "(Lcom/composeunstyled/DisclosureScope;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DisclosureKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Disclosure$lambda$3(DisclosureState disclosureState, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        Disclosure(disclosureState, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisclosureHeading_6vk1a7w$lambda$10(DisclosureScope disclosureScope, Modifier modifier, boolean z, Shape shape, long j, long j2, PaddingValues paddingValues, long j3, float f, Indication indication, MutableInteractionSource mutableInteractionSource, Alignment.Vertical vertical, Arrangement.Horizontal horizontal, Function2 function2, int i, int i2, int i3, Composer composer, int i4) {
        m9875DisclosureHeading6vk1a7w(disclosureScope, modifier, z, shape, j, j2, paddingValues, j3, f, indication, mutableInteractionSource, vertical, horizontal, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisclosureHeading_XMnMKNU$lambda$11(DisclosureScope disclosureScope, Function0 function0, Modifier modifier, boolean z, Shape shape, long j, long j2, PaddingValues paddingValues, long j3, float f, Indication indication, MutableInteractionSource mutableInteractionSource, Alignment.Vertical vertical, Arrangement.Horizontal horizontal, Function2 function2, int i, int i2, int i3, Composer composer, int i4) {
        m9876DisclosureHeadingXMnMKNU(disclosureScope, function0, modifier, z, shape, j, j2, paddingValues, j3, f, indication, mutableInteractionSource, vertical, horizontal, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisclosurePanel$lambda$12(DisclosureScope disclosureScope, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, Function2 function2, int i, int i2, Composer composer, int i3) {
        DisclosurePanel(disclosureScope, modifier, enterTransition, exitTransition, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final DisclosureState rememberDisclosureState(boolean z, Composer composer, int i, int i2) {
        composer.startReplaceGroup(447878211);
        if ((i2 & 1) != 0) {
            z = false;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(447878211, i, -1, "com.composeunstyled.rememberDisclosureState (Disclosure.kt:32)");
        }
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new DisclosureState(z);
            composer.updateRememberedValue(objRememberedValue);
        }
        DisclosureState disclosureState = (DisclosureState) objRememberedValue;
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return disclosureState;
    }

    public static final void Disclosure(DisclosureState disclosureState, Modifier modifier, final Function3<? super DisclosureScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1536494074);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && composerStartRestartGroup.changed(disclosureState)) ? 4 : 2) | i;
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
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    disclosureState = rememberDisclosureState(false, composerStartRestartGroup, 0, 1);
                    i3 &= -15;
                }
                if (i4 != 0) {
                    modifier = Modifier.INSTANCE;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1536494074, i3, -1, "com.composeunstyled.Disclosure (Disclosure.kt:75)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new DisclosureScope(disclosureState);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            DisclosureScope disclosureScope = (DisclosureScope) objRememberedValue;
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
            content.invoke(disclosureScope, composerStartRestartGroup, Integer.valueOf((i5 & 112) | 6));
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
        final DisclosureState disclosureState2 = disclosureState;
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisclosureKt.Disclosure$lambda$3(disclosureState2, modifier2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:236:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132  */
    /* JADX INFO: renamed from: DisclosureHeading-6vk1a7w, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9875DisclosureHeading6vk1a7w(final DisclosureScope DisclosureHeading, Modifier modifier, boolean z, Shape shape, long j, long j2, PaddingValues paddingValues, long j3, float f, Indication indication, MutableInteractionSource mutableInteractionSource, Alignment.Vertical vertical, Arrangement.Horizontal horizontal, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Shape rectangleShape;
        int i7;
        int i8;
        long jM5212getUnspecified0d7_KjU;
        long jM5186unboximpl;
        int i9;
        PaddingValues noPadding;
        int i10;
        long jM5212getUnspecified0d7_KjU2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f2;
        Indication indication2;
        float f3;
        Arrangement.Horizontal start;
        Indication indication3;
        MutableInteractionSource mutableInteractionSource2;
        Alignment.Vertical vertical2;
        long j4;
        PaddingValues paddingValues2;
        boolean z2;
        Modifier modifier2;
        Shape shape2;
        boolean z3;
        int i20;
        long j5;
        long j6;
        boolean z4;
        Object objRememberedValue;
        boolean z5;
        Object objRememberedValue2;
        Composer composer2;
        final Modifier modifier3;
        final boolean z6;
        final Shape shape3;
        final long j7;
        final long j8;
        final PaddingValues paddingValues3;
        final long j9;
        final float f4;
        final Indication indication4;
        final MutableInteractionSource mutableInteractionSource3;
        final Arrangement.Horizontal horizontal2;
        final Alignment.Vertical vertical3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(DisclosureHeading, "$this$DisclosureHeading");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2141463410);
        if ((Integer.MIN_VALUE & i3) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(DisclosureHeading) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i21 = i3 & 1;
        if (i21 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                i4 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            i5 = i3 & 2;
            if (i5 == 0) {
                i4 |= 384;
            } else {
                if ((i & 384) == 0) {
                    i4 |= composerStartRestartGroup.changed(z) ? 256 : 128;
                }
                i6 = i3 & 4;
                if (i6 != 0) {
                    i4 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        rectangleShape = shape;
                        i4 |= composerStartRestartGroup.changed(rectangleShape) ? 2048 : 1024;
                    }
                    i7 = i3 & 8;
                    if (i7 == 0) {
                        i4 |= 24576;
                        i8 = i21;
                        jM5212getUnspecified0d7_KjU = j;
                    } else {
                        i8 = i21;
                        jM5212getUnspecified0d7_KjU = j;
                        if ((i & 24576) == 0) {
                            i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 16384 : 8192;
                        }
                    }
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        jM5186unboximpl = j2;
                        i4 |= ((i3 & 16) == 0 && composerStartRestartGroup.changed(jM5186unboximpl)) ? 131072 : 65536;
                    } else {
                        jM5186unboximpl = j2;
                    }
                    i9 = i3 & 32;
                    if (i9 == 0) {
                        i4 |= 1572864;
                        noPadding = paddingValues;
                    } else {
                        noPadding = paddingValues;
                        if ((i & 1572864) == 0) {
                            i4 |= composerStartRestartGroup.changed(noPadding) ? 1048576 : 524288;
                        }
                    }
                    i10 = i3 & 64;
                    if (i10 != 0) {
                        if ((i & 12582912) == 0) {
                            int i22 = i4;
                            jM5212getUnspecified0d7_KjU2 = j3;
                            i11 = i22 | (composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU2) ? 8388608 : 4194304);
                        }
                        i12 = i3 & 128;
                        if (i12 != 0) {
                            i11 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            i11 |= composerStartRestartGroup.changed(f) ? 67108864 : 33554432;
                        }
                        if ((i & C.ENCODING_PCM_32BIT) == 0) {
                            i11 |= ((i3 & 256) == 0 && composerStartRestartGroup.changed(indication)) ? 536870912 : 268435456;
                        }
                        i13 = i3 & 512;
                        if (i13 != 0) {
                            i15 = i2 | 6;
                            i14 = i13;
                        } else if ((i2 & 6) == 0) {
                            i14 = i13;
                            i15 = i2 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 4 : 2);
                        } else {
                            i14 = i13;
                            i15 = i2;
                        }
                        i16 = i3 & 1024;
                        if (i16 != 0) {
                            i15 |= 48;
                            i17 = i16;
                        } else if ((i2 & 48) == 0) {
                            i17 = i16;
                            i15 |= composerStartRestartGroup.changed(vertical) ? 32 : 16;
                        } else {
                            i17 = i16;
                        }
                        int i23 = i15;
                        i18 = i3 & 2048;
                        if (i18 != 0) {
                            i19 = i23 | 384;
                        } else if ((i2 & 384) == 0) {
                            i19 = i23 | (composerStartRestartGroup.changed(horizontal) ? 256 : 128);
                        } else {
                            i19 = i23;
                        }
                        if ((i3 & 4096) != 0) {
                            i19 |= 3072;
                        } else if ((i2 & 3072) == 0) {
                            i19 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
                        }
                        if ((i11 & 306783379) != 306783378 || (i19 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                Modifier.Companion companion = i8 == 0 ? Modifier.INSTANCE : modifier;
                                boolean z7 = i5 == 0 ? true : z;
                                if (i6 != 0) {
                                    rectangleShape = RectangleShapeKt.getRectangleShape();
                                }
                                if (i7 != 0) {
                                    jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                }
                                if ((i3 & 16) != 0) {
                                    ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = composerStartRestartGroup.consume(localContentColor);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                                    i11 &= -458753;
                                }
                                if (i9 != 0) {
                                    noPadding = UtilsKt.getNoPadding();
                                }
                                if (i10 != 0) {
                                    jM5212getUnspecified0d7_KjU2 = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                }
                                Modifier modifier4 = companion;
                                float fM7925constructorimpl = i12 == 0 ? Dp.m7925constructorimpl(0) : f;
                                if ((i3 & 256) == 0) {
                                    ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                    f2 = fM7925constructorimpl;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume2 = composerStartRestartGroup.consume(localIndication);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    indication2 = (Indication) objConsume2;
                                    i11 &= -1879048193;
                                } else {
                                    f2 = fM7925constructorimpl;
                                    indication2 = indication;
                                }
                                MutableInteractionSource mutableInteractionSource4 = i14 == 0 ? null : mutableInteractionSource;
                                Alignment.Vertical centerVertically = i17 == 0 ? Alignment.INSTANCE.getCenterVertically() : vertical;
                                if (i18 == 0) {
                                    indication3 = indication2;
                                    mutableInteractionSource2 = mutableInteractionSource4;
                                    vertical2 = centerVertically;
                                    j4 = jM5186unboximpl;
                                    paddingValues2 = noPadding;
                                    start = Arrangement.INSTANCE.getStart();
                                    z2 = false;
                                    modifier2 = modifier4;
                                    f3 = f2;
                                } else {
                                    f3 = f2;
                                    start = horizontal;
                                    indication3 = indication2;
                                    mutableInteractionSource2 = mutableInteractionSource4;
                                    vertical2 = centerVertically;
                                    j4 = jM5186unboximpl;
                                    paddingValues2 = noPadding;
                                    z2 = false;
                                    modifier2 = modifier4;
                                }
                                long j10 = jM5212getUnspecified0d7_KjU2;
                                shape2 = rectangleShape;
                                z3 = z7;
                                i20 = i11;
                                j5 = j10;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 16) != 0) {
                                    i11 &= -458753;
                                }
                                if ((i3 & 256) != 0) {
                                    i11 &= -1879048193;
                                }
                                modifier2 = modifier;
                                f3 = f;
                                indication3 = indication;
                                mutableInteractionSource2 = mutableInteractionSource;
                                vertical2 = vertical;
                                start = horizontal;
                                j4 = jM5186unboximpl;
                                paddingValues2 = noPadding;
                                z2 = false;
                                j5 = jM5212getUnspecified0d7_KjU2;
                                shape2 = rectangleShape;
                                i20 = i11;
                                z3 = z;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                j6 = j4;
                            } else {
                                j6 = j4;
                                ComposerKt.traceEventStart(-2141463410, i20, i19, "com.composeunstyled.DisclosureHeading (Disclosure.kt:115)");
                            }
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            int i24 = i20 & 14;
                            z4 = i24 != 4 ? true : z2;
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return DisclosureKt.DisclosureHeading_6vk1a7w$lambda$7$lambda$6(DisclosureHeading, (SemanticsPropertyReceiver) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            boolean z8 = z3;
                            Shape shape4 = shape2;
                            boolean z9 = z2;
                            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier2, z9, (Function1) objRememberedValue, 1, null);
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            z5 = i24 != 4 ? true : z9;
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!z5 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DisclosureKt.DisclosureHeading_6vk1a7w$lambda$9$lambda$8(DisclosureHeading);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            int i25 = (i20 >> 3) & 33554416;
                            int i26 = ((i20 >> 27) & 14) | 24576 | ((i19 << 3) & 112) | (i19 & 896) | ((i19 << 6) & 7168);
                            long j11 = j6;
                            composer2 = composerStartRestartGroup;
                            ButtonKt.m9853ButtonY0X4mI((Function0) objRememberedValue2, z8, shape4, jM5212getUnspecified0d7_KjU, j11, paddingValues2, j5, f3, modifierSemantics$default, 0, indication3, mutableInteractionSource2, start, vertical2, ComposableLambdaKt.rememberComposableLambda(-521253760, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.composeunstyled.DisclosureKt$DisclosureHeading$3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                    invoke(rowScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope Button, Composer composer3, int i27) {
                                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                                    if ((i27 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-521253760, i27, -1, "com.composeunstyled.DisclosureHeading.<anonymous> (Disclosure.kt:144)");
                                    }
                                    content.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composer2, i25, i26, 512);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            z6 = z8;
                            shape3 = shape4;
                            j7 = jM5212getUnspecified0d7_KjU;
                            j8 = j11;
                            paddingValues3 = paddingValues2;
                            j9 = j5;
                            f4 = f3;
                            indication4 = indication3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            horizontal2 = start;
                            vertical3 = vertical2;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier3 = modifier;
                            z6 = z;
                            mutableInteractionSource3 = mutableInteractionSource;
                            horizontal2 = horizontal;
                            composer2 = composerStartRestartGroup;
                            j7 = jM5212getUnspecified0d7_KjU;
                            shape3 = rectangleShape;
                            paddingValues3 = noPadding;
                            vertical3 = vertical;
                            j9 = jM5212getUnspecified0d7_KjU2;
                            j8 = jM5186unboximpl;
                            f4 = f;
                            indication4 = indication;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return DisclosureKt.DisclosureHeading_6vk1a7w$lambda$10(DisclosureHeading, modifier3, z6, shape3, j7, j8, paddingValues3, j9, f4, indication4, mutableInteractionSource3, vertical3, horizontal2, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i4 |= 12582912;
                    i11 = i4;
                    jM5212getUnspecified0d7_KjU2 = j3;
                    i12 = i3 & 128;
                    if (i12 != 0) {
                    }
                    if ((i & C.ENCODING_PCM_32BIT) == 0) {
                    }
                    i13 = i3 & 512;
                    if (i13 != 0) {
                    }
                    i16 = i3 & 1024;
                    if (i16 != 0) {
                    }
                    int i232 = i15;
                    i18 = i3 & 2048;
                    if (i18 != 0) {
                    }
                    if ((i3 & 4096) != 0) {
                    }
                    if ((i11 & 306783379) != 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i8 == 0) {
                            }
                            if (i5 == 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (i7 != 0) {
                            }
                            if ((i3 & 16) != 0) {
                            }
                            if (i9 != 0) {
                            }
                            if (i10 != 0) {
                            }
                            Modifier modifier42 = companion;
                            if (i12 == 0) {
                            }
                            if ((i3 & 256) == 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i17 == 0) {
                            }
                            if (i18 == 0) {
                            }
                            long j102 = jM5212getUnspecified0d7_KjU2;
                            shape2 = rectangleShape;
                            z3 = z7;
                            i20 = i11;
                            j5 = j102;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            int i242 = i20 & 14;
                            if (i242 != 4) {
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z4) {
                                objRememberedValue = new Function1() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return DisclosureKt.DisclosureHeading_6vk1a7w$lambda$7$lambda$6(DisclosureHeading, (SemanticsPropertyReceiver) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                composerStartRestartGroup.endReplaceGroup();
                                boolean z82 = z3;
                                Shape shape42 = shape2;
                                boolean z92 = z2;
                                Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifier2, z92, (Function1) objRememberedValue, 1, null);
                                composerStartRestartGroup.startReplaceGroup(5004770);
                                if (i242 != 4) {
                                }
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!z5) {
                                    objRememberedValue2 = new Function0() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DisclosureKt.DisclosureHeading_6vk1a7w$lambda$9$lambda$8(DisclosureHeading);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    composerStartRestartGroup.endReplaceGroup();
                                    int i252 = (i20 >> 3) & 33554416;
                                    int i262 = ((i20 >> 27) & 14) | 24576 | ((i19 << 3) & 112) | (i19 & 896) | ((i19 << 6) & 7168);
                                    long j112 = j6;
                                    composer2 = composerStartRestartGroup;
                                    ButtonKt.m9853ButtonY0X4mI((Function0) objRememberedValue2, z82, shape42, jM5212getUnspecified0d7_KjU, j112, paddingValues2, j5, f3, modifierSemantics$default2, 0, indication3, mutableInteractionSource2, start, vertical2, ComposableLambdaKt.rememberComposableLambda(-521253760, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.composeunstyled.DisclosureKt$DisclosureHeading$3
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                            invoke(rowScope, composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope Button, Composer composer3, int i27) {
                                            Intrinsics.checkNotNullParameter(Button, "$this$Button");
                                            if ((i27 & 17) == 16 && composer3.getSkipping()) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-521253760, i27, -1, "com.composeunstyled.DisclosureHeading.<anonymous> (Disclosure.kt:144)");
                                            }
                                            content.invoke(composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54), composer2, i252, i262, 512);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    modifier3 = modifier2;
                                    z6 = z82;
                                    shape3 = shape42;
                                    j7 = jM5212getUnspecified0d7_KjU;
                                    j8 = j112;
                                    paddingValues3 = paddingValues2;
                                    j9 = j5;
                                    f4 = f3;
                                    indication4 = indication3;
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    horizontal2 = start;
                                    vertical3 = vertical2;
                                }
                            }
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                rectangleShape = shape;
                i7 = i3 & 8;
                if (i7 == 0) {
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                }
                i9 = i3 & 32;
                if (i9 == 0) {
                }
                i10 = i3 & 64;
                if (i10 != 0) {
                }
                i11 = i4;
                jM5212getUnspecified0d7_KjU2 = j3;
                i12 = i3 & 128;
                if (i12 != 0) {
                }
                if ((i & C.ENCODING_PCM_32BIT) == 0) {
                }
                i13 = i3 & 512;
                if (i13 != 0) {
                }
                i16 = i3 & 1024;
                if (i16 != 0) {
                }
                int i2322 = i15;
                i18 = i3 & 2048;
                if (i18 != 0) {
                }
                if ((i3 & 4096) != 0) {
                }
                if ((i11 & 306783379) != 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            i6 = i3 & 4;
            if (i6 != 0) {
            }
            rectangleShape = shape;
            i7 = i3 & 8;
            if (i7 == 0) {
            }
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
            }
            i9 = i3 & 32;
            if (i9 == 0) {
            }
            i10 = i3 & 64;
            if (i10 != 0) {
            }
            i11 = i4;
            jM5212getUnspecified0d7_KjU2 = j3;
            i12 = i3 & 128;
            if (i12 != 0) {
            }
            if ((i & C.ENCODING_PCM_32BIT) == 0) {
            }
            i13 = i3 & 512;
            if (i13 != 0) {
            }
            i16 = i3 & 1024;
            if (i16 != 0) {
            }
            int i23222 = i15;
            i18 = i3 & 2048;
            if (i18 != 0) {
            }
            if ((i3 & 4096) != 0) {
            }
            if ((i11 & 306783379) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i5 = i3 & 2;
        if (i5 == 0) {
        }
        i6 = i3 & 4;
        if (i6 != 0) {
        }
        rectangleShape = shape;
        i7 = i3 & 8;
        if (i7 == 0) {
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
        }
        i9 = i3 & 32;
        if (i9 == 0) {
        }
        i10 = i3 & 64;
        if (i10 != 0) {
        }
        i11 = i4;
        jM5212getUnspecified0d7_KjU2 = j3;
        i12 = i3 & 128;
        if (i12 != 0) {
        }
        if ((i & C.ENCODING_PCM_32BIT) == 0) {
        }
        i13 = i3 & 512;
        if (i13 != 0) {
        }
        i16 = i3 & 1024;
        if (i16 != 0) {
        }
        int i232222 = i15;
        i18 = i3 & 2048;
        if (i18 != 0) {
        }
        if ((i3 & 4096) != 0) {
        }
        if ((i11 & 306783379) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisclosureHeading_6vk1a7w$lambda$7$lambda$6(final DisclosureScope disclosureScope, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.heading(semantics);
        if (disclosureScope.getState$core_release().getExpanded()) {
            SemanticsPropertiesKt.collapse$default(semantics, null, new Function0() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(DisclosureKt.DisclosureHeading_6vk1a7w$lambda$7$lambda$6$lambda$4(disclosureScope));
                }
            }, 1, null);
        } else {
            SemanticsPropertiesKt.expand$default(semantics, null, new Function0() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(DisclosureKt.DisclosureHeading_6vk1a7w$lambda$7$lambda$6$lambda$5(disclosureScope));
                }
            }, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DisclosureHeading_6vk1a7w$lambda$7$lambda$6$lambda$4(DisclosureScope disclosureScope) {
        disclosureScope.getState$core_release().setExpanded(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DisclosureHeading_6vk1a7w$lambda$7$lambda$6$lambda$5(DisclosureScope disclosureScope) {
        disclosureScope.getState$core_release().setExpanded(true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisclosureHeading_6vk1a7w$lambda$9$lambda$8(DisclosureScope disclosureScope) {
        disclosureScope.getState$core_release().setExpanded(!disclosureScope.getState$core_release().getExpanded());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013a  */
    /* JADX INFO: renamed from: DisclosureHeading-XMnMKNU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9876DisclosureHeadingXMnMKNU(final DisclosureScope DisclosureHeading, final Function0<Unit> onClick, Modifier modifier, boolean z, Shape shape, long j, long j2, PaddingValues paddingValues, long j3, float f, Indication indication, MutableInteractionSource mutableInteractionSource, Alignment.Vertical vertical, Arrangement.Horizontal horizontal, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        boolean z2;
        int i6;
        Shape rectangleShape;
        int i7;
        long j4;
        int i8;
        int i9;
        long jM5212getUnspecified0d7_KjU;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long jM5186unboximpl;
        int i19;
        Indication indication2;
        MutableInteractionSource mutableInteractionSource2;
        long j5;
        Modifier modifier3;
        PaddingValues paddingValues2;
        int i20;
        Shape shape2;
        float f2;
        final Alignment.Vertical vertical2;
        Arrangement.Horizontal start;
        Indication indication3;
        long j6;
        long j7;
        Composer composer2;
        final Arrangement.Horizontal horizontal2;
        final MutableInteractionSource mutableInteractionSource3;
        final Indication indication4;
        final float f3;
        final PaddingValues paddingValues3;
        final boolean z3;
        final Modifier modifier4;
        final long j8;
        final long j9;
        final Shape shape3;
        final long j10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(DisclosureHeading, "$this$DisclosureHeading");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-437608678);
        if ((i3 & 1) != 0) {
            i4 = i | 48;
        } else if ((i & 48) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(onClick) ? 32 : 16) | i;
        } else {
            i4 = i;
        }
        int i21 = i3 & 2;
        if (i21 != 0) {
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
                i6 = i3 & 8;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        rectangleShape = shape;
                        i4 |= composerStartRestartGroup.changed(rectangleShape) ? 16384 : 8192;
                    }
                    i7 = i3 & 16;
                    if (i7 == 0) {
                        i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        j4 = j;
                    } else {
                        j4 = j;
                        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i4 |= composerStartRestartGroup.changed(j4) ? 131072 : 65536;
                        }
                    }
                    if ((i & 1572864) == 0) {
                        i4 |= ((i3 & 32) == 0 && composerStartRestartGroup.changed(j2)) ? 1048576 : 524288;
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= composerStartRestartGroup.changed(paddingValues) ? 8388608 : 4194304;
                    }
                    i9 = i3 & 128;
                    if (i9 == 0) {
                        i4 |= 100663296;
                        jM5212getUnspecified0d7_KjU = j3;
                    } else {
                        jM5212getUnspecified0d7_KjU = j3;
                        if ((i & 100663296) == 0) {
                            i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 67108864 : 33554432;
                        }
                    }
                    i10 = i3 & 256;
                    if (i10 != 0) {
                        if ((i & C.ENCODING_PCM_32BIT) == 0) {
                            i11 = i10;
                            i4 |= composerStartRestartGroup.changed(f) ? 536870912 : 268435456;
                        }
                        if ((i2 & 6) == 0) {
                            i12 = i2 | (((i3 & 512) == 0 && composerStartRestartGroup.changed(indication)) ? 4 : 2);
                        } else {
                            i12 = i2;
                        }
                        i13 = i3 & 1024;
                        if (i13 != 0) {
                            i12 |= 48;
                            i14 = i13;
                        } else if ((i2 & 48) == 0) {
                            i14 = i13;
                            i12 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 32 : 16;
                        } else {
                            i14 = i13;
                        }
                        int i22 = i12;
                        i15 = i3 & 2048;
                        if (i15 != 0) {
                            i16 = i22 | 384;
                        } else {
                            int i23 = i22;
                            if ((i2 & 384) == 0) {
                                i23 |= composerStartRestartGroup.changed(vertical) ? 256 : 128;
                            }
                            i16 = i23;
                        }
                        i17 = i3 & 4096;
                        if (i17 != 0) {
                            i18 = i16 | 3072;
                        } else {
                            int i24 = i16;
                            if ((i2 & 3072) == 0) {
                                i18 = i24 | (composerStartRestartGroup.changed(horizontal) ? 2048 : 1024);
                            } else {
                                i18 = i24;
                            }
                        }
                        if ((i3 & 8192) != 0) {
                            i18 |= 24576;
                        } else if ((i2 & 24576) == 0) {
                            i18 |= composerStartRestartGroup.changedInstance(content) ? 16384 : 8192;
                        }
                        if ((306783377 & i4) != 306783376 || (i18 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    z2 = true;
                                }
                                if (i6 != 0) {
                                    rectangleShape = RectangleShapeKt.getRectangleShape();
                                }
                                long jM5212getUnspecified0d7_KjU2 = i7 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j4;
                                if ((i3 & 32) == 0) {
                                    ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = composerStartRestartGroup.consume(localContentColor);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                                    i4 &= -3670017;
                                } else {
                                    jM5186unboximpl = j2;
                                }
                                PaddingValues noPadding = i8 == 0 ? UtilsKt.getNoPadding() : paddingValues;
                                if (i9 != 0) {
                                    jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                }
                                float fM7925constructorimpl = i11 == 0 ? Dp.m7925constructorimpl(0) : f;
                                if ((i3 & 512) == 0) {
                                    ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                    int i25 = i18;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume2 = composerStartRestartGroup.consume(localIndication);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    indication2 = (Indication) objConsume2;
                                    i19 = i25 & (-15);
                                } else {
                                    i19 = i18;
                                    indication2 = indication;
                                }
                                MutableInteractionSource mutableInteractionSource4 = i14 == 0 ? null : mutableInteractionSource;
                                Alignment.Vertical centerVertically = i15 == 0 ? Alignment.INSTANCE.getCenterVertically() : vertical;
                                if (i17 == 0) {
                                    Modifier modifier5 = modifier2;
                                    mutableInteractionSource2 = mutableInteractionSource4;
                                    j5 = jM5212getUnspecified0d7_KjU2;
                                    modifier3 = modifier5;
                                    vertical2 = centerVertically;
                                    start = Arrangement.INSTANCE.getStart();
                                    paddingValues2 = noPadding;
                                    i20 = i4;
                                    shape2 = rectangleShape;
                                    f2 = fM7925constructorimpl;
                                } else {
                                    Modifier modifier6 = modifier2;
                                    mutableInteractionSource2 = mutableInteractionSource4;
                                    j5 = jM5212getUnspecified0d7_KjU2;
                                    modifier3 = modifier6;
                                    paddingValues2 = noPadding;
                                    i20 = i4;
                                    shape2 = rectangleShape;
                                    f2 = fM7925constructorimpl;
                                    vertical2 = centerVertically;
                                    start = horizontal;
                                }
                                indication3 = indication2;
                                j6 = jM5212getUnspecified0d7_KjU;
                                j7 = jM5186unboximpl;
                                i18 = i19;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 32) != 0) {
                                    i4 &= -3670017;
                                }
                                if ((i3 & 512) != 0) {
                                    i18 &= -15;
                                }
                                paddingValues2 = paddingValues;
                                vertical2 = vertical;
                                start = horizontal;
                                i20 = i4;
                                shape2 = rectangleShape;
                                j5 = j4;
                                modifier3 = modifier2;
                                f2 = f;
                                indication3 = indication;
                                mutableInteractionSource2 = mutableInteractionSource;
                                j6 = jM5212getUnspecified0d7_KjU;
                                j7 = j2;
                            }
                            composerStartRestartGroup.endDefaults();
                            long j11 = j5;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-437608678, i20, i18, "com.composeunstyled.DisclosureHeading (Disclosure.kt:164)");
                            }
                            int i26 = i18;
                            int i27 = i20 >> 6;
                            boolean z4 = z2;
                            long j12 = j6;
                            Indication indication5 = indication3;
                            Shape shape4 = shape2;
                            composer2 = composerStartRestartGroup;
                            PaddingValues paddingValues4 = paddingValues2;
                            ButtonKt.m9853ButtonY0X4mI(onClick, z4, shape4, j11, j7, paddingValues4, j12, f2, modifier3, 0, indication5, mutableInteractionSource2, start, vertical2, ComposableLambdaKt.rememberComposableLambda(565135500, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.composeunstyled.DisclosureKt$DisclosureHeading$5
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                    invoke(rowScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope Button, Composer composer3, int i28) {
                                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                                    if ((i28 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(565135500, i28, -1, "com.composeunstyled.DisclosureHeading.<anonymous> (Disclosure.kt:180)");
                                    }
                                    content.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composer2, ((i20 >> 3) & 14) | (i27 & 112) | (i27 & 896) | (i27 & 7168) | (57344 & i27) | (458752 & i27) | (3670016 & i27) | (i27 & 29360128) | ((i20 << 18) & 234881024), (i26 & 14) | 24576 | (i26 & 112) | ((i26 >> 3) & 896) | ((i26 << 3) & 7168), 512);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            horizontal2 = start;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            indication4 = indication5;
                            f3 = f2;
                            paddingValues3 = paddingValues4;
                            z3 = z4;
                            modifier4 = modifier3;
                            j8 = j12;
                            j9 = j7;
                            shape3 = shape4;
                            j10 = j11;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            mutableInteractionSource3 = mutableInteractionSource;
                            vertical2 = vertical;
                            horizontal2 = horizontal;
                            composer2 = composerStartRestartGroup;
                            z3 = z2;
                            modifier4 = modifier2;
                            j9 = j2;
                            indication4 = indication;
                            Shape shape5 = rectangleShape;
                            paddingValues3 = paddingValues;
                            f3 = f;
                            j8 = jM5212getUnspecified0d7_KjU;
                            shape3 = shape5;
                            j10 = j4;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return DisclosureKt.DisclosureHeading_XMnMKNU$lambda$11(DisclosureHeading, onClick, modifier4, z3, shape3, j10, j9, paddingValues3, j8, f3, indication4, mutableInteractionSource3, vertical2, horizontal2, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i4 |= C.ENCODING_PCM_32BIT;
                    i11 = i10;
                    if ((i2 & 6) == 0) {
                    }
                    i13 = i3 & 1024;
                    if (i13 != 0) {
                    }
                    int i222 = i12;
                    i15 = i3 & 2048;
                    if (i15 != 0) {
                    }
                    i17 = i3 & 4096;
                    if (i17 != 0) {
                    }
                    if ((i3 & 8192) != 0) {
                    }
                    if ((306783377 & i4) != 306783376) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i21 != 0) {
                            }
                            if (i5 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (i7 == 0) {
                            }
                            if ((i3 & 32) == 0) {
                            }
                            if (i8 == 0) {
                            }
                            if (i9 != 0) {
                            }
                            if (i11 == 0) {
                            }
                            if ((i3 & 512) == 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i15 == 0) {
                            }
                            if (i17 == 0) {
                            }
                            indication3 = indication2;
                            j6 = jM5212getUnspecified0d7_KjU;
                            j7 = jM5186unboximpl;
                            i18 = i19;
                            composerStartRestartGroup.endDefaults();
                            long j112 = j5;
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            int i262 = i18;
                            int i272 = i20 >> 6;
                            boolean z42 = z2;
                            long j122 = j6;
                            Indication indication52 = indication3;
                            Shape shape42 = shape2;
                            composer2 = composerStartRestartGroup;
                            PaddingValues paddingValues42 = paddingValues2;
                            ButtonKt.m9853ButtonY0X4mI(onClick, z42, shape42, j112, j7, paddingValues42, j122, f2, modifier3, 0, indication52, mutableInteractionSource2, start, vertical2, ComposableLambdaKt.rememberComposableLambda(565135500, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.composeunstyled.DisclosureKt$DisclosureHeading$5
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                    invoke(rowScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope Button, Composer composer3, int i28) {
                                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                                    if ((i28 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(565135500, i28, -1, "com.composeunstyled.DisclosureHeading.<anonymous> (Disclosure.kt:180)");
                                    }
                                    content.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composer2, ((i20 >> 3) & 14) | (i272 & 112) | (i272 & 896) | (i272 & 7168) | (57344 & i272) | (458752 & i272) | (3670016 & i272) | (i272 & 29360128) | ((i20 << 18) & 234881024), (i262 & 14) | 24576 | (i262 & 112) | ((i262 >> 3) & 896) | ((i262 << 3) & 7168), 512);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            horizontal2 = start;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            indication4 = indication52;
                            f3 = f2;
                            paddingValues3 = paddingValues42;
                            z3 = z42;
                            modifier4 = modifier3;
                            j8 = j122;
                            j9 = j7;
                            shape3 = shape42;
                            j10 = j112;
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                rectangleShape = shape;
                i7 = i3 & 16;
                if (i7 == 0) {
                }
                if ((i & 1572864) == 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                i9 = i3 & 128;
                if (i9 == 0) {
                }
                i10 = i3 & 256;
                if (i10 != 0) {
                }
                i11 = i10;
                if ((i2 & 6) == 0) {
                }
                i13 = i3 & 1024;
                if (i13 != 0) {
                }
                int i2222 = i12;
                i15 = i3 & 2048;
                if (i15 != 0) {
                }
                i17 = i3 & 4096;
                if (i17 != 0) {
                }
                if ((i3 & 8192) != 0) {
                }
                if ((306783377 & i4) != 306783376) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            z2 = z;
            i6 = i3 & 8;
            if (i6 != 0) {
            }
            rectangleShape = shape;
            i7 = i3 & 16;
            if (i7 == 0) {
            }
            if ((i & 1572864) == 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            i9 = i3 & 128;
            if (i9 == 0) {
            }
            i10 = i3 & 256;
            if (i10 != 0) {
            }
            i11 = i10;
            if ((i2 & 6) == 0) {
            }
            i13 = i3 & 1024;
            if (i13 != 0) {
            }
            int i22222 = i12;
            i15 = i3 & 2048;
            if (i15 != 0) {
            }
            i17 = i3 & 4096;
            if (i17 != 0) {
            }
            if ((i3 & 8192) != 0) {
            }
            if ((306783377 & i4) != 306783376) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        z2 = z;
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        rectangleShape = shape;
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        i9 = i3 & 128;
        if (i9 == 0) {
        }
        i10 = i3 & 256;
        if (i10 != 0) {
        }
        i11 = i10;
        if ((i2 & 6) == 0) {
        }
        i13 = i3 & 1024;
        if (i13 != 0) {
        }
        int i222222 = i12;
        i15 = i3 & 2048;
        if (i15 != 0) {
        }
        i17 = i3 & 4096;
        if (i17 != 0) {
        }
        if ((i3 & 8192) != 0) {
        }
        if ((306783377 & i4) != 306783376) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DisclosurePanel(final DisclosureScope disclosureScope, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        EnterTransition appearInstantly;
        int i5;
        ExitTransition disappearInstantly;
        final Modifier modifier3;
        final EnterTransition enterTransition2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(disclosureScope, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-757394502);
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(disclosureScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 1;
        if (i6 != 0) {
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
                    appearInstantly = enterTransition;
                    i3 |= composerStartRestartGroup.changed(appearInstantly) ? 256 : 128;
                }
                i5 = i2 & 4;
                if (i5 == 0) {
                    if ((i & 3072) == 0) {
                        disappearInstantly = exitTransition;
                        i3 |= composerStartRestartGroup.changed(disappearInstantly) ? 2048 : 1024;
                    }
                    if ((i2 & 8) == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        i3 |= composerStartRestartGroup.changedInstance(content) ? 16384 : 8192;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        Modifier.Companion companion = i6 == 0 ? Modifier.INSTANCE : modifier2;
                        if (i4 != 0) {
                            appearInstantly = UtilsKt.getAppearInstantly();
                        }
                        if (i5 != 0) {
                            disappearInstantly = UtilsKt.getDisappearInstantly();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-757394502, i3, -1, "com.composeunstyled.DisclosurePanel (Disclosure.kt:198)");
                        }
                        EnterTransition enterTransition3 = appearInstantly;
                        Modifier modifier4 = companion;
                        AnimatedVisibilityKt.AnimatedVisibility(disclosureScope.getState$core_release().getExpanded(), modifier4, enterTransition3, disappearInstantly, (String) null, ComposableLambdaKt.rememberComposableLambda(749395602, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.composeunstyled.DisclosureKt.DisclosurePanel.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                                invoke(animatedVisibilityScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i7) {
                                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(749395602, i7, -1, "com.composeunstyled.DisclosurePanel.<anonymous> (Disclosure.kt:205)");
                                }
                                content.invoke(composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 896) | (i3 & 7168), 16);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        enterTransition2 = enterTransition3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        enterTransition2 = appearInstantly;
                    }
                    final ExitTransition exitTransition2 = disappearInstantly;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.DisclosureKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DisclosureKt.DisclosurePanel$lambda$12(disclosureScope, modifier3, enterTransition2, exitTransition2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                disappearInstantly = exitTransition;
                if ((i2 & 8) == 0) {
                }
                if ((i3 & 9363) == 9362) {
                    if (i6 == 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    EnterTransition enterTransition32 = appearInstantly;
                    Modifier modifier42 = companion;
                    AnimatedVisibilityKt.AnimatedVisibility(disclosureScope.getState$core_release().getExpanded(), modifier42, enterTransition32, disappearInstantly, (String) null, ComposableLambdaKt.rememberComposableLambda(749395602, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.composeunstyled.DisclosureKt.DisclosurePanel.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                            invoke(animatedVisibilityScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i7) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(749395602, i7, -1, "com.composeunstyled.DisclosurePanel.<anonymous> (Disclosure.kt:205)");
                            }
                            content.invoke(composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 896) | (i3 & 7168), 16);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = modifier42;
                    enterTransition2 = enterTransition32;
                }
                final ExitTransition exitTransition22 = disappearInstantly;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            appearInstantly = enterTransition;
            i5 = i2 & 4;
            if (i5 == 0) {
            }
            disappearInstantly = exitTransition;
            if ((i2 & 8) == 0) {
            }
            if ((i3 & 9363) == 9362) {
            }
            final ExitTransition exitTransition222 = disappearInstantly;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 2;
        if (i4 == 0) {
        }
        appearInstantly = enterTransition;
        i5 = i2 & 4;
        if (i5 == 0) {
        }
        disappearInstantly = exitTransition;
        if ((i2 & 8) == 0) {
        }
        if ((i3 & 9363) == 9362) {
        }
        final ExitTransition exitTransition2222 = disappearInstantly;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}
