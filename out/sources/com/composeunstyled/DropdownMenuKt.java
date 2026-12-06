package com.composeunstyled;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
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
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupProperties;
import androidx.profileinstaller.ProfileVerifier;
import com.composeunstyled.DropdownPanelAnchor;
import com.google.android.exoplayer2.C;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DropdownMenu.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\u0093\u0001\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a¢\u0006\u0002\b\u0007¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"DropdownMenu", "", "onExpandRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DropdownMenuPanel", "expanded", "", "onDismissRequest", LinkHeader.Parameters.Anchor, "Lcom/composeunstyled/DropdownPanelAnchor;", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "enter", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "DropdownMenuPanel--qGb434", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/composeunstyled/DropdownPanelAnchor;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DropdownMenuKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownMenu$lambda$2(Function0 function0, Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        DropdownMenu(function0, modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownMenuPanel__qGb434$lambda$5(boolean z, Function0 function0, Modifier modifier, DropdownPanelAnchor dropdownPanelAnchor, Shape shape, long j, long j2, PaddingValues paddingValues, EnterTransition enterTransition, ExitTransition exitTransition, Function3 function3, int i, int i2, int i3, Composer composer, int i4) {
        m9877DropdownMenuPanelqGb434(z, function0, modifier, dropdownPanelAnchor, shape, j, j2, paddingValues, enterTransition, exitTransition, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    public static final void DropdownMenu(final Function0<Unit> onExpandRequest, Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(onExpandRequest, "onExpandRequest");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-372051061);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(onExpandRequest) ? 4 : 2) | i;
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
                ComposerKt.traceEventStart(-372051061, i3, -1, "com.composeunstyled.DropdownMenu (DropdownMenu.kt:26)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.DropdownMenuKt$DropdownMenu$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                        return m9878invokeZmokQxo(keyEvent.m6310unboximpl());
                    }

                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    public final Boolean m9878invokeZmokQxo(android.view.KeyEvent event) {
                        boolean z2;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (Key.m6013equalsimpl0(KeyEvent_androidKt.m6321getKeyZmokQxo(event), Key.INSTANCE.m6086getDirectionDownEK5gGoQ())) {
                            if (KeyEventType.m6314equalsimpl0(KeyEvent_androidKt.m6322getTypeZmokQxo(event), KeyEventType.INSTANCE.m6318getKeyDownCS__XNY())) {
                                onExpandRequest.invoke();
                            }
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(modifier, (Function1) objRememberedValue);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnKeyEvent);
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
            content.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 6) & 14));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.DropdownMenuKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DropdownMenuKt.DropdownMenu$lambda$2(onExpandRequest, modifier2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* JADX INFO: renamed from: DropdownMenuPanel--qGb434, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m9877DropdownMenuPanelqGb434(final boolean z, final Function0<Unit> onDismissRequest, Modifier modifier, DropdownPanelAnchor dropdownPanelAnchor, Shape shape, long j, long j2, PaddingValues paddingValues, EnterTransition enterTransition, ExitTransition exitTransition, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        Shape shape2;
        int i7;
        long jM5212getUnspecified0d7_KjU;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        final long jM5186unboximpl;
        EnterTransition appearInstantly;
        ExitTransition disappearInstantly;
        int i13;
        final Shape shape3;
        final PaddingValues paddingValues2;
        Modifier modifier3;
        DropdownPanelAnchor dropdownPanelAnchor2;
        final long j3;
        ExitTransition exitTransition2;
        Modifier modifier4;
        MenuContentPositionProvider menuContentPositionProvider;
        Object objRememberedValue;
        final MutableTransitionState mutableTransitionState;
        Object objRememberedValue2;
        final Modifier modifier5;
        Composer composer2;
        DropdownPanelAnchor dropdownPanelAnchor3;
        final EnterTransition enterTransition2;
        final ExitTransition exitTransition3;
        final EnterTransition enterTransition3;
        final Modifier modifier6;
        final Shape shape4;
        final long j4;
        final long j5;
        final ExitTransition exitTransition4;
        final DropdownPanelAnchor dropdownPanelAnchor4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1907629826);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onDismissRequest) ? 32 : 16;
        }
        int i14 = i3 & 4;
        if (i14 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                i4 |= (i & 4096) == 0 ? composerStartRestartGroup.changed(dropdownPanelAnchor) : composerStartRestartGroup.changedInstance(dropdownPanelAnchor) ? 2048 : 1024;
            }
            i6 = i3 & 16;
            if (i6 == 0) {
                i4 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    shape2 = shape;
                    i4 |= composerStartRestartGroup.changed(shape2) ? 16384 : 8192;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    jM5212getUnspecified0d7_KjU = j;
                } else {
                    jM5212getUnspecified0d7_KjU = j;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i4 |= composerStartRestartGroup.changed(jM5212getUnspecified0d7_KjU) ? 131072 : 65536;
                    }
                }
                if ((i & 1572864) == 0) {
                    i4 |= ((i3 & 64) == 0 && composerStartRestartGroup.changed(j2)) ? 1048576 : 524288;
                }
                i8 = i3 & 128;
                if (i8 != 0) {
                    i4 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    i4 |= composerStartRestartGroup.changed(paddingValues) ? 8388608 : 4194304;
                }
                i9 = i3 & 256;
                if (i9 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    i4 |= composerStartRestartGroup.changed(enterTransition) ? 67108864 : 33554432;
                }
                i10 = i3 & 512;
                if (i10 == 0) {
                    if ((i & C.ENCODING_PCM_32BIT) == 0) {
                        i11 = i10;
                        i4 |= composerStartRestartGroup.changed(exitTransition) ? 536870912 : 268435456;
                    }
                    if ((i3 & 1024) == 0) {
                        i12 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        i12 = i2 | (composerStartRestartGroup.changedInstance(content) ? 4 : 2);
                    } else {
                        i12 = i2;
                    }
                    if ((i4 & 306783379) == 306783378 || (i12 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            Modifier.Companion companion = i14 == 0 ? Modifier.INSTANCE : modifier2;
                            DropdownPanelAnchor.BottomStart bottomStart = i5 == 0 ? DropdownPanelAnchor.BottomStart.INSTANCE : dropdownPanelAnchor;
                            Shape rectangleShape = i6 == 0 ? RectangleShapeKt.getRectangleShape() : shape2;
                            if (i7 != 0) {
                                jM5212getUnspecified0d7_KjU = Color.INSTANCE.m5212getUnspecified0d7_KjU();
                            }
                            if ((i3 & 64) == 0) {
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
                            appearInstantly = i9 == 0 ? UtilsKt.getAppearInstantly() : enterTransition;
                            if (i11 == 0) {
                                i13 = i4;
                                shape3 = rectangleShape;
                                paddingValues2 = noPadding;
                                disappearInstantly = UtilsKt.getDisappearInstantly();
                            } else {
                                disappearInstantly = exitTransition;
                                i13 = i4;
                                shape3 = rectangleShape;
                                paddingValues2 = noPadding;
                            }
                            long j6 = jM5212getUnspecified0d7_KjU;
                            modifier3 = companion;
                            dropdownPanelAnchor2 = bottomStart;
                            j3 = j6;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                            }
                            long j7 = jM5212getUnspecified0d7_KjU;
                            modifier3 = modifier2;
                            j3 = j7;
                            dropdownPanelAnchor2 = dropdownPanelAnchor;
                            paddingValues2 = paddingValues;
                            appearInstantly = enterTransition;
                            disappearInstantly = exitTransition;
                            i13 = i4;
                            shape3 = shape2;
                            jM5186unboximpl = j2;
                        }
                        composerStartRestartGroup.endDefaults();
                        exitTransition2 = disappearInstantly;
                        if (ComposerKt.isTraceInProgress()) {
                            modifier4 = modifier3;
                        } else {
                            modifier4 = modifier3;
                            ComposerKt.traceEventStart(-1907629826, i13, i12, "com.composeunstyled.DropdownMenuPanel (DropdownMenu.kt:66)");
                        }
                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume2 = composerStartRestartGroup.consume(localDensity);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        menuContentPositionProvider = new MenuContentPositionProvider((Density) objConsume2, dropdownPanelAnchor2);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new MutableTransitionState(Boolean.valueOf(z));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableTransitionState = (MutableTransitionState) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        mutableTransitionState.setTargetState$animation_core(Boolean.valueOf(z));
                        if (((Boolean) mutableTransitionState.getCurrentState()).booleanValue() && !((Boolean) mutableTransitionState.getTargetState()).booleanValue() && mutableTransitionState.isIdle()) {
                            exitTransition3 = exitTransition2;
                            modifier5 = modifier4;
                            composer2 = composerStartRestartGroup;
                            dropdownPanelAnchor3 = dropdownPanelAnchor2;
                            enterTransition2 = appearInstantly;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new FocusRequester();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
                            composerStartRestartGroup.endReplaceGroup();
                            modifier5 = modifier4;
                            composer2 = composerStartRestartGroup;
                            dropdownPanelAnchor3 = dropdownPanelAnchor2;
                            enterTransition2 = appearInstantly;
                            exitTransition3 = exitTransition2;
                            AndroidPopup_androidKt.Popup(menuContentPositionProvider, onDismissRequest, new PopupProperties(true, true, true, false, 8, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1372539255, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.DropdownMenuKt$DropdownMenuPanel$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1372539255, i15, -1, "com.composeunstyled.DropdownMenuPanel.<anonymous> (DropdownMenu.kt:81)");
                                    }
                                    ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                                    ComposerKt.sourceInformationMarkerStart(composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume3 = composer3.consume(localFocusManager);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    final FocusManager focusManager = (FocusManager) objConsume3;
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    composer3.startReplaceGroup(-1633490746);
                                    boolean zChangedInstance = composer3.changedInstance(focusManager) | composer3.changed(onDismissRequest);
                                    final Function0<Unit> function0 = onDismissRequest;
                                    Object objRememberedValue3 = composer3.rememberedValue();
                                    if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.DropdownMenuKt$DropdownMenuPanel$1$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                                return m9879invokeZmokQxo(keyEvent.m6310unboximpl());
                                            }

                                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                            public final Boolean m9879invokeZmokQxo(android.view.KeyEvent event) {
                                                Intrinsics.checkNotNullParameter(event, "event");
                                                long jM6321getKeyZmokQxo = KeyEvent_androidKt.m6321getKeyZmokQxo(event);
                                                boolean z2 = true;
                                                if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6086getDirectionDownEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4819getNextdhqQ8s());
                                                    }
                                                } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6091getDirectionUpEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4820getPreviousdhqQ8s());
                                                    }
                                                } else if (!Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6102getEscapeEK5gGoQ())) {
                                                    z2 = false;
                                                } else if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    function0.invoke();
                                                }
                                                return Boolean.valueOf(z2);
                                            }
                                        };
                                        composer3.updateRememberedValue(objRememberedValue3);
                                    }
                                    composer3.endReplaceGroup();
                                    Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(companion2, (Function1) objRememberedValue3);
                                    MutableTransitionState<Boolean> mutableTransitionState2 = mutableTransitionState;
                                    EnterTransition enterTransition4 = enterTransition2;
                                    ExitTransition exitTransition5 = exitTransition3;
                                    final Modifier modifier7 = modifier5;
                                    final FocusRequester focusRequester2 = focusRequester;
                                    final Shape shape5 = shape3;
                                    final long j8 = j3;
                                    final PaddingValues paddingValues3 = paddingValues2;
                                    final MutableTransitionState<Boolean> mutableTransitionState3 = mutableTransitionState;
                                    final long j9 = jM5186unboximpl;
                                    final Function3<ColumnScope, Composer, Integer, Unit> function3 = content;
                                    AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState2, modifierOnKeyEvent, enterTransition4, exitTransition5, (String) null, ComposableLambdaKt.rememberComposableLambda(1329129375, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.composeunstyled.DropdownMenuKt$DropdownMenuPanel$1.2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer4, Integer num) {
                                            invoke(animatedVisibilityScope, composer4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer4, int i16) {
                                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1329129375, i16, -1, "com.composeunstyled.DropdownMenuPanel.<anonymous>.<anonymous> (DropdownMenu.kt:114)");
                                            }
                                            Modifier modifierPadding = PaddingKt.padding(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(FocusRequesterModifierKt.focusRequester(modifier7, focusRequester2), shape5), j8, null, 2, null), paddingValues3);
                                            MutableTransitionState<Boolean> mutableTransitionState4 = mutableTransitionState3;
                                            long j10 = j9;
                                            FocusRequester focusRequester3 = focusRequester2;
                                            final Function3<ColumnScope, Composer, Integer, Unit> function32 = function3;
                                            ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
                                            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierPadding);
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                            if (!(composer4.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer4.startReusableNode();
                                            if (composer4.getInserting()) {
                                                composer4.createNode(constructor);
                                            } else {
                                                composer4.useNode();
                                            }
                                            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer4);
                                            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                            ComposerKt.sourceInformationMarkerStart(composer4, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                                            final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            composer4.startReplaceGroup(93162377);
                                            if (mutableTransitionState4.getCurrentState().booleanValue()) {
                                                Unit unit = Unit.INSTANCE;
                                                composer4.startReplaceGroup(5004770);
                                                DropdownMenuKt$DropdownMenuPanel$1$2$1$1$1 dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue = composer4.rememberedValue();
                                                if (dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                                    dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue = new DropdownMenuKt$DropdownMenuPanel$1$2$1$1$1(focusRequester3, null);
                                                    composer4.updateRememberedValue(dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue);
                                                }
                                                composer4.endReplaceGroup();
                                                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue, composer4, 6);
                                            }
                                            composer4.endReplaceGroup();
                                            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j10)), ComposableLambdaKt.rememberComposableLambda(-921634519, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.DropdownMenuKt$DropdownMenuPanel$1$2$1$2
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                                    invoke(composer5, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer5, int i17) {
                                                    if ((i17 & 3) == 2 && composer5.getSkipping()) {
                                                        composer5.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-921634519, i17, -1, "com.composeunstyled.DropdownMenuPanel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DropdownMenu.kt:128)");
                                                    }
                                                    function32.invoke(columnScopeInstance, composer5, 0);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }, composer4, 54), composer4, ProvidedValue.$stable | 48);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            composer4.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, MutableTransitionState.$stable | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, (i13 & 112) | 3456, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        long j8 = jM5186unboximpl;
                        enterTransition3 = enterTransition2;
                        modifier6 = modifier5;
                        shape4 = shape3;
                        j4 = j3;
                        j5 = j8;
                        exitTransition4 = exitTransition3;
                        dropdownPanelAnchor4 = dropdownPanelAnchor3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        dropdownPanelAnchor4 = dropdownPanelAnchor;
                        paddingValues2 = paddingValues;
                        enterTransition3 = enterTransition;
                        composer2 = composerStartRestartGroup;
                        j4 = jM5212getUnspecified0d7_KjU;
                        modifier6 = modifier2;
                        shape4 = shape2;
                        j5 = j2;
                        exitTransition4 = exitTransition;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.composeunstyled.DropdownMenuKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DropdownMenuKt.DropdownMenuPanel__qGb434$lambda$5(z, onDismissRequest, modifier6, dropdownPanelAnchor4, shape4, j4, j5, paddingValues2, enterTransition3, exitTransition4, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i4 |= C.ENCODING_PCM_32BIT;
                i11 = i10;
                if ((i3 & 1024) == 0) {
                }
                if ((i4 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i14 == 0) {
                        }
                        if (i5 == 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i7 != 0) {
                        }
                        if ((i3 & 64) == 0) {
                        }
                        if (i8 == 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i11 == 0) {
                        }
                        long j62 = jM5212getUnspecified0d7_KjU;
                        modifier3 = companion;
                        dropdownPanelAnchor2 = bottomStart;
                        j3 = j62;
                        composerStartRestartGroup.endDefaults();
                        exitTransition2 = disappearInstantly;
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume22 = composerStartRestartGroup.consume(localDensity2);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        menuContentPositionProvider = new MenuContentPositionProvider((Density) objConsume22, dropdownPanelAnchor2);
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        mutableTransitionState = (MutableTransitionState) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        mutableTransitionState.setTargetState$animation_core(Boolean.valueOf(z));
                        if (((Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            }
                            final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue2;
                            composerStartRestartGroup.endReplaceGroup();
                            modifier5 = modifier4;
                            composer2 = composerStartRestartGroup;
                            dropdownPanelAnchor3 = dropdownPanelAnchor2;
                            enterTransition2 = appearInstantly;
                            exitTransition3 = exitTransition2;
                            AndroidPopup_androidKt.Popup(menuContentPositionProvider, onDismissRequest, new PopupProperties(true, true, true, false, 8, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1372539255, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.DropdownMenuKt$DropdownMenuPanel$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1372539255, i15, -1, "com.composeunstyled.DropdownMenuPanel.<anonymous> (DropdownMenu.kt:81)");
                                    }
                                    ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                                    ComposerKt.sourceInformationMarkerStart(composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume3 = composer3.consume(localFocusManager);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    final FocusManager focusManager = (FocusManager) objConsume3;
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    composer3.startReplaceGroup(-1633490746);
                                    boolean zChangedInstance = composer3.changedInstance(focusManager) | composer3.changed(onDismissRequest);
                                    final Function0<Unit> function0 = onDismissRequest;
                                    Object objRememberedValue3 = composer3.rememberedValue();
                                    if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.composeunstyled.DropdownMenuKt$DropdownMenuPanel$1$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                                return m9879invokeZmokQxo(keyEvent.m6310unboximpl());
                                            }

                                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                            public final Boolean m9879invokeZmokQxo(android.view.KeyEvent event) {
                                                Intrinsics.checkNotNullParameter(event, "event");
                                                long jM6321getKeyZmokQxo = KeyEvent_androidKt.m6321getKeyZmokQxo(event);
                                                boolean z2 = true;
                                                if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6086getDirectionDownEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4819getNextdhqQ8s());
                                                    }
                                                } else if (Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6091getDirectionUpEK5gGoQ())) {
                                                    if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                        focusManager.mo4825moveFocus3ESFkO8(FocusDirection.INSTANCE.m4820getPreviousdhqQ8s());
                                                    }
                                                } else if (!Key.m6013equalsimpl0(jM6321getKeyZmokQxo, Key.INSTANCE.m6102getEscapeEK5gGoQ())) {
                                                    z2 = false;
                                                } else if (UtilsKt.m9925isKeyDownZmokQxo(event)) {
                                                    function0.invoke();
                                                }
                                                return Boolean.valueOf(z2);
                                            }
                                        };
                                        composer3.updateRememberedValue(objRememberedValue3);
                                    }
                                    composer3.endReplaceGroup();
                                    Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(companion2, (Function1) objRememberedValue3);
                                    MutableTransitionState<Boolean> mutableTransitionState2 = mutableTransitionState;
                                    EnterTransition enterTransition4 = enterTransition2;
                                    ExitTransition exitTransition5 = exitTransition3;
                                    final Modifier modifier7 = modifier5;
                                    final FocusRequester focusRequester22 = focusRequester2;
                                    final Shape shape5 = shape3;
                                    final long j82 = j3;
                                    final PaddingValues paddingValues3 = paddingValues2;
                                    final MutableTransitionState<Boolean> mutableTransitionState3 = mutableTransitionState;
                                    final long j9 = jM5186unboximpl;
                                    final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3 = content;
                                    AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState2, modifierOnKeyEvent, enterTransition4, exitTransition5, (String) null, ComposableLambdaKt.rememberComposableLambda(1329129375, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.composeunstyled.DropdownMenuKt$DropdownMenuPanel$1.2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer4, Integer num) {
                                            invoke(animatedVisibilityScope, composer4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer4, int i16) {
                                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1329129375, i16, -1, "com.composeunstyled.DropdownMenuPanel.<anonymous>.<anonymous> (DropdownMenu.kt:114)");
                                            }
                                            Modifier modifierPadding = PaddingKt.padding(BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(FocusRequesterModifierKt.focusRequester(modifier7, focusRequester22), shape5), j82, null, 2, null), paddingValues3);
                                            MutableTransitionState<Boolean> mutableTransitionState4 = mutableTransitionState3;
                                            long j10 = j9;
                                            FocusRequester focusRequester3 = focusRequester22;
                                            final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32 = function3;
                                            ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
                                            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierPadding);
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                            if (!(composer4.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            composer4.startReusableNode();
                                            if (composer4.getInserting()) {
                                                composer4.createNode(constructor);
                                            } else {
                                                composer4.useNode();
                                            }
                                            Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer4);
                                            Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                            ComposerKt.sourceInformationMarkerStart(composer4, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                                            final ColumnScope columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            composer4.startReplaceGroup(93162377);
                                            if (mutableTransitionState4.getCurrentState().booleanValue()) {
                                                Unit unit = Unit.INSTANCE;
                                                composer4.startReplaceGroup(5004770);
                                                DropdownMenuKt$DropdownMenuPanel$1$2$1$1$1 dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue = composer4.rememberedValue();
                                                if (dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                                    dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue = new DropdownMenuKt$DropdownMenuPanel$1$2$1$1$1(focusRequester3, null);
                                                    composer4.updateRememberedValue(dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue);
                                                }
                                                composer4.endReplaceGroup();
                                                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) dropdownMenuKt$DropdownMenuPanel$1$2$1$1$1RememberedValue, composer4, 6);
                                            }
                                            composer4.endReplaceGroup();
                                            CompositionLocalKt.CompositionLocalProvider(UtilsKt.getLocalContentColor().provides(Color.m5166boximpl(j10)), ComposableLambdaKt.rememberComposableLambda(-921634519, true, new Function2<Composer, Integer, Unit>() { // from class: com.composeunstyled.DropdownMenuKt$DropdownMenuPanel$1$2$1$2
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                                    invoke(composer5, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer5, int i17) {
                                                    if ((i17 & 3) == 2 && composer5.getSkipping()) {
                                                        composer5.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-921634519, i17, -1, "com.composeunstyled.DropdownMenuPanel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DropdownMenu.kt:128)");
                                                    }
                                                    function32.invoke(columnScopeInstance, composer5, 0);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }, composer4, 54), composer4, ProvidedValue.$stable | 48);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            composer4.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            ComposerKt.sourceInformationMarkerEnd(composer4);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, MutableTransitionState.$stable | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, (i13 & 112) | 3456, 0);
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            long j82 = jM5186unboximpl;
                            enterTransition3 = enterTransition2;
                            modifier6 = modifier5;
                            shape4 = shape3;
                            j4 = j3;
                            j5 = j82;
                            exitTransition4 = exitTransition3;
                            dropdownPanelAnchor4 = dropdownPanelAnchor3;
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            shape2 = shape;
            i7 = i3 & 32;
            if (i7 != 0) {
            }
            if ((i & 1572864) == 0) {
            }
            i8 = i3 & 128;
            if (i8 != 0) {
            }
            i9 = i3 & 256;
            if (i9 != 0) {
            }
            i10 = i3 & 512;
            if (i10 == 0) {
            }
            i11 = i10;
            if ((i3 & 1024) == 0) {
            }
            if ((i4 & 306783379) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i6 = i3 & 16;
        if (i6 == 0) {
        }
        shape2 = shape;
        i7 = i3 & 32;
        if (i7 != 0) {
        }
        if ((i & 1572864) == 0) {
        }
        i8 = i3 & 128;
        if (i8 != 0) {
        }
        i9 = i3 & 256;
        if (i9 != 0) {
        }
        i10 = i3 & 512;
        if (i10 == 0) {
        }
        i11 = i10;
        if ((i3 & 1024) == 0) {
        }
        if ((i4 & 306783379) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}
