package com.composeunstyled;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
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
import androidx.compose.ui.focus.FocusEnterExitScope;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesKt;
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
import androidx.compose.ui.semantics.Role;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.exoplayer2.C;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TabGroup.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u00072\u0010\u0010\b\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a}\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b!\u0010\"\u001a \u0001\u0010#\u001a\u00020\u00042\n\u0010$\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040(2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020&2\b\b\u0002\u0010*\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00040(¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b/\u00100\u001au\u00101\u001a\u00020\u00042\n\u0010$\u001a\u00060\u0006j\u0002`\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u00102\u001a\u0002032\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b5\u00106\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"LocalTabsRegistry", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/composeunstyled/TabsRegistry;", "TabGroup", "", "selectedTab", "", "Lcom/composeunstyled/TabKey;", "tabs", "", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "TabList", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "Landroidx/compose/foundation/layout/RowScope;", "TabList--nWoaYo", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Tab", "key", "selected", "", "onSelected", "Lkotlin/Function0;", "enabled", "activateOnFocus", "indication", "Landroidx/compose/foundation/Indication;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Tab-R3CKDEk", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/Indication;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "TabPanel", "contentAlignment", "Landroidx/compose/ui/Alignment;", "Landroidx/compose/foundation/layout/BoxScope;", "TabPanel-X-z6DiA", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TabGroupKt {
    private static final ProvidableCompositionLocal<TabsRegistry> LocalTabsRegistry = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TabGroupKt.LocalTabsRegistry$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabGroup$lambda$11(String str, List list, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        TabGroup(str, list, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabList__nWoaYo$lambda$16(Modifier modifier, Shape shape, long j, long j2, PaddingValues paddingValues, Orientation orientation, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, Function3 function3, int i, int i2, Composer composer, int i3) {
        m9905TabListnWoaYo(modifier, shape, j, j2, paddingValues, orientation, horizontal, vertical, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabPanel_X_z6DiA$lambda$24(String str, Modifier modifier, Shape shape, long j, long j2, PaddingValues paddingValues, Alignment alignment, Function3 function3, int i, int i2, Composer composer, int i3) {
        m9906TabPanelXz6DiA(str, modifier, shape, j, j2, paddingValues, alignment, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tab_R3CKDEk$lambda$22(String str, boolean z, Function0 function0, Modifier modifier, boolean z2, boolean z3, Indication indication, MutableInteractionSource mutableInteractionSource, Shape shape, long j, long j2, PaddingValues paddingValues, Function2 function2, int i, int i2, int i3, Composer composer, int i4) {
        m9904TabR3CKDEk(str, z, function0, modifier, z2, z3, indication, mutableInteractionSource, shape, j, j2, paddingValues, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TabsRegistry LocalTabsRegistry$lambda$0() {
        return new TabsRegistry();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e0 A[LOOP:0: B:60:0x00da->B:62:0x00e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114 A[LOOP:1: B:64:0x010e->B:66:0x0114, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TabGroup(final String selectedTab, final List<String> tabs, Modifier modifier, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean zChanged;
        Object objRememberedValue;
        final TabsRegistry tabsRegistry;
        boolean zChanged2;
        Object objRememberedValue2;
        boolean zChanged3;
        Object objRememberedValue3;
        int currentCompositeKeyHash;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(761786455);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(selectedTab) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(tabs) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i2 & 8) == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(761786455, i3, -1, "com.composeunstyled.TabGroup (TabGroup.kt:41)");
                }
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(tabs);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    List<String> list = tabs;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                    for (Object obj : list) {
                        linkedHashMap.put(obj, new FocusRequester());
                    }
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                    for (Object obj2 : list) {
                        linkedHashMap3.put(obj2, new FocusRequester());
                    }
                    TabsRegistry tabsRegistry2 = new TabsRegistry();
                    tabsRegistry2.setTabKeys(tabs);
                    tabsRegistry2.setTabFocusRequesters(linkedHashMap2);
                    tabsRegistry2.setPanelsFocusRequesters(linkedHashMap3);
                    composerStartRestartGroup.updateRememberedValue(tabsRegistry2);
                    objRememberedValue = tabsRegistry2;
                }
                tabsRegistry = (TabsRegistry) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(tabsRegistry) | ((i3 & 14) != 4);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TabGroupKt.TabGroup$lambda$6$lambda$5(tabsRegistry, selectedTab);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.SideEffect((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged3 = composerStartRestartGroup.changed(tabsRegistry);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TabGroupKt.TabGroup$lambda$9$lambda$8(tabsRegistry, (FocusProperties) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierFocusGroup = FocusableKt.focusGroup(FocusPropertiesKt.focusProperties(modifier2, (Function1) objRememberedValue3));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFocusGroup);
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
                Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                CompositionLocalKt.CompositionLocalProvider(LocalTabsRegistry.provides(tabsRegistry), ComposableLambdaKt.rememberComposableLambda(-338902259, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.TabGroupKt$TabGroup$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i5) {
                        if ((i5 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-338902259, i5, -1, "com.composeunstyled.TabGroup.<anonymous>.<anonymous> (TabGroup.kt:70)");
                        }
                        content.invoke(columnScopeInstance, composer2, 0);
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
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                final Modifier modifier3 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return TabGroupKt.TabGroup$lambda$11(selectedTab, tabs, modifier3, content, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i2 & 8) == 0) {
        }
        if ((i3 & 1171) == 1170) {
            if (i4 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(tabs);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                List<String> list2 = tabs;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                while (r13.hasNext()) {
                }
                LinkedHashMap linkedHashMap22 = linkedHashMap4;
                LinkedHashMap linkedHashMap32 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                while (r8.hasNext()) {
                }
                TabsRegistry tabsRegistry22 = new TabsRegistry();
                tabsRegistry22.setTabKeys(tabs);
                tabsRegistry22.setTabFocusRequesters(linkedHashMap22);
                tabsRegistry22.setPanelsFocusRequesters(linkedHashMap32);
                composerStartRestartGroup.updateRememberedValue(tabsRegistry22);
                objRememberedValue = tabsRegistry22;
                tabsRegistry = (TabsRegistry) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(tabsRegistry) | ((i3 & 14) != 4);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TabGroupKt.TabGroup$lambda$6$lambda$5(tabsRegistry, selectedTab);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.SideEffect((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged3 = composerStartRestartGroup.changed(tabsRegistry);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function1() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TabGroupKt.TabGroup$lambda$9$lambda$8(tabsRegistry, (FocusProperties) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierFocusGroup2 = FocusableKt.focusGroup(FocusPropertiesKt.focusProperties(modifier2, (Function1) objRememberedValue3));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFocusGroup2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (!composerStartRestartGroup.getInserting()) {
                        }
                        composerM4495constructorimpl = Updater.m4495constructorimpl(composerStartRestartGroup);
                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4495constructorimpl.getInserting()) {
                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                            final ColumnScope columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            CompositionLocalKt.CompositionLocalProvider(LocalTabsRegistry.provides(tabsRegistry), ComposableLambdaKt.rememberComposableLambda(-338902259, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.TabGroupKt$TabGroup$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                    invoke(composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i5) {
                                    if ((i5 & 3) == 2 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-338902259, i5, -1, "com.composeunstyled.TabGroup.<anonymous>.<anonymous> (TabGroup.kt:70)");
                                    }
                                    content.invoke(columnScopeInstance2, composer2, 0);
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
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabGroup$lambda$6$lambda$5(TabsRegistry tabsRegistry, String str) {
        tabsRegistry.setActivatedTab(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabGroup$lambda$9$lambda$8(final TabsRegistry tabsRegistry, FocusProperties focusProperties) {
        Intrinsics.checkNotNullParameter(focusProperties, "$this$focusProperties");
        focusProperties.setOnEnter(new Function1() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TabGroupKt.TabGroup$lambda$9$lambda$8$lambda$7(tabsRegistry, (FocusEnterExitScope) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabGroup$lambda$9$lambda$8$lambda$7(TabsRegistry tabsRegistry, FocusEnterExitScope focusEnterExitScope) {
        Intrinsics.checkNotNullParameter(focusEnterExitScope, "<this>");
        String activatedTab = tabsRegistry.getActivatedTab();
        if (activatedTab != null && (FocusDirection.m4811equalsimpl0(focusEnterExitScope.getRequestedFocusDirection(), FocusDirection.INSTANCE.m4819getNextdhqQ8s()) || FocusDirection.m4811equalsimpl0(focusEnterExitScope.getRequestedFocusDirection(), FocusDirection.INSTANCE.m4820getPreviousdhqQ8s()))) {
            FocusRequester.m4839requestFocus3ESFkO8$default((FocusRequester) MapsKt.getValue(tabsRegistry.getTabFocusRequesters(), activatedTab), 0, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011a  */
    /* JADX INFO: renamed from: TabList--nWoaYo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9905TabListnWoaYo(Modifier modifier, Shape shape, long j, long j2, PaddingValues paddingValues, Orientation orientation, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Shape rectangleShape;
        int i4;
        long j3;
        int i5;
        long j4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        final Orientation orientation2;
        long j5;
        final TabsRegistry tabsRegistry;
        final List<String> tabKeys;
        boolean zChangedInstance;
        Object objRememberedValue;
        boolean zChanged;
        Object objRememberedValue2;
        int currentCompositeKeyHash;
        Orientation orientation3;
        Composer composerM4495constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Arrangement.Horizontal horizontal2;
        final Shape shape2;
        final long j6;
        final Alignment.Vertical vertical2;
        final PaddingValues paddingValues2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2017582249);
        int i12 = i2 & 1;
        if (i12 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                rectangleShape = shape;
                i3 |= composerStartRestartGroup.changed(rectangleShape) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    j3 = j;
                    i3 |= composerStartRestartGroup.changed(j3) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        j4 = j2;
                        i3 |= composerStartRestartGroup.changed(j4) ? 2048 : 1024;
                    }
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else {
                        if ((i & 24576) == 0) {
                            i3 |= composerStartRestartGroup.changed(paddingValues) ? 16384 : 8192;
                        }
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= composerStartRestartGroup.changed(orientation == null ? -1 : orientation.ordinal()) ? 131072 : 65536;
                        }
                        i8 = i2 & 64;
                        if (i8 != 0) {
                            i3 |= 1572864;
                        } else {
                            if ((i & 1572864) == 0) {
                                i9 = i8;
                                i3 |= composerStartRestartGroup.changed(horizontal) ? 1048576 : 524288;
                            }
                            i10 = i2 & 128;
                            if (i10 != 0) {
                                if ((i & 12582912) == 0) {
                                    i11 = i10;
                                    i3 |= composerStartRestartGroup.changed(vertical) ? 8388608 : 4194304;
                                }
                                if ((i2 & 256) != 0) {
                                    i3 |= 100663296;
                                } else if ((i & 100663296) == 0) {
                                    i3 |= composerStartRestartGroup.changedInstance(content) ? 67108864 : 33554432;
                                }
                                if ((38347923 & i3) != 38347922 || !composerStartRestartGroup.getSkipping()) {
                                    if (i12 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i13 != 0) {
                                        rectangleShape = RectangleShapeKt.getRectangleShape();
                                    }
                                    long jM5212getUnspecified0d7_KjU = i4 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j3;
                                    long jM5212getUnspecified0d7_KjU2 = i5 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j4;
                                    PaddingValues noPadding = i6 == 0 ? UtilsKt.getNoPadding() : paddingValues;
                                    orientation2 = i7 == 0 ? Orientation.Horizontal : orientation;
                                    Arrangement.Horizontal start = i9 == 0 ? Arrangement.INSTANCE.getStart() : horizontal;
                                    Alignment.Vertical top = i11 == 0 ? Alignment.INSTANCE.getTop() : vertical;
                                    if (ComposerKt.isTraceInProgress()) {
                                        j5 = jM5212getUnspecified0d7_KjU;
                                    } else {
                                        j5 = jM5212getUnspecified0d7_KjU;
                                        ComposerKt.traceEventStart(-2017582249, i3, -1, "com.composeunstyled.TabList (TabGroup.kt:86)");
                                    }
                                    ProvidableCompositionLocal<TabsRegistry> providableCompositionLocal = LocalTabsRegistry;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = composerStartRestartGroup.consume(providableCompositionLocal);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    tabsRegistry = (TabsRegistry) objConsume;
                                    tabKeys = tabsRegistry.getTabKeys();
                                    int i14 = i3;
                                    long j7 = j5;
                                    Modifier modifierPadding = PaddingKt.padding(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(SelectableGroupKt.selectableGroup(FocusableKt.focusGroup(FocusRestorerKt.focusRestorer$default(modifier2, null, 1, null))), rectangleShape), j5, null, 2, null), noPadding);
                                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                                    PaddingValues paddingValues3 = noPadding;
                                    zChangedInstance = ((i14 & 458752) != 131072) | composerStartRestartGroup.changedInstance(tabKeys) | composerStartRestartGroup.changed(tabsRegistry);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.TabGroupKt$TabList$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                                return m9907invokeZmokQxo(keyEvent.m6310unboximpl());
                                            }

                                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                            public final Boolean m9907invokeZmokQxo(android.view.KeyEvent event) {
                                                Intrinsics.checkNotNullParameter(event, "event");
                                                boolean z = false;
                                                if (orientation2 == Orientation.Horizontal && Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6089getDirectionLeftEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        FocusRequester focusRequester = tabsRegistry.getTabFocusRequesters().get(tabKeys.get(((CollectionsKt.indexOf((List<? extends String>) tabKeys, tabsRegistry.getFocusedTab()) - 1) + tabKeys.size()) % tabKeys.size()));
                                                        Intrinsics.checkNotNull(focusRequester);
                                                        FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
                                                    }
                                                } else if (orientation2 == Orientation.Horizontal && Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6090getDirectionRightEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        FocusRequester focusRequester2 = tabsRegistry.getTabFocusRequesters().get(tabKeys.get((CollectionsKt.indexOf((List<? extends String>) tabKeys, tabsRegistry.getFocusedTab()) + 1) % tabKeys.size()));
                                                        Intrinsics.checkNotNull(focusRequester2);
                                                        FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester2, 0, 1, null);
                                                    }
                                                } else if (orientation2 == Orientation.Vertical && Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6091getDirectionUpEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        FocusRequester focusRequester3 = tabsRegistry.getTabFocusRequesters().get(tabKeys.get(((CollectionsKt.indexOf((List<? extends String>) tabKeys, tabsRegistry.getFocusedTab()) - 1) + tabKeys.size()) % tabKeys.size()));
                                                        Intrinsics.checkNotNull(focusRequester3);
                                                        FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester3, 0, 1, null);
                                                    }
                                                } else if (orientation2 == Orientation.Vertical && Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6086getDirectionDownEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        FocusRequester focusRequester4 = tabsRegistry.getTabFocusRequesters().get(tabKeys.get((CollectionsKt.indexOf((List<? extends String>) tabKeys, tabsRegistry.getFocusedTab()) + 1) % tabKeys.size()));
                                                        Intrinsics.checkNotNull(focusRequester4);
                                                        FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester4, 0, 1, null);
                                                    }
                                                } else if (Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6128getHomeEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        FocusRequester.m4839requestFocus3ESFkO8$default((FocusRequester) MapsKt.getValue(tabsRegistry.getTabFocusRequesters(), (String) CollectionsKt.first((List) tabKeys)), 0, 1, null);
                                                    }
                                                } else {
                                                    if (Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6164getMoveEndEK5gGoQ())) {
                                                        if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                            FocusRequester.m4839requestFocus3ESFkO8$default((FocusRequester) MapsKt.getValue(tabsRegistry.getTabFocusRequesters(), (String) CollectionsKt.last((List) tabKeys)), 0, 1, null);
                                                        }
                                                    }
                                                    return Boolean.valueOf(z);
                                                }
                                                z = true;
                                                return Boolean.valueOf(z);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(modifierPadding, (Function1) objRememberedValue);
                                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                                    zChanged = composerStartRestartGroup.changed(tabsRegistry) | composerStartRestartGroup.changedInstance(tabKeys);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = new Function1() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda7
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return TabGroupKt.TabList__nWoaYo$lambda$14$lambda$13(tabsRegistry, tabKeys, (FocusState) obj);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierOnKeyEvent, (Function1) objRememberedValue2);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, top, composerStartRestartGroup, (((i14 >> 15) & 1008) >> 3) & 126);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnFocusChanged);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    orientation3 = orientation2;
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
                                    CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(jM5212getUnspecified0d7_KjU2)), ComposableLambdaKt.rememberComposableLambda(1878345907, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.TabGroupKt$TabList$3$1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                            invoke(composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer2, int i15) {
                                            if ((i15 & 3) == 2 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1878345907, i15, -1, "com.composeunstyled.TabList.<anonymous>.<anonymous> (TabGroup.kt:183)");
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
                                    horizontal2 = start;
                                    shape2 = rectangleShape;
                                    j6 = jM5212getUnspecified0d7_KjU2;
                                    vertical2 = top;
                                    j3 = j7;
                                    paddingValues2 = paddingValues3;
                                    modifier2 = modifier3;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    paddingValues2 = paddingValues;
                                    orientation3 = orientation;
                                    horizontal2 = horizontal;
                                    vertical2 = vertical;
                                    shape2 = rectangleShape;
                                    j6 = j4;
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    final Modifier modifier4 = modifier2;
                                    final long j8 = j3;
                                    final Arrangement.Horizontal horizontal3 = horizontal2;
                                    final Orientation orientation4 = orientation3;
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return TabGroupKt.TabList__nWoaYo$lambda$16(modifier4, shape2, j8, j6, paddingValues2, orientation4, horizontal3, vertical2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i3 |= 12582912;
                            i11 = i10;
                            if ((i2 & 256) != 0) {
                            }
                            if ((38347923 & i3) != 38347922) {
                                if (i12 != 0) {
                                }
                                if (i13 != 0) {
                                }
                                if (i4 == 0) {
                                }
                                if (i5 == 0) {
                                }
                                if (i6 == 0) {
                                }
                                if (i7 == 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i11 == 0) {
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                ProvidableCompositionLocal<TabsRegistry> providableCompositionLocal2 = LocalTabsRegistry;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal2);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                tabsRegistry = (TabsRegistry) objConsume2;
                                tabKeys = tabsRegistry.getTabKeys();
                                int i142 = i3;
                                long j72 = j5;
                                Modifier modifierPadding2 = PaddingKt.padding(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(SelectableGroupKt.selectableGroup(FocusableKt.focusGroup(FocusRestorerKt.focusRestorer$default(modifier2, null, 1, null))), rectangleShape), j5, null, 2, null), noPadding);
                                composerStartRestartGroup.startReplaceGroup(-1746271574);
                                PaddingValues paddingValues32 = noPadding;
                                zChangedInstance = ((i142 & 458752) != 131072) | composerStartRestartGroup.changedInstance(tabKeys) | composerStartRestartGroup.changed(tabsRegistry);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChangedInstance) {
                                    objRememberedValue = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.TabGroupKt$TabList$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                            return m9907invokeZmokQxo(keyEvent.m6310unboximpl());
                                        }

                                        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                        public final Boolean m9907invokeZmokQxo(android.view.KeyEvent event) {
                                            Intrinsics.checkNotNullParameter(event, "event");
                                            boolean z = false;
                                            if (orientation2 == Orientation.Horizontal && Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6089getDirectionLeftEK5gGoQ())) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    FocusRequester focusRequester = tabsRegistry.getTabFocusRequesters().get(tabKeys.get(((CollectionsKt.indexOf((List<? extends String>) tabKeys, tabsRegistry.getFocusedTab()) - 1) + tabKeys.size()) % tabKeys.size()));
                                                    Intrinsics.checkNotNull(focusRequester);
                                                    FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
                                                }
                                            } else if (orientation2 == Orientation.Horizontal && Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6090getDirectionRightEK5gGoQ())) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    FocusRequester focusRequester2 = tabsRegistry.getTabFocusRequesters().get(tabKeys.get((CollectionsKt.indexOf((List<? extends String>) tabKeys, tabsRegistry.getFocusedTab()) + 1) % tabKeys.size()));
                                                    Intrinsics.checkNotNull(focusRequester2);
                                                    FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester2, 0, 1, null);
                                                }
                                            } else if (orientation2 == Orientation.Vertical && Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6091getDirectionUpEK5gGoQ())) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    FocusRequester focusRequester3 = tabsRegistry.getTabFocusRequesters().get(tabKeys.get(((CollectionsKt.indexOf((List<? extends String>) tabKeys, tabsRegistry.getFocusedTab()) - 1) + tabKeys.size()) % tabKeys.size()));
                                                    Intrinsics.checkNotNull(focusRequester3);
                                                    FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester3, 0, 1, null);
                                                }
                                            } else if (orientation2 == Orientation.Vertical && Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6086getDirectionDownEK5gGoQ())) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    FocusRequester focusRequester4 = tabsRegistry.getTabFocusRequesters().get(tabKeys.get((CollectionsKt.indexOf((List<? extends String>) tabKeys, tabsRegistry.getFocusedTab()) + 1) % tabKeys.size()));
                                                    Intrinsics.checkNotNull(focusRequester4);
                                                    FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester4, 0, 1, null);
                                                }
                                            } else if (Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6128getHomeEK5gGoQ())) {
                                                if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    FocusRequester.m4839requestFocus3ESFkO8$default((FocusRequester) MapsKt.getValue(tabsRegistry.getTabFocusRequesters(), (String) CollectionsKt.first((List) tabKeys)), 0, 1, null);
                                                }
                                            } else {
                                                if (Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6164getMoveEndEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        FocusRequester.m4839requestFocus3ESFkO8$default((FocusRequester) MapsKt.getValue(tabsRegistry.getTabFocusRequesters(), (String) CollectionsKt.last((List) tabKeys)), 0, 1, null);
                                                    }
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                            z = true;
                                            return Boolean.valueOf(z);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    composerStartRestartGroup.endReplaceGroup();
                                    Modifier modifierOnKeyEvent2 = KeyInputModifierKt.onKeyEvent(modifierPadding2, (Function1) objRememberedValue);
                                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                                    zChanged = composerStartRestartGroup.changed(tabsRegistry) | composerStartRestartGroup.changedInstance(tabKeys);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged) {
                                        objRememberedValue2 = new Function1() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda7
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return TabGroupKt.TabList__nWoaYo$lambda$14$lambda$13(tabsRegistry, tabKeys, (FocusState) obj);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                        composerStartRestartGroup.endReplaceGroup();
                                        Modifier modifierOnFocusChanged2 = FocusChangedModifierKt.onFocusChanged(modifierOnKeyEvent2, (Function1) objRememberedValue2);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(start, top, composerStartRestartGroup, (((i142 >> 15) & 1008) >> 3) & 126);
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnFocusChanged2);
                                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        orientation3 = orientation2;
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
                                            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(jM5212getUnspecified0d7_KjU2)), ComposableLambdaKt.rememberComposableLambda(1878345907, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.TabGroupKt$TabList$3$1
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                                    invoke(composer2, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer2, int i15) {
                                                    if ((i15 & 3) == 2 && composer2.getSkipping()) {
                                                        composer2.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1878345907, i15, -1, "com.composeunstyled.TabList.<anonymous>.<anonymous> (TabGroup.kt:183)");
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
                                            horizontal2 = start;
                                            shape2 = rectangleShape;
                                            j6 = jM5212getUnspecified0d7_KjU2;
                                            vertical2 = top;
                                            j3 = j72;
                                            paddingValues2 = paddingValues32;
                                            modifier2 = modifier32;
                                        }
                                    }
                                }
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                            }
                        }
                        i9 = i8;
                        i10 = i2 & 128;
                        if (i10 != 0) {
                        }
                        i11 = i10;
                        if ((i2 & 256) != 0) {
                        }
                        if ((38347923 & i3) != 38347922) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                        }
                    }
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                    }
                    i9 = i8;
                    i10 = i2 & 128;
                    if (i10 != 0) {
                    }
                    i11 = i10;
                    if ((i2 & 256) != 0) {
                    }
                    if ((38347923 & i3) != 38347922) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                j4 = j2;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                }
                i9 = i8;
                i10 = i2 & 128;
                if (i10 != 0) {
                }
                i11 = i10;
                if ((i2 & 256) != 0) {
                }
                if ((38347923 & i3) != 38347922) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            j3 = j;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            j4 = j2;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            i8 = i2 & 64;
            if (i8 != 0) {
            }
            i9 = i8;
            i10 = i2 & 128;
            if (i10 != 0) {
            }
            i11 = i10;
            if ((i2 & 256) != 0) {
            }
            if ((38347923 & i3) != 38347922) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        rectangleShape = shape;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        j3 = j;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        j4 = j2;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        i8 = i2 & 64;
        if (i8 != 0) {
        }
        i9 = i8;
        i10 = i2 & 128;
        if (i10 != 0) {
        }
        i11 = i10;
        if ((i2 & 256) != 0) {
        }
        if ((38347923 & i3) != 38347922) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabList__nWoaYo$lambda$14$lambda$13(TabsRegistry tabsRegistry, List list, FocusState it) {
        FocusRequester focusRequester;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getHasFocus() && tabsRegistry.getFocusedTab() == null && (focusRequester = tabsRegistry.getTabFocusRequesters().get(CollectionsKt.firstOrNull(list))) != null) {
            FocusRequester.m4839requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0129  */
    /* JADX INFO: renamed from: Tab-R3CKDEk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9904TabR3CKDEk(final String key, final boolean z, final Function0<Unit> onSelected, Modifier modifier, boolean z2, boolean z3, Indication indication, MutableInteractionSource mutableInteractionSource, Shape shape, long j, long j2, PaddingValues paddingValues, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        boolean z4;
        int i5;
        Modifier modifier2;
        int i6;
        boolean z5;
        int i7;
        Indication indication2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long jM5212getUnspecified0d7_KjU;
        int i14;
        int i15;
        int i16;
        Modifier.Companion companion;
        final boolean z6;
        MutableInteractionSource mutableInteractionSource2;
        final Shape rectangleShape;
        long jM5212getUnspecified0d7_KjU2;
        PaddingValues noPadding;
        int i17;
        long j3;
        FocusRequester focusRequester;
        final MutableInteractionSource mutableInteractionSource3;
        Composer composer2;
        final boolean z7;
        final boolean z8;
        final Indication indication3;
        final long j4;
        final Modifier modifier3;
        final PaddingValues paddingValues2;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(onSelected, "onSelected");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1904512462);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(key) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                z4 = z;
                i4 |= composerStartRestartGroup.changed(z4) ? 32 : 16;
            }
            if ((i3 & 4) == 0) {
                i4 |= 384;
            } else if ((i & 384) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(onSelected) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    modifier2 = modifier;
                    i4 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        z5 = z2;
                        i4 |= composerStartRestartGroup.changed(z5) ? 16384 : 8192;
                    }
                    i7 = i3 & 32;
                    if (i7 == 0) {
                        i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i4 |= composerStartRestartGroup.changed(z3) ? 131072 : 65536;
                    }
                    if ((i & 1572864) != 0) {
                        indication2 = indication;
                        i4 |= ((i3 & 64) == 0 && composerStartRestartGroup.changed(indication2)) ? 1048576 : 524288;
                    } else {
                        indication2 = indication;
                    }
                    i8 = i3 & 128;
                    if (i8 == 0) {
                        i4 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i4 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 8388608 : 4194304;
                    }
                    i9 = i3 & 256;
                    if (i9 == 0) {
                        i4 |= 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i10 = i9;
                            i4 |= composerStartRestartGroup.changed(shape) ? 67108864 : 33554432;
                        }
                        i11 = i3 & 512;
                        if (i11 == 0) {
                            if ((i & C.ENCODING_PCM_32BIT) == 0) {
                                i12 = i4 | (composerStartRestartGroup.changed(j) ? 536870912 : 268435456);
                            }
                            i13 = i3 & 1024;
                            if (i13 == 0) {
                                i14 = i2 | 6;
                                jM5212getUnspecified0d7_KjU = j2;
                            } else {
                                jM5212getUnspecified0d7_KjU = j2;
                                if ((i2 & 6) == 0) {
                                    i14 = i2 | (composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 4 : 2);
                                } else {
                                    i14 = i2;
                                }
                            }
                            i15 = i3 & 2048;
                            if (i15 == 0) {
                                i14 |= 48;
                                i16 = i15;
                            } else if ((i2 & 48) == 0) {
                                i16 = i15;
                                i14 |= composerStartRestartGroup.changed(paddingValues) ? 32 : 16;
                            } else {
                                i16 = i15;
                            }
                            int i18 = i14;
                            if ((i3 & 4096) == 0) {
                                i18 |= 384;
                            } else if ((i2 & 384) == 0) {
                                i18 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
                            }
                            if ((i12 & 306783379) == 306783378 || (i18 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.startDefaults();
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    companion = i5 == 0 ? Modifier.INSTANCE : modifier2;
                                    if (i6 != 0) {
                                        z5 = true;
                                    }
                                    z6 = i7 == 0 ? true : z3;
                                    if ((i3 & 64) != 0) {
                                        ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                        Object objConsume = composerStartRestartGroup.consume(localIndication);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        i12 &= -3670017;
                                        indication2 = (Indication) objConsume;
                                    }
                                    mutableInteractionSource2 = i8 == 0 ? null : mutableInteractionSource;
                                    rectangleShape = i10 == 0 ? RectangleShapeKt.getRectangleShape() : shape;
                                    jM5212getUnspecified0d7_KjU2 = i11 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j;
                                    if (i13 != 0) {
                                        jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                                    }
                                    noPadding = i16 == 0 ? UtilsKt.getNoPadding() : paddingValues;
                                    i17 = i12;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 64) != 0) {
                                        i12 &= -3670017;
                                    }
                                    mutableInteractionSource2 = mutableInteractionSource;
                                    rectangleShape = shape;
                                    jM5212getUnspecified0d7_KjU2 = j;
                                    noPadding = paddingValues;
                                    companion = modifier2;
                                    i17 = i12;
                                    z6 = z3;
                                }
                                composerStartRestartGroup.endDefaults();
                                MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                                if (ComposerKt.isTraceInProgress()) {
                                    j3 = jM5212getUnspecified0d7_KjU;
                                } else {
                                    j3 = jM5212getUnspecified0d7_KjU;
                                    ComposerKt.traceEventStart(-1904512462, i17, i18, "com.composeunstyled.Tab (TabGroup.kt:203)");
                                }
                                ProvidableCompositionLocal<TabsRegistry> providableCompositionLocal = LocalTabsRegistry;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                final TabsRegistry tabsRegistry = (TabsRegistry) objConsume2;
                                focusRequester = tabsRegistry.getTabFocusRequesters().get(key);
                                if (focusRequester != null) {
                                    throw new IllegalStateException(("Tried to setup a Tab with key = " + key + " but was not found in the tab keys. Make sure you provide the key").toString());
                                }
                                final String activatedTab = tabsRegistry.getActivatedTab();
                                Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(companion, focusRequester);
                                composerStartRestartGroup.startReplaceGroup(-1633490746);
                                boolean zChanged = composerStartRestartGroup.changed(tabsRegistry) | composerStartRestartGroup.changed(activatedTab);
                                Modifier modifier4 = companion;
                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return TabGroupKt.Tab_R3CKDEk$lambda$18$lambda$17(tabsRegistry, activatedTab, (FocusProperties) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                Modifier modifierFocusProperties = FocusPropertiesKt.focusProperties(modifierFocusRequester, (Function1) objRememberedValue);
                                composerStartRestartGroup.startReplaceGroup(-1224400529);
                                boolean zChanged2 = ((i17 & 896) == 256) | composerStartRestartGroup.changed(tabsRegistry) | ((i17 & 14) == 4) | ((458752 & i17) == 131072);
                                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function1() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return TabGroupKt.Tab_R3CKDEk$lambda$20$lambda$19(tabsRegistry, key, z6, onSelected, (FocusState) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                Modifier modifierPadding = PaddingKt.padding(SelectableKt.m1495selectableO2vRcR0(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(FocusChangedModifierKt.onFocusChanged(modifierFocusProperties, (Function1) objRememberedValue2), rectangleShape), jM5212getUnspecified0d7_KjU2, null, 2, null), z4, mutableInteractionSource4, indication2, z5, Role.m7093boximpl(Role.INSTANCE.m7107getTabo7Vup1c()), onSelected), noPadding);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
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
                                CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j3)), ComposableLambdaKt.rememberComposableLambda(980475768, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.TabGroupKt$Tab$3$1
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
                                            ComposerKt.traceEventStart(980475768, i19, -1, "com.composeunstyled.Tab.<anonymous>.<anonymous> (TabGroup.kt:236)");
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
                                mutableInteractionSource3 = mutableInteractionSource4;
                                composer2 = composerStartRestartGroup;
                                z7 = z6;
                                z8 = z5;
                                indication3 = indication2;
                                j4 = jM5212getUnspecified0d7_KjU2;
                                modifier3 = modifier4;
                                paddingValues2 = noPadding;
                                j5 = j3;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                rectangleShape = shape;
                                composer2 = composerStartRestartGroup;
                                modifier3 = modifier2;
                                z8 = z5;
                                z7 = z3;
                                j4 = j;
                                j5 = jM5212getUnspecified0d7_KjU;
                                indication3 = indication2;
                                mutableInteractionSource3 = mutableInteractionSource;
                                paddingValues2 = paddingValues;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return TabGroupKt.Tab_R3CKDEk$lambda$22(key, z, onSelected, modifier3, z8, z7, indication3, mutableInteractionSource3, rectangleShape, j4, j5, paddingValues2, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i4 |= C.ENCODING_PCM_32BIT;
                        i12 = i4;
                        i13 = i3 & 1024;
                        if (i13 == 0) {
                        }
                        i15 = i3 & 2048;
                        if (i15 == 0) {
                        }
                        int i182 = i14;
                        if ((i3 & 4096) == 0) {
                        }
                        if ((i12 & 306783379) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i5 == 0) {
                                }
                                if (i6 != 0) {
                                }
                                if (i7 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                }
                                if (i8 == 0) {
                                }
                                if (i10 == 0) {
                                }
                                if (i11 == 0) {
                                }
                                if (i13 != 0) {
                                }
                                if (i16 == 0) {
                                }
                                i17 = i12;
                                composerStartRestartGroup.endDefaults();
                                MutableInteractionSource mutableInteractionSource42 = mutableInteractionSource2;
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                ProvidableCompositionLocal<TabsRegistry> providableCompositionLocal2 = LocalTabsRegistry;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume22 = composerStartRestartGroup.consume(providableCompositionLocal2);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                final TabsRegistry tabsRegistry2 = (TabsRegistry) objConsume22;
                                focusRequester = tabsRegistry2.getTabFocusRequesters().get(key);
                                if (focusRequester != null) {
                                }
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i10 = i9;
                    i11 = i3 & 512;
                    if (i11 == 0) {
                    }
                    i12 = i4;
                    i13 = i3 & 1024;
                    if (i13 == 0) {
                    }
                    i15 = i3 & 2048;
                    if (i15 == 0) {
                    }
                    int i1822 = i14;
                    if ((i3 & 4096) == 0) {
                    }
                    if ((i12 & 306783379) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                z5 = z2;
                i7 = i3 & 32;
                if (i7 == 0) {
                }
                if ((i & 1572864) != 0) {
                }
                i8 = i3 & 128;
                if (i8 == 0) {
                }
                i9 = i3 & 256;
                if (i9 == 0) {
                }
                i10 = i9;
                i11 = i3 & 512;
                if (i11 == 0) {
                }
                i12 = i4;
                i13 = i3 & 1024;
                if (i13 == 0) {
                }
                i15 = i3 & 2048;
                if (i15 == 0) {
                }
                int i18222 = i14;
                if ((i3 & 4096) == 0) {
                }
                if ((i12 & 306783379) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            modifier2 = modifier;
            i6 = i3 & 16;
            if (i6 != 0) {
            }
            z5 = z2;
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            if ((i & 1572864) != 0) {
            }
            i8 = i3 & 128;
            if (i8 == 0) {
            }
            i9 = i3 & 256;
            if (i9 == 0) {
            }
            i10 = i9;
            i11 = i3 & 512;
            if (i11 == 0) {
            }
            i12 = i4;
            i13 = i3 & 1024;
            if (i13 == 0) {
            }
            i15 = i3 & 2048;
            if (i15 == 0) {
            }
            int i182222 = i14;
            if ((i3 & 4096) == 0) {
            }
            if ((i12 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        z4 = z;
        if ((i3 & 4) == 0) {
        }
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        modifier2 = modifier;
        i6 = i3 & 16;
        if (i6 != 0) {
        }
        z5 = z2;
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        if ((i & 1572864) != 0) {
        }
        i8 = i3 & 128;
        if (i8 == 0) {
        }
        i9 = i3 & 256;
        if (i9 == 0) {
        }
        i10 = i9;
        i11 = i3 & 512;
        if (i11 == 0) {
        }
        i12 = i4;
        i13 = i3 & 1024;
        if (i13 == 0) {
        }
        i15 = i3 & 2048;
        if (i15 == 0) {
        }
        int i1822222 = i14;
        if ((i3 & 4096) == 0) {
        }
        if ((i12 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tab_R3CKDEk$lambda$18$lambda$17(TabsRegistry tabsRegistry, String str, FocusProperties focusProperties) {
        Intrinsics.checkNotNullParameter(focusProperties, "$this$focusProperties");
        FocusRequester focusRequester = tabsRegistry.getPanelsFocusRequesters().get(str);
        if (focusRequester == null) {
            focusRequester = FocusRequester.INSTANCE.getDefault();
        }
        focusProperties.setNext(focusRequester);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Tab_R3CKDEk$lambda$20$lambda$19(TabsRegistry tabsRegistry, String str, boolean z, Function0 function0, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isFocused()) {
            tabsRegistry.setFocusedTab(str);
            if (z) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* JADX INFO: renamed from: TabPanel-X-z6DiA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9906TabPanelXz6DiA(final String key, Modifier modifier, Shape shape, long j, long j2, PaddingValues paddingValues, Alignment alignment, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Shape shape2;
        int i5;
        long j3;
        int i6;
        PaddingValues paddingValues2;
        int i7;
        Modifier.Companion companion;
        Shape rectangleShape;
        long jM5212getUnspecified0d7_KjU;
        long jM5186unboximpl;
        final PaddingValues noPadding;
        final Alignment topStart;
        long j4;
        TabsRegistry tabsRegistry;
        Modifier modifier3;
        Shape shape3;
        final long j5;
        final Shape shape4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1764662021);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(key) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    shape2 = shape;
                    i3 |= composerStartRestartGroup.changed(shape2) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                    j3 = j;
                } else {
                    j3 = j;
                    if ((i & 3072) == 0) {
                        i3 |= composerStartRestartGroup.changed(j3) ? 2048 : 1024;
                    }
                }
                if ((i & 24576) == 0) {
                    i3 |= ((i2 & 16) == 0 && composerStartRestartGroup.changed(j2)) ? 16384 : 8192;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    paddingValues2 = paddingValues;
                } else {
                    paddingValues2 = paddingValues;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i3 |= composerStartRestartGroup.changed(paddingValues2) ? 131072 : 65536;
                    }
                }
                i7 = i2 & 64;
                if (i7 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    i3 |= composerStartRestartGroup.changed(alignment) ? 1048576 : 524288;
                }
                if ((i2 & 128) != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    i3 |= composerStartRestartGroup.changedInstance(content) ? 8388608 : 4194304;
                }
                if ((4793491 & i3) != 4793490 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        companion = i8 == 0 ? Modifier.INSTANCE : modifier2;
                        rectangleShape = i4 == 0 ? RectangleShapeKt.getRectangleShape() : shape2;
                        jM5212getUnspecified0d7_KjU = i5 == 0 ? Color.INSTANCE.m5212getUnspecified0d7_KjU() : j3;
                        if ((i2 & 16) == 0) {
                            ProvidableCompositionLocal<Color> localContentColor = UtilsKt.getLocalContentColor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = composerStartRestartGroup.consume(localContentColor);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM5186unboximpl = ((Color) objConsume).m5186unboximpl();
                            i3 &= -57345;
                        } else {
                            jM5186unboximpl = j2;
                        }
                        noPadding = i6 == 0 ? UtilsKt.getNoPadding() : paddingValues2;
                        if (i7 == 0) {
                            topStart = Alignment.INSTANCE.getTopStart();
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            j4 = jM5212getUnspecified0d7_KjU;
                            ComposerKt.traceEventStart(1764662021, i3, -1, "com.composeunstyled.TabPanel (TabGroup.kt:251)");
                        } else {
                            j4 = jM5212getUnspecified0d7_KjU;
                        }
                        ProvidableCompositionLocal<TabsRegistry> providableCompositionLocal = LocalTabsRegistry;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        tabsRegistry = (TabsRegistry) objConsume2;
                        if (Intrinsics.areEqual(tabsRegistry.getActivatedTab(), key)) {
                            FocusRequester focusRequester = tabsRegistry.getPanelsFocusRequesters().get(key);
                            if (focusRequester == null) {
                                throw new IllegalStateException(("Tried to activate TabPanel with key = " + key + ". Did you forget to pass the key in the list of tabs in your TabGroup?").toString());
                            }
                            Modifier modifierFocusGroup = FocusableKt.focusGroup(FocusRequesterModifierKt.focusRequester(PaddingKt.padding(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(companion, rectangleShape), j4, null, 2, null), noPadding), focusRequester));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(topStart, false);
                            modifier3 = companion;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFocusGroup);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            shape3 = rectangleShape;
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
                            final BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(jM5186unboximpl)), ComposableLambdaKt.rememberComposableLambda(665587652, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.TabGroupKt$TabPanel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                    invoke(composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i9) {
                                    if ((i9 & 3) == 2 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(665587652, i9, -1, "com.composeunstyled.TabPanel.<anonymous>.<anonymous> (TabGroup.kt:268)");
                                    }
                                    content.invoke(boxScopeInstance, composer2, 0);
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
                        } else {
                            modifier3 = companion;
                            shape3 = rectangleShape;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j5 = jM5186unboximpl;
                        modifier2 = modifier3;
                        shape4 = shape3;
                        j3 = j4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        companion = modifier2;
                        rectangleShape = shape2;
                        noPadding = paddingValues2;
                        jM5212getUnspecified0d7_KjU = j3;
                        jM5186unboximpl = j2;
                    }
                    topStart = alignment;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    ProvidableCompositionLocal<TabsRegistry> providableCompositionLocal2 = LocalTabsRegistry;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume22 = composerStartRestartGroup.consume(providableCompositionLocal2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    tabsRegistry = (TabsRegistry) objConsume22;
                    if (Intrinsics.areEqual(tabsRegistry.getActivatedTab(), key)) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    j5 = jM5186unboximpl;
                    modifier2 = modifier3;
                    shape4 = shape3;
                    j3 = j4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    shape4 = shape2;
                    noPadding = paddingValues2;
                    j5 = j2;
                    topStart = alignment;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier2;
                    final long j6 = j3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.TabGroupKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TabGroupKt.TabPanel_X_z6DiA$lambda$24(key, modifier4, shape4, j6, j5, noPadding, topStart, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= 384;
            shape2 = shape;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            if ((i & 24576) == 0) {
            }
            i6 = i2 & 32;
            if (i6 != 0) {
            }
            i7 = i2 & 64;
            if (i7 != 0) {
            }
            if ((i2 & 128) != 0) {
            }
            if ((4793491 & i3) != 4793490) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 == 0) {
                    }
                    if (i4 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    if ((i2 & 16) == 0) {
                    }
                    if (i6 == 0) {
                    }
                    if (i7 == 0) {
                        topStart = alignment;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    ProvidableCompositionLocal<TabsRegistry> providableCompositionLocal22 = LocalTabsRegistry;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume222 = composerStartRestartGroup.consume(providableCompositionLocal22);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    tabsRegistry = (TabsRegistry) objConsume222;
                    if (Intrinsics.areEqual(tabsRegistry.getActivatedTab(), key)) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    j5 = jM5186unboximpl;
                    modifier2 = modifier3;
                    shape4 = shape3;
                    j3 = j4;
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        shape2 = shape;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        if ((i & 24576) == 0) {
        }
        i6 = i2 & 32;
        if (i6 != 0) {
        }
        i7 = i2 & 64;
        if (i7 != 0) {
        }
        if ((i2 & 128) != 0) {
        }
        if ((4793491 & i3) != 4793490) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }
}
