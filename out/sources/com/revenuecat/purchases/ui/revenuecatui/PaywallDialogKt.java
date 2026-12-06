package com.revenuecat.purchases.ui.revenuecatui;

import android.os.Build;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.revenuecat.purchases.CustomerInfo;
import com.revenuecat.purchases.Offering;
import com.revenuecat.purchases.ui.revenuecatui.OfferingSelection;
import com.revenuecat.purchases.ui.revenuecatui.PaywallOptions;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel;
import com.revenuecat.purchases.ui.revenuecatui.extensions.ModifierExtensionsKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.HelperFunctionsKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.WindowHelperKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PaywallDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a3\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\n\u001a#\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001a&\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0002\u001a\r\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u008a\u0084\u0002"}, d2 = {"PaywallDialog", "", "paywallDialogOptions", "Lcom/revenuecat/purchases/ui/revenuecatui/PaywallDialogOptions;", "(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallDialogOptions;Landroidx/compose/runtime/Composer;I)V", "PaywallDialogContent", "offeringSelection", "Lcom/revenuecat/purchases/ui/revenuecatui/OfferingSelection;", "onDismissRequest", "Lkotlin/Function1;", "(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallDialogOptions;Lcom/revenuecat/purchases/ui/revenuecatui/OfferingSelection;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PaywallDialogScaffold", "handleCloseRequest", "Lkotlin/Function0;", "paywallOptions", "Lcom/revenuecat/purchases/ui/revenuecatui/PaywallOptions;", "(Lkotlin/jvm/functions/Function0;Lcom/revenuecat/purchases/ui/revenuecatui/PaywallOptions;Landroidx/compose/runtime/Composer;I)V", "buildPaywallOptions", "dismissRequest", "getDialogMaxHeightPercentage", "", "(Landroidx/compose/runtime/Composer;I)F", "shouldUsePlatformDefaultWidth", "", "(Landroidx/compose/runtime/Composer;I)Z", "revenuecatui_defaultsBc8Release", "shouldDisplayDialog", "currentDialogOffering", "pendingExitOffering", "purchaseCompleted", "preloadedExitOffering", "Lcom/revenuecat/purchases/Offering;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PaywallDialogKt {
    public static final void PaywallDialog(final PaywallDialogOptions paywallDialogOptions, Composer composer, final int i) {
        int i2;
        String str;
        final MutableState mutableState;
        PaywallDialogKt$PaywallDialog$3$1 paywallDialogKt$PaywallDialog$3$1;
        Intrinsics.checkNotNullParameter(paywallDialogOptions, "paywallDialogOptions");
        Composer composerStartRestartGroup = composer.startRestartGroup(1772149319);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaywallDialog)48@2213L46,48@2196L63,57@2509L157,62@2698L53,64@2793L160,64@2757L196,70@2991L134,77@3307L571,77@3248L630,*98@4103L258,95@3942L430:PaywallDialog.kt#ao8ymz");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(paywallDialogOptions) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1772149319, i2, -1, "com.revenuecat.purchases.ui.revenuecatui.PaywallDialog (PaywallDialog.kt:46)");
            }
            final Function1<CustomerInfo, Boolean> shouldDisplayBlock = paywallDialogOptions.getShouldDisplayBlock();
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(751315775);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(shouldDisplayBlock);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (Function0) new Function0<MutableState<Boolean>>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt$PaywallDialog$shouldDisplayDialog$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final MutableState<Boolean> invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(shouldDisplayBlock == null), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.m4621rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(751317571);
            ComposerKt.sourceInformation(composerStartRestartGroup, "50@2343L125,50@2306L162");
            if (shouldDisplayBlock != null) {
                composerStartRestartGroup.startReplaceGroup(751320014);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
                boolean zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(shouldDisplayBlock);
                PaywallDialogKt$PaywallDialog$1$1 paywallDialogKt$PaywallDialog$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || paywallDialogKt$PaywallDialog$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    paywallDialogKt$PaywallDialog$1$1RememberedValue = new PaywallDialogKt$PaywallDialog$1$1(shouldDisplayBlock, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(paywallDialogKt$PaywallDialog$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(paywallDialogOptions, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) paywallDialogKt$PaywallDialog$1$1RememberedValue, composerStartRestartGroup, i2 & 14);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(751325358);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(PaywallDialog$lambda$1(mutableState2) ? paywallDialogOptions.getOfferingSelection$revenuecatui_defaultsBc8Release() : null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(751331302);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(PaywallDialog$lambda$1(mutableState2));
            composerStartRestartGroup.startReplaceGroup(751334449);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
            int i3 = i2 & 14;
            boolean zChanged3 = composerStartRestartGroup.changed(mutableState2) | (i3 == 4);
            PaywallDialogKt$PaywallDialog$2$1 paywallDialogKt$PaywallDialog$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || paywallDialogKt$PaywallDialog$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                paywallDialogKt$PaywallDialog$2$1RememberedValue = new PaywallDialogKt$PaywallDialog$2$1(paywallDialogOptions, mutableState2, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(paywallDialogKt$PaywallDialog$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) paywallDialogKt$PaywallDialog$2$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(751340759);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(mutableState2) | (i3 == 4);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = (Function0) new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt$PaywallDialog$dismissDialog$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        mutableState3.setValue(null);
                        PaywallDialogKt.PaywallDialog$lambda$2(mutableState2, false);
                        Function0<Unit> dismissRequest = paywallDialogOptions.getDismissRequest();
                        if (dismissRequest != null) {
                            dismissRequest.invoke();
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final Function0 function0 = (Function0) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            OfferingSelection offeringSelectionPaywallDialog$lambda$5 = PaywallDialog$lambda$5(mutableState3);
            OfferingSelection offeringSelectionPaywallDialog$lambda$8 = PaywallDialog$lambda$8(mutableState4);
            composerStartRestartGroup.startReplaceGroup(751351308);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(shouldDisplayBlock) | composerStartRestartGroup.changed(function0);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                str = "CC(remember):PaywallDialog.kt#9igjgp";
                mutableState = mutableState4;
                paywallDialogKt$PaywallDialog$3$1 = new PaywallDialogKt$PaywallDialog$3$1(shouldDisplayBlock, function0, mutableState3, mutableState4, null);
                composerStartRestartGroup.updateRememberedValue(paywallDialogKt$PaywallDialog$3$1);
            } else {
                paywallDialogKt$PaywallDialog$3$1 = objRememberedValue5;
                str = "CC(remember):PaywallDialog.kt#9igjgp";
                mutableState = mutableState4;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(offeringSelectionPaywallDialog$lambda$5, offeringSelectionPaywallDialog$lambda$8, (Function2) paywallDialogKt$PaywallDialog$3$1, composerStartRestartGroup, 0);
            OfferingSelection offeringSelectionPaywallDialog$lambda$52 = PaywallDialog$lambda$5(mutableState3);
            if (offeringSelectionPaywallDialog$lambda$52 != null) {
                composerStartRestartGroup.startReplaceGroup(714553554);
                ComposerKt.sourceInformation(composerStartRestartGroup, str);
                boolean zChanged6 = composerStartRestartGroup.changed(function0);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = (Function1) new Function1<OfferingSelection, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt$PaywallDialog$4$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(OfferingSelection offeringSelection) {
                            invoke2(offeringSelection);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(OfferingSelection offeringSelection) {
                            if (offeringSelection == null) {
                                function0.invoke();
                            } else {
                                mutableState.setValue(offeringSelection);
                                mutableState3.setValue(null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                PaywallDialogContent(paywallDialogOptions, offeringSelectionPaywallDialog$lambda$52, (Function1) objRememberedValue6, composerStartRestartGroup, i3);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt.PaywallDialog.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    PaywallDialogKt.PaywallDialog(paywallDialogOptions, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PaywallDialog$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PaywallDialog$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OfferingSelection PaywallDialog$lambda$5(MutableState<OfferingSelection> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OfferingSelection PaywallDialog$lambda$8(MutableState<OfferingSelection> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PaywallDialogContent(final PaywallDialogOptions paywallDialogOptions, final OfferingSelection offeringSelection, final Function1<? super OfferingSelection, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(217055693);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaywallDialogContent)P(2)116@4599L237,124@4858L130,129@5015L47,129@4994L68,136@5228L244,147@5572L68:PaywallDialog.kt#ao8ymz");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(paywallDialogOptions) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(offeringSelection) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(217055693, i2, -1, "com.revenuecat.purchases.ui.revenuecatui.PaywallDialogContent (PaywallDialog.kt:115)");
            }
            composerStartRestartGroup.startReplaceGroup(-926330283);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = buildPaywallOptions(paywallDialogOptions, offeringSelection, new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt$PaywallDialogContent$paywallOptions$1$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            PaywallOptions paywallOptions = (PaywallOptions) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            PaywallViewModel paywallViewModel = InternalPaywallKt.getPaywallViewModel(paywallOptions, paywallDialogOptions.getShouldDisplayBlock(), composerStartRestartGroup, 0, 0);
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-926317161);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(paywallViewModel);
            PaywallDialogKt$PaywallDialogContent$1$1 paywallDialogKt$PaywallDialogContent$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || paywallDialogKt$PaywallDialogContent$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                paywallDialogKt$PaywallDialogContent$1$1RememberedValue = new PaywallDialogKt$PaywallDialogContent$1$1(paywallViewModel, null);
                composerStartRestartGroup.updateRememberedValue(paywallDialogKt$PaywallDialogContent$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) paywallDialogKt$PaywallDialogContent$1$1RememberedValue, composerStartRestartGroup, 6);
            final State<Boolean> purchaseCompleted = paywallViewModel.getPurchaseCompleted();
            final State<Offering> preloadedExitOffering = paywallViewModel.getPreloadedExitOffering();
            composerStartRestartGroup.startReplaceGroup(-926310148);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PaywallDialog.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(purchaseCompleted) | composerStartRestartGroup.changed(preloadedExitOffering) | ((i2 & 896) == 256);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt$PaywallDialogContent$handleCloseRequest$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        OfferingSelection.OfferingType offeringType;
                        if (PaywallDialogKt.PaywallDialogContent$lambda$17(purchaseCompleted) || PaywallDialogKt.PaywallDialogContent$lambda$18(preloadedExitOffering) == null) {
                            offeringType = null;
                        } else {
                            Offering offeringPaywallDialogContent$lambda$18 = PaywallDialogKt.PaywallDialogContent$lambda$18(preloadedExitOffering);
                            Intrinsics.checkNotNull(offeringPaywallDialogContent$lambda$18);
                            offeringType = new OfferingSelection.OfferingType(offeringPaywallDialogContent$lambda$18);
                        }
                        function1.invoke(offeringType);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            PaywallDialogScaffold(function0, PaywallOptions.copy$revenuecatui_defaultsBc8Release$default(paywallOptions, null, false, null, null, null, null, function0, null, null, 447, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt.PaywallDialogContent.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    PaywallDialogKt.PaywallDialogContent(paywallDialogOptions, offeringSelection, function1, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PaywallDialogScaffold(final Function0<Unit> function0, final PaywallOptions paywallOptions, Composer composer, final int i) {
        int i2;
        final float fM7925constructorimpl;
        Composer composerStartRestartGroup = composer.startRestartGroup(692650189);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaywallDialogScaffold)162@6059L40,167@6237L31,170@6387L1297,164@6105L1579:PaywallDialog.kt#ao8ymz");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(paywallOptions) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(692650189, i2, -1, "com.revenuecat.purchases.ui.revenuecatui.PaywallDialogScaffold (PaywallDialog.kt:154)");
            }
            composerStartRestartGroup.startReplaceGroup(2017079719);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*156@5886L14,156@5901L17,157@5971L10,157@5982L17");
            if (Build.VERSION.SDK_INT > 34) {
                fM7925constructorimpl = Dp.m7925constructorimpl(WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6), composerStartRestartGroup, 0).getBottom() + WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6), composerStartRestartGroup, 0).getTop());
            } else {
                fM7925constructorimpl = Dp.m7925constructorimpl(0);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, (i2 << 3) & 112, 1);
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, null, shouldUsePlatformDefaultWidth(composerStartRestartGroup, 0), Build.VERSION.SDK_INT <= 34, 7, null), ComposableLambdaKt.rememberComposableLambda(-774125162, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt.PaywallDialogScaffold.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    ComposerKt.sourceInformation(composer2, "C174@6502L30,180@7057L621,171@6397L1281:PaywallDialog.kt#ao8ymz");
                    if ((i3 & 3) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-774125162, i3, -1, "com.revenuecat.purchases.ui.revenuecatui.PaywallDialogScaffold.<anonymous> (PaywallDialog.kt:171)");
                        }
                        Modifier modifierFillMaxHeight = SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), PaywallDialogKt.getDialogMaxHeightPercentage(composer2, 0));
                        long jM5175copywmQWz5c$default = Color.m5175copywmQWz5c$default(Color.INSTANCE.m5202getBlack0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null);
                        final float f = fM7925constructorimpl;
                        final PaywallOptions paywallOptions2 = paywallOptions;
                        ScaffoldKt.m3193ScaffoldTvnljyQ(modifierFillMaxHeight, null, null, null, null, 0, jM5175copywmQWz5c$default, 0L, null, ComposableLambdaKt.rememberComposableLambda(1368884199, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt.PaywallDialogScaffold.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer3, Integer num) {
                                invoke(paddingValues, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(final PaddingValues paddingValues, Composer composer3, int i4) {
                                int i5;
                                float fM7925constructorimpl2;
                                Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                                ComposerKt.sourceInformation(composer3, "C188@7466L26,183@7247L421:PaywallDialog.kt#ao8ymz");
                                if ((i4 & 6) == 0) {
                                    i5 = i4 | (composer3.changed(paddingValues) ? 4 : 2);
                                } else {
                                    i5 = i4;
                                }
                                if ((i5 & 19) != 18 || !composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1368884199, i5, -1, "com.revenuecat.purchases.ui.revenuecatui.PaywallDialogScaffold.<anonymous>.<anonymous> (PaywallDialog.kt:181)");
                                    }
                                    float f2 = 0;
                                    boolean z = Dp.m7930equalsimpl0(paddingValues.getBottom(), Dp.m7925constructorimpl(f2)) && Dp.m7930equalsimpl0(paddingValues.getTop(), Dp.m7925constructorimpl(f2));
                                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    boolean z2 = Build.VERSION.SDK_INT <= 34;
                                    composer3.startReplaceGroup(196450783);
                                    ComposerKt.sourceInformation(composer3, "CC(remember):PaywallDialog.kt#9igjgp");
                                    boolean z3 = (i5 & 14) == 4;
                                    Object objRememberedValue = composer3.rememberedValue();
                                    if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = (Function1) new Function1<Modifier, Modifier>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt$PaywallDialogScaffold$1$1$1$1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Modifier invoke(Modifier conditional) {
                                                Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
                                                return PaddingKt.padding(conditional, paddingValues);
                                            }
                                        };
                                        composer3.updateRememberedValue(objRememberedValue);
                                    }
                                    composer3.endReplaceGroup();
                                    Modifier modifierConditional = ModifierExtensionsKt.conditional(modifierFillMaxSize$default, z2, (Function1) objRememberedValue);
                                    if (z) {
                                        fM7925constructorimpl2 = f;
                                    } else {
                                        fM7925constructorimpl2 = Dp.m7925constructorimpl(f2);
                                    }
                                    Modifier modifierM1172paddingqDBjuR0$default = PaddingKt.m1172paddingqDBjuR0$default(modifierConditional, 0.0f, 0.0f, 0.0f, fM7925constructorimpl2, 7, null);
                                    PaywallOptions paywallOptions3 = paywallOptions2;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM1172paddingqDBjuR0$default);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer3.startReusableNode();
                                    if (composer3.getInserting()) {
                                        composer3.createNode(constructor);
                                    } else {
                                        composer3.useNode();
                                    }
                                    Composer composerM4495constructorimpl = Updater.m4495constructorimpl(composer3);
                                    Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 1342623336, "C191@7631L23:PaywallDialog.kt#ao8ymz");
                                    PaywallKt.Paywall(paywallOptions3, composer3, 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composer2, 54), composer2, 806879232, 446);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.PaywallDialogKt.PaywallDialogScaffold.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    PaywallDialogKt.PaywallDialogScaffold(function0, paywallOptions, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    private static final PaywallOptions buildPaywallOptions(PaywallDialogOptions paywallDialogOptions, OfferingSelection offeringSelection, Function0<Unit> function0) {
        return new PaywallOptions.Builder(function0).setOfferingSelection$revenuecatui_defaultsBc8Release(offeringSelection).setShouldDisplayDismissButton(paywallDialogOptions.getShouldDisplayDismissButton()).setFontProvider(paywallDialogOptions.getFontProvider()).setListener(paywallDialogOptions.getListener()).setPurchaseLogic(paywallDialogOptions.getPurchaseLogic()).setCustomVariables(paywallDialogOptions.getCustomVariables()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float getDialogMaxHeightPercentage(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1571840626, "C(getDialogMaxHeightPercentage)215@8419L19,218@8538L21:PaywallDialog.kt#ao8ymz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1571840626, i, -1, "com.revenuecat.purchases.ui.revenuecatui.getDialogMaxHeightPercentage (PaywallDialog.kt:214)");
        }
        if (HelperFunctionsKt.windowAspectRatio(composer, 0) < 1.25f) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            return 1.0f;
        }
        float f = WindowHelperKt.hasCompactDimension(composer, 0) ? 1.0f : 0.85f;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return f;
    }

    private static final boolean shouldUsePlatformDefaultWidth(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 2082657643, "C(shouldUsePlatformDefaultWidth)224@8718L21:PaywallDialog.kt#ao8ymz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2082657643, i, -1, "com.revenuecat.purchases.ui.revenuecatui.shouldUsePlatformDefaultWidth (PaywallDialog.kt:223)");
        }
        boolean z = !WindowHelperKt.hasCompactDimension(composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PaywallDialogContent$lambda$17(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Offering PaywallDialogContent$lambda$18(State<Offering> state) {
        return state.getValue();
    }
}
