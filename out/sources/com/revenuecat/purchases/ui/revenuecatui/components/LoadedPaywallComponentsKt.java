package com.revenuecat.purchases.ui.revenuecatui.components;

import android.content.res.Configuration;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import com.facebook.react.uimanager.ViewProps;
import com.revenuecat.purchases.Offering;
import com.revenuecat.purchases.paywalls.components.CountdownComponent;
import com.revenuecat.purchases.paywalls.components.PaywallComponent;
import com.revenuecat.purchases.paywalls.components.StackComponent;
import com.revenuecat.purchases.paywalls.components.StickyFooterComponent;
import com.revenuecat.purchases.paywalls.components.TextComponent;
import com.revenuecat.purchases.paywalls.components.common.Background;
import com.revenuecat.purchases.paywalls.components.common.ComponentsConfig;
import com.revenuecat.purchases.paywalls.components.common.ExitOffers;
import com.revenuecat.purchases.paywalls.components.common.LocaleId;
import com.revenuecat.purchases.paywalls.components.common.LocalizationData;
import com.revenuecat.purchases.paywalls.components.common.LocalizationKey;
import com.revenuecat.purchases.paywalls.components.common.PaywallComponentsConfig;
import com.revenuecat.purchases.paywalls.components.common.PaywallComponentsData;
import com.revenuecat.purchases.paywalls.components.common.ProductChangeConfig;
import com.revenuecat.purchases.paywalls.components.properties.Badge;
import com.revenuecat.purchases.paywalls.components.properties.Border;
import com.revenuecat.purchases.paywalls.components.properties.ColorInfo;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses;
import com.revenuecat.purchases.paywalls.components.properties.Dimension;
import com.revenuecat.purchases.paywalls.components.properties.FlexDistribution;
import com.revenuecat.purchases.paywalls.components.properties.FontWeight;
import com.revenuecat.purchases.paywalls.components.properties.HorizontalAlignment;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Shadow;
import com.revenuecat.purchases.paywalls.components.properties.Shape;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.SizeConstraint;
import com.revenuecat.purchases.paywalls.components.properties.TwoDimensionalAlignment;
import com.revenuecat.purchases.ui.revenuecatui.components.PaywallAction;
import com.revenuecat.purchases.ui.revenuecatui.components.modifier.BackgroundKt;
import com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyle;
import com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyleKt;
import com.revenuecat.purchases.ui.revenuecatui.components.properties.BackgroundStyles;
import com.revenuecat.purchases.ui.revenuecatui.components.properties.BorderStyles;
import com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyle;
import com.revenuecat.purchases.ui.revenuecatui.components.properties.ColorStyles;
import com.revenuecat.purchases.ui.revenuecatui.components.style.ButtonComponentStyle;
import com.revenuecat.purchases.ui.revenuecatui.components.style.ComponentStyle;
import com.revenuecat.purchases.ui.revenuecatui.components.style.TextComponentStyle;
import com.revenuecat.purchases.ui.revenuecatui.composables.SimpleBottomSheetScaffoldKt;
import com.revenuecat.purchases.ui.revenuecatui.composables.SimpleSheetState;
import com.revenuecat.purchases.ui.revenuecatui.data.MockPurchasesType;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallState;
import com.revenuecat.purchases.ui.revenuecatui.data.testdata.TestData;
import com.revenuecat.purchases.ui.revenuecatui.extensions.ModifierExtensionsKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.OfferingToStateMapperKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallValidationResult;
import com.revenuecat.purchases.ui.revenuecatui.helpers.Result;
import io.bidmachine.displays.NativePlacementBuilder;
import io.ktor.http.ContentDisposition;
import java.net.URL;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadedPaywallComponents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0011\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0012\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u000f\u001aB\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\"\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0082@¢\u0006\u0002\u0010\u0017\u001a\u0014\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002\u001a\r\u0010\u001c\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u001d\u001aE\u0010\u001e\u001a\u00020\u0003*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0002¢\u0006\u0002\u0010\"\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"MILLIS_2025_01_25", "", "LoadedPaywallComponents", "", "state", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components;", "clickHandler", "Lkotlin/Function2;", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External;", "Lkotlin/coroutines/Continuation;", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "LoadedPaywallComponents_BottomSheet_FitSize_Preview", "(Landroidx/compose/runtime/Composer;I)V", "LoadedPaywallComponents_BottomSheet_NullSize_Preview", "LoadedPaywallComponents_Preview", "LoadedPaywallComponents_Preview_Bless", "handleClick", "action", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction;", "externalClickHandler", "(Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction;Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "previewBottomSheet", "Lcom/revenuecat/purchases/ui/revenuecatui/components/style/ButtonComponentStyle$Action$NavigateTo$Destination$Sheet;", ContentDisposition.Parameters.Size, "Lcom/revenuecat/purchases/paywalls/components/properties/Size;", "previewHelloWorldPaywallState", "(Landroidx/compose/runtime/Composer;I)Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components;", "show", "Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;", "sheet", ViewProps.ON_CLICK, "(Lcom/revenuecat/purchases/ui/revenuecatui/composables/SimpleSheetState;Lcom/revenuecat/purchases/ui/revenuecatui/components/style/ButtonComponentStyle$Action$NavigateTo$Destination$Sheet;Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components;Lkotlin/jvm/functions/Function2;)V", "revenuecatui_defaultsBc8Release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final /* synthetic */ class LoadedPaywallComponentsKt {
    private static final long MILLIS_2025_01_25 = 1737763200000L;

    /* JADX WARN: Removed duplicated region for block: B:40:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LoadedPaywallComponents(final PaywallState.Loaded.Components state, final Function2<? super PaywallAction.External, ? super Continuation<? super Unit>, ? extends Object> clickHandler, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean zChangedInstance;
        LoadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1 loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        Composer composerStartRestartGroup = composer.startRestartGroup(1377748719);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoadedPaywallComponents)P(2)71@4417L7,76@4578L41,77@4671L69,81@4864L788,78@4745L907:LoadedPaywallComponents.kt#dnqhhd");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(clickHandler) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i3;
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i5 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1377748719, i4, -1, "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponents (LoadedPaywallComponents.kt:70)");
                }
                ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localConfiguration);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PaywallState.Loaded.Components.update$default(state, ((Configuration) objConsume).getLocales(), null, null, 6, null);
                final ComponentStyle stack = state.getStack();
                final ComponentStyle stickyFooter = state.getStickyFooter();
                final BackgroundStyle backgroundStyleRememberBackgroundStyle = BackgroundStyleKt.rememberBackgroundStyle(state.getBackground(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(174532025);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LoadedPaywallComponents.kt#9igjgp");
                zChangedInstance = ((i4 & 14) == 4) | composerStartRestartGroup.changedInstance(clickHandler);
                loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue = new LoadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1(state, clickHandler, null);
                    composerStartRestartGroup.updateRememberedValue(loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue);
                }
                final Function2 function2 = (Function2) loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                SimpleBottomSheetScaffoldKt.SimpleBottomSheetScaffold(state.getSheet(), BackgroundKt.background$default(modifier4, backgroundStyleRememberBackgroundStyle, (Shape) null, 2, (Object) null), ComposableLambdaKt.rememberComposableLambda(-1179256774, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.LoadedPaywallComponents.1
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

                    public final void invoke(Composer composer2, int i6) {
                        ComposerKt.sourceInformation(composer2, "C82@4936L710,82@4874L772:LoadedPaywallComponents.kt#dnqhhd");
                        if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1179256774, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponents.<anonymous> (LoadedPaywallComponents.kt:82)");
                            }
                            PaywallState.Loaded.Components components = state;
                            BackgroundStyle backgroundStyle = backgroundStyleRememberBackgroundStyle;
                            final ComponentStyle componentStyle = stack;
                            final PaywallState.Loaded.Components components2 = state;
                            final Function2<PaywallAction, Continuation<? super Unit>, Object> function22 = function2;
                            final ComponentStyle componentStyle2 = stickyFooter;
                            WithOptionalBackgroundOverlayKt.WithOptionalBackgroundOverlay(components, backgroundStyle, null, null, ComposableLambdaKt.rememberComposableLambda(1882576877, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.LoadedPaywallComponents.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i7) {
                                    ComposerKt.sourceInformation(composer3, "C83@4950L686:LoadedPaywallComponents.kt#dnqhhd");
                                    if ((i7 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1882576877, i7, -1, "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponents.<anonymous>.<anonymous> (LoadedPaywallComponents.kt:83)");
                                        }
                                        ComponentStyle componentStyle3 = componentStyle;
                                        PaywallState.Loaded.Components components3 = components2;
                                        Function2<PaywallAction, Continuation<? super Unit>, Object> function23 = function22;
                                        ComponentStyle componentStyle4 = componentStyle2;
                                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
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
                                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                        ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart(composer3, -1052882805, "C91@5255L21,84@4975L321:LoadedPaywallComponents.kt#dnqhhd");
                                        ComponentViewKt.ComponentView(componentStyle3, components3, function23, ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composer3, 0, 1), false, null, false, 14, null), composer3, 0, 0);
                                        composer3.startReplaceGroup(1628615184);
                                        ComposerKt.sourceInformation(composer3, "*94@5361L243");
                                        if (componentStyle4 != null) {
                                            ComponentViewKt.ComponentView(componentStyle4, components3, function23, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer3, 3072, 0);
                                        }
                                        composer3.endReplaceGroup();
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
                            }, composer2, 54), composer2, 24576, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.LoadedPaywallComponents.2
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

                    public final void invoke(Composer composer2, int i6) {
                        LoadedPaywallComponentsKt.LoadedPaywallComponents(state, clickHandler, modifier3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
                return;
            }
            return;
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 147) == 146) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            ProvidableCompositionLocal<Configuration> localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localConfiguration2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            PaywallState.Loaded.Components.update$default(state, ((Configuration) objConsume2).getLocales(), null, null, 6, null);
            final ComponentStyle stack2 = state.getStack();
            final ComponentStyle stickyFooter2 = state.getStickyFooter();
            final BackgroundStyle backgroundStyleRememberBackgroundStyle2 = BackgroundStyleKt.rememberBackgroundStyle(state.getBackground(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(174532025);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):LoadedPaywallComponents.kt#9igjgp");
            zChangedInstance = ((i4 & 14) == 4) | composerStartRestartGroup.changedInstance(clickHandler);
            loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue = new LoadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1(state, clickHandler, null);
                composerStartRestartGroup.updateRememberedValue(loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue);
                final Function2<? super PaywallAction, ? super Continuation<? super Unit>, ? extends Object> function22 = (Function2) loadedPaywallComponentsKt$LoadedPaywallComponents$onClick$1$1RememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                SimpleBottomSheetScaffoldKt.SimpleBottomSheetScaffold(state.getSheet(), BackgroundKt.background$default(modifier4, backgroundStyleRememberBackgroundStyle2, (Shape) null, 2, (Object) null), ComposableLambdaKt.rememberComposableLambda(-1179256774, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.LoadedPaywallComponents.1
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

                    public final void invoke(Composer composer2, int i6) {
                        ComposerKt.sourceInformation(composer2, "C82@4936L710,82@4874L772:LoadedPaywallComponents.kt#dnqhhd");
                        if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1179256774, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponents.<anonymous> (LoadedPaywallComponents.kt:82)");
                            }
                            PaywallState.Loaded.Components components = state;
                            BackgroundStyle backgroundStyle = backgroundStyleRememberBackgroundStyle2;
                            final ComponentStyle componentStyle = stack2;
                            final PaywallState.Loaded.Components components2 = state;
                            final Function2<? super PaywallAction, ? super Continuation<? super Unit>, ? extends Object> function222 = function22;
                            final ComponentStyle componentStyle2 = stickyFooter2;
                            WithOptionalBackgroundOverlayKt.WithOptionalBackgroundOverlay(components, backgroundStyle, null, null, ComposableLambdaKt.rememberComposableLambda(1882576877, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.LoadedPaywallComponents.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i7) {
                                    ComposerKt.sourceInformation(composer3, "C83@4950L686:LoadedPaywallComponents.kt#dnqhhd");
                                    if ((i7 & 3) != 2 || !composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1882576877, i7, -1, "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponents.<anonymous>.<anonymous> (LoadedPaywallComponents.kt:83)");
                                        }
                                        ComponentStyle componentStyle3 = componentStyle;
                                        PaywallState.Loaded.Components components3 = components2;
                                        Function2<PaywallAction, Continuation<? super Unit>, Object> function23 = function222;
                                        ComponentStyle componentStyle4 = componentStyle2;
                                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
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
                                        Updater.m4502setimpl(composerM4495constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m4502setimpl(composerM4495constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM4495constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4495constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM4495constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM4495constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m4502setimpl(composerM4495constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                        ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                        ComposerKt.sourceInformationMarkerStart(composer3, -1052882805, "C91@5255L21,84@4975L321:LoadedPaywallComponents.kt#dnqhhd");
                                        ComponentViewKt.ComponentView(componentStyle3, components3, function23, ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composer3, 0, 1), false, null, false, 14, null), composer3, 0, 0);
                                        composer3.startReplaceGroup(1628615184);
                                        ComposerKt.sourceInformation(composer3, "*94@5361L243");
                                        if (componentStyle4 != null) {
                                            ComponentViewKt.ComponentView(componentStyle4, components3, function23, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer3, 3072, 0);
                                        }
                                        composer3.endReplaceGroup();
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
                            }, composer2, 54), composer2, 24576, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 0);
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier4;
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object handleClick(PaywallAction paywallAction, PaywallState.Loaded.Components components, Function2<? super PaywallAction.External, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        if (paywallAction instanceof PaywallAction.External) {
            Object objInvoke = function2.invoke(paywallAction, continuation);
            return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        if ((paywallAction instanceof PaywallAction.Internal) && (((PaywallAction.Internal) paywallAction) instanceof PaywallAction.Internal.NavigateTo)) {
            PaywallAction.Internal.NavigateTo navigateTo = (PaywallAction.Internal.NavigateTo) paywallAction;
            if (navigateTo.getDestination() instanceof PaywallAction.Internal.NavigateTo.Destination.Sheet) {
                show(components.getSheet(), ((PaywallAction.Internal.NavigateTo.Destination.Sheet) navigateTo.getDestination()).getSheet(), components, new C53642(components, function2, null));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$handleClick$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoadedPaywallComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$handleClick$2", f = "LoadedPaywallComponents.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    static final class C53642 extends SuspendLambda implements Function2<PaywallAction, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<PaywallAction.External, Continuation<? super Unit>, Object> $externalClickHandler;
        final /* synthetic */ PaywallState.Loaded.Components $state;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C53642(PaywallState.Loaded.Components components, Function2<? super PaywallAction.External, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C53642> continuation) {
            super(2, continuation);
            this.$state = components;
            this.$externalClickHandler = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C53642 c53642 = new C53642(this.$state, this.$externalClickHandler, continuation);
            c53642.L$0 = obj;
            return c53642;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PaywallAction paywallAction, Continuation<? super Unit> continuation) {
            return ((C53642) create(paywallAction, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (LoadedPaywallComponentsKt.handleClick((PaywallAction) this.L$0, this.$state, this.$externalClickHandler, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private static final void show(final SimpleSheetState simpleSheetState, final ButtonComponentStyle.Action.NavigateTo.Destination.Sheet sheet, final PaywallState.Loaded.Components components, final Function2<? super PaywallAction, ? super Continuation<? super Unit>, ? extends Object> function2) {
        simpleSheetState.show(sheet.getBackgroundBlur(), ComposableLambdaKt.composableLambdaInstance(1290168816, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.show.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C143@6908L208,140@6799L502:LoadedPaywallComponents.kt#dnqhhd");
                if ((i & 3) != 2 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1290168816, i, -1, "com.revenuecat.purchases.ui.revenuecatui.components.show.<anonymous> (LoadedPaywallComponents.kt:140)");
                    }
                    ComponentStyle stack = sheet.getStack();
                    PaywallState.Loaded.Components components2 = components;
                    composer.startReplaceGroup(1730748123);
                    ComposerKt.sourceInformation(composer, "CC(remember):LoadedPaywallComponents.kt#9igjgp");
                    boolean zChanged = composer.changed(simpleSheetState) | composer.changedInstance(function2);
                    SimpleSheetState simpleSheetState2 = simpleSheetState;
                    Function2<PaywallAction, Continuation<? super Unit>, Object> function22 = function2;
                    LoadedPaywallComponentsKt$show$1$1$1 loadedPaywallComponentsKt$show$1$1$1RememberedValue = composer.rememberedValue();
                    if (zChanged || loadedPaywallComponentsKt$show$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        loadedPaywallComponentsKt$show$1$1$1RememberedValue = new LoadedPaywallComponentsKt$show$1$1$1(simpleSheetState2, function22, null);
                        composer.updateRememberedValue(loadedPaywallComponentsKt$show$1$1$1RememberedValue);
                    }
                    Function2 function23 = (Function2) loadedPaywallComponentsKt$show$1$1$1RememberedValue;
                    composer.endReplaceGroup();
                    ComponentViewKt.ComponentView(stack, components2, function23, ModifierExtensionsKt.conditional(ModifierExtensionsKt.applyIfNotNull(Modifier.INSTANCE, sheet.getSize(), new Function2<Modifier, Size, Modifier>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.show.1.2
                        @Override // kotlin.jvm.functions.Function2
                        public final Modifier invoke(Modifier applyIfNotNull, Size it) {
                            Intrinsics.checkNotNullParameter(applyIfNotNull, "$this$applyIfNotNull");
                            Intrinsics.checkNotNullParameter(it, "it");
                            return com.revenuecat.purchases.ui.revenuecatui.components.modifier.SizeKt.size$default(applyIfNotNull, it, null, null, 6, null);
                        }
                    }), sheet.getSize() == null, new Function1<Modifier, Modifier>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.show.1.3
                        @Override // kotlin.jvm.functions.Function1
                        public final Modifier invoke(Modifier conditional) {
                            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
                            return SizeKt.fillMaxWidth$default(conditional, 0.0f, 1, null);
                        }
                    }), composer, 0, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer.skipToGroupEnd();
            }
        }), new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.show.2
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
                components.resetToDefaultPackage();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoadedPaywallComponents_Preview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1173704376);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoadedPaywallComponents_Preview)165@7672L31,166@7708L137:LoadedPaywallComponents.kt#dnqhhd");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1173704376, i, -1, "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponents_Preview (LoadedPaywallComponents.kt:164)");
            }
            LoadedPaywallComponents(previewHelloWorldPaywallState(composerStartRestartGroup, 0), new C53601(null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), composerStartRestartGroup, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.LoadedPaywallComponents_Preview.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    LoadedPaywallComponentsKt.LoadedPaywallComponents_Preview(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoadedPaywallComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview$1", f = "LoadedPaywallComponents.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C53601 extends SuspendLambda implements Function2<PaywallAction.External, Continuation<? super Unit>, Object> {
        int label;

        C53601(Continuation<? super C53601> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C53601(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PaywallAction.External external, Continuation<? super Unit> continuation) {
            return ((C53601) create(external, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoadedPaywallComponents_BottomSheet_NullSize_Preview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-398756048);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoadedPaywallComponents_BottomSheet_NullSize_Preview)177@7955L31,185@8116L137:LoadedPaywallComponents.kt#dnqhhd");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-398756048, i, -1, "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponents_BottomSheet_NullSize_Preview (LoadedPaywallComponents.kt:176)");
            }
            PaywallState.Loaded.Components componentsPreviewHelloWorldPaywallState = previewHelloWorldPaywallState(composerStartRestartGroup, 0);
            show(componentsPreviewHelloWorldPaywallState.getSheet(), previewBottomSheet(null), componentsPreviewHelloWorldPaywallState, new C53571(null));
            LoadedPaywallComponents(componentsPreviewHelloWorldPaywallState, new C53582(null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), composerStartRestartGroup, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.LoadedPaywallComponents_BottomSheet_NullSize_Preview.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    LoadedPaywallComponentsKt.LoadedPaywallComponents_BottomSheet_NullSize_Preview(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_NullSize_Preview$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoadedPaywallComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_NullSize_Preview$1", f = "LoadedPaywallComponents.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C53571 extends SuspendLambda implements Function2<PaywallAction, Continuation<? super Unit>, Object> {
        int label;

        C53571(Continuation<? super C53571> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C53571(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PaywallAction paywallAction, Continuation<? super Unit> continuation) {
            return ((C53571) create(paywallAction, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_NullSize_Preview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoadedPaywallComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_NullSize_Preview$2", f = "LoadedPaywallComponents.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C53582 extends SuspendLambda implements Function2<PaywallAction.External, Continuation<? super Unit>, Object> {
        int label;

        C53582(Continuation<? super C53582> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C53582(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PaywallAction.External external, Continuation<? super Unit> continuation) {
            return ((C53582) create(external, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoadedPaywallComponents_BottomSheet_FitSize_Preview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(561912880);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoadedPaywallComponents_BottomSheet_FitSize_Preview)196@8362L31,204@8550L137:LoadedPaywallComponents.kt#dnqhhd");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(561912880, i, -1, "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponents_BottomSheet_FitSize_Preview (LoadedPaywallComponents.kt:195)");
            }
            PaywallState.Loaded.Components componentsPreviewHelloWorldPaywallState = previewHelloWorldPaywallState(composerStartRestartGroup, 0);
            show(componentsPreviewHelloWorldPaywallState.getSheet(), previewBottomSheet(new Size(SizeConstraint.Fit.INSTANCE, SizeConstraint.Fit.INSTANCE)), componentsPreviewHelloWorldPaywallState, new C53551(null));
            LoadedPaywallComponents(componentsPreviewHelloWorldPaywallState, new C53562(null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), composerStartRestartGroup, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.LoadedPaywallComponents_BottomSheet_FitSize_Preview.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    LoadedPaywallComponentsKt.LoadedPaywallComponents_BottomSheet_FitSize_Preview(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_FitSize_Preview$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoadedPaywallComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_FitSize_Preview$1", f = "LoadedPaywallComponents.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C53551 extends SuspendLambda implements Function2<PaywallAction, Continuation<? super Unit>, Object> {
        int label;

        C53551(Continuation<? super C53551> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C53551(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PaywallAction paywallAction, Continuation<? super Unit> continuation) {
            return ((C53551) create(paywallAction, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_FitSize_Preview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoadedPaywallComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_BottomSheet_FitSize_Preview$2", f = "LoadedPaywallComponents.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C53562 extends SuspendLambda implements Function2<PaywallAction.External, Continuation<? super Unit>, Object> {
        int label;

        C53562(Continuation<? super C53562> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C53562(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PaywallAction.External external, Continuation<? super Unit> continuation) {
            return ((C53562) create(external, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LoadedPaywallComponents_Preview_Bless(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-485118556);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoadedPaywallComponents_Preview_Bless)377@18326L48,385@18622L137:LoadedPaywallComponents.kt#dnqhhd");
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-485118556, i, -1, "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponents_Preview_Bless (LoadedPaywallComponents.kt:215)");
            }
            ColorScheme colorScheme = new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5202getBlack0d7_KjU())), new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5213getWhite0d7_KjU())));
            ColorScheme colorScheme2 = new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5213getWhite0d7_KjU())), new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5202getBlack0d7_KjU())));
            DefaultConstructorMarker defaultConstructorMarker = null;
            Integer num = null;
            Padding padding = null;
            List list = null;
            int i2 = 5372;
            FontWeight fontWeight = null;
            int i3 = 0;
            Offering offering = new Offering("id", "description", MapsKt.emptyMap(), CollectionsKt.listOf(TestData.Packages.INSTANCE.getMonthly()), null, new Offering.PaywallComponents(PreviewHelpersKt.previewUiConfig$default(null, null, null, 7, null), new PaywallComponentsData("preview_paywall_id", "template", new URL("https://assets.pawwalls.com"), new ComponentsConfig(new PaywallComponentsConfig(new StackComponent(CollectionsKt.listOf((Object[]) new StackComponent[]{new StackComponent(CollectionsKt.listOf(TestData.Components.INSTANCE.getMonthlyPackageComponent()), (Boolean) null, new Dimension.ZLayer(TwoDimensionalAlignment.CENTER), new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fill.INSTANCE), (Float) null, new ColorScheme(new ColorInfo.Gradient.Linear(60.0f, CollectionsKt.listOf((Object[]) new ColorInfo.Gradient.Point[]{new ColorInfo.Gradient.Point(ColorKt.m5230toArgb8_81llA(ColorKt.Color(255, 255, 255, 255)), 40.0f), new ColorInfo.Gradient.Point(ColorKt.m5230toArgb8_81llA(ColorKt.Color$default(5, NativePlacementBuilder.ICON_ASSET_ID, 91, 0, 8, null)), 100.0f)})), (ColorInfo) null, 2, (DefaultConstructorMarker) null), (Background) null, (Padding) null, (Padding) null, (com.revenuecat.purchases.paywalls.components.properties.Shape) null, (Border) null, (Shadow) null, (Badge) null, (StackComponent.Overflow) null, (List) null, 32722, (DefaultConstructorMarker) null), new StackComponent(CollectionsKt.listOf((Object[]) new PaywallComponent[]{new TextComponent(LocalizationKey.m13088constructorimpl("title"), colorScheme, (Boolean) null, (ColorScheme) null, (String) null, FontWeight.SEMI_BOLD, num, 28, HorizontalAlignment.LEADING, new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fit.INSTANCE), padding, new Padding(0.0d, 40.0d, 0.0d, 0.0d), list, 5212, defaultConstructorMarker), new TextComponent(LocalizationKey.m13088constructorimpl("feature-1"), colorScheme, (Boolean) null, (ColorScheme) null, (String) null, fontWeight, num, i3, HorizontalAlignment.LEADING, new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fit.INSTANCE), padding, new Padding(8.0d, 8.0d, 0.0d, 0.0d), list, i2, defaultConstructorMarker), new TextComponent(LocalizationKey.m13088constructorimpl("feature-2"), colorScheme, (Boolean) null, (ColorScheme) null, (String) null, fontWeight, num, i3, HorizontalAlignment.LEADING, new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fit.INSTANCE), padding, new Padding(8.0d, 8.0d, 0.0d, 0.0d), list, i2, defaultConstructorMarker), new TextComponent(LocalizationKey.m13088constructorimpl("feature-3"), colorScheme, (Boolean) null, (ColorScheme) null, (String) null, fontWeight, num, i3, HorizontalAlignment.LEADING, new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fit.INSTANCE), padding, new Padding(8.0d, 8.0d, 0.0d, 0.0d), list, i2, defaultConstructorMarker), new TextComponent(LocalizationKey.m13088constructorimpl("feature-4"), colorScheme, (Boolean) null, (ColorScheme) null, (String) null, fontWeight, num, i3, HorizontalAlignment.LEADING, new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fit.INSTANCE), padding, new Padding(8.0d, 8.0d, 0.0d, 0.0d), list, i2, defaultConstructorMarker), new TextComponent(LocalizationKey.m13088constructorimpl("feature-5"), colorScheme, (Boolean) null, (ColorScheme) null, (String) null, fontWeight, num, i3, HorizontalAlignment.LEADING, new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fit.INSTANCE), padding, new Padding(8.0d, 8.0d, 0.0d, 0.0d), list, i2, defaultConstructorMarker), new TextComponent(LocalizationKey.m13088constructorimpl("feature-6"), colorScheme, (Boolean) null, (ColorScheme) null, (String) null, fontWeight, num, i3, HorizontalAlignment.LEADING, new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fit.INSTANCE), padding, new Padding(8.0d, 8.0d, 0.0d, 0.0d), list, i2, defaultConstructorMarker), new TextComponent(LocalizationKey.m13088constructorimpl("offer"), colorScheme, (Boolean) null, (ColorScheme) null, (String) null, fontWeight, num, i3, HorizontalAlignment.LEADING, new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fit.INSTANCE), padding, new Padding(48.0d, 8.0d, 0.0d, 0.0d), list, i2, defaultConstructorMarker), new StackComponent(CollectionsKt.listOf(new TextComponent(LocalizationKey.m13088constructorimpl("cta"), new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5213getWhite0d7_KjU())), (ColorInfo) null, 2, (DefaultConstructorMarker) null), (Boolean) null, (ColorScheme) null, (String) null, FontWeight.BOLD, (Integer) null, 0, (HorizontalAlignment) null, (Size) null, (Padding) null, (Padding) null, (List) null, 8156, (DefaultConstructorMarker) null)), (Boolean) null, new Dimension.ZLayer(TwoDimensionalAlignment.CENTER), new Size(SizeConstraint.Fit.INSTANCE, SizeConstraint.Fit.INSTANCE), (Float) null, new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(ColorKt.Color$default(5, NativePlacementBuilder.ICON_ASSET_ID, 91, 0, 8, null))), (ColorInfo) null, 2, (DefaultConstructorMarker) null), (Background) null, new Padding(8.0d, 8.0d, 32.0d, 32.0d), new Padding(8.0d, 8.0d, 0.0d, 0.0d), Shape.Pill.INSTANCE, (Border) null, (Shadow) null, (Badge) null, (StackComponent.Overflow) null, (List) null, 31826, (DefaultConstructorMarker) null), new TextComponent(LocalizationKey.m13088constructorimpl("terms"), colorScheme, (Boolean) null, (ColorScheme) null, (String) null, (FontWeight) null, (Integer) null, 0, (HorizontalAlignment) null, (Size) null, (Padding) null, (Padding) null, (List) null, 8188, defaultConstructorMarker)}), (Boolean) null, new Dimension.Vertical(HorizontalAlignment.LEADING, FlexDistribution.END), new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fill.INSTANCE), (Float) null, (ColorScheme) null, (Background) null, new Padding(16.0d, 16.0d, 32.0d, 32.0d), (Padding) null, (com.revenuecat.purchases.paywalls.components.properties.Shape) null, (Border) null, (Shadow) null, (Badge) null, (StackComponent.Overflow) null, (List) null, 32626, (DefaultConstructorMarker) null)}), (Boolean) null, new Dimension.ZLayer(TwoDimensionalAlignment.BOTTOM), new Size(SizeConstraint.Fill.INSTANCE, SizeConstraint.Fill.INSTANCE), (Float) null, colorScheme2, (Background) null, (Padding) null, (Padding) null, (com.revenuecat.purchases.paywalls.components.properties.Shape) null, (Border) null, (Shadow) null, (Badge) null, (StackComponent.Overflow) null, (List) null, 32722, (DefaultConstructorMarker) null), new Background.Color(colorScheme2), null)), MapsKt.mapOf(TuplesKt.to(LocaleId.m13051boximpl(LocaleId.m13052constructorimpl("en_US")), MapsKt.mapOf(TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("title")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("Unlock bless."))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("feature-1")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("✓ Enjoy a 7 day trial"))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("feature-2")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("✓ Change currencies"))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("feature-3")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("✓ Access more trend charts"))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("feature-4")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("✓ Create custom categories"))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("feature-5")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("✓ Get a special premium icon"))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("feature-6")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("✓ Receive our love and gratitude for your support"))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("offer")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("Try 7 days free, then $19.98/year. Cancel anytime."))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("cta")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("Continue"))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("terms")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("Privacy & Terms")))))), LocaleId.m13052constructorimpl("en_US"), 0, (List) null, (ExitOffers) (0 == true ? 1 : 0), (ProductChangeConfig) (0 == true ? 1 : 0), 960, defaultConstructorMarker)), null, 80, null);
            Result resultValidatePaywallComponentsDataOrNullForPreviews = PreviewHelpersKt.validatePaywallComponentsDataOrNullForPreviews(offering, composerStartRestartGroup, 0);
            PaywallValidationResult.Components components = resultValidatePaywallComponentsDataOrNullForPreviews != null ? (PaywallValidationResult.Components) com.revenuecat.purchases.ui.revenuecatui.helpers.ResultKt.getOrThrow(resultValidatePaywallComponentsDataOrNullForPreviews) : null;
            Intrinsics.checkNotNull(components);
            LoadedPaywallComponents(OfferingToStateMapperKt.toComponentsPaywallState$default(offering, components, null, new Function0<Date>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview_Bless$state$1
                @Override // kotlin.jvm.functions.Function0
                public final Date invoke() {
                    return new Date(1737763200000L);
                }
            }, new MockPurchasesType(null, null, null, null, 15, null), null, null, 48, null), new C53621(null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), composerStartRestartGroup, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.LoadedPaywallComponents_Preview_Bless.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num2) {
                    invoke(composer2, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    LoadedPaywallComponentsKt.LoadedPaywallComponents_Preview_Bless(composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview_Bless$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoadedPaywallComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt$LoadedPaywallComponents_Preview_Bless$1", f = "LoadedPaywallComponents.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C53621 extends SuspendLambda implements Function2<PaywallAction.External, Continuation<? super Unit>, Object> {
        int label;

        C53621(Continuation<? super C53621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C53621(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PaywallAction.External external, Continuation<? super Unit> continuation) {
            return ((C53621) create(external, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final PaywallState.Loaded.Components previewHelloWorldPaywallState(Composer composer, int i) {
        composer.startReplaceGroup(-1486758699);
        ComposerKt.sourceInformation(composer, "C(previewHelloWorldPaywallState)465@22101L48:LoadedPaywallComponents.kt#dnqhhd");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1486758699, i, -1, "com.revenuecat.purchases.ui.revenuecatui.components.previewHelloWorldPaywallState (LoadedPaywallComponents.kt:395)");
        }
        Padding padding = null;
        String str = "preview_paywall_id";
        String str2 = "template";
        Offering offering = new Offering("id", "description", MapsKt.emptyMap(), CollectionsKt.listOf(TestData.Packages.INSTANCE.getMonthly()), null, new Offering.PaywallComponents(PreviewHelpersKt.previewUiConfig$default(null, null, null, 7, null), new PaywallComponentsData(str, str2, new URL("https://assets.pawwalls.com"), new ComponentsConfig(new PaywallComponentsConfig(new StackComponent(CollectionsKt.listOf((Object[]) new PaywallComponent[]{new TextComponent(LocalizationKey.m13088constructorimpl("hello-world"), new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5202getBlack0d7_KjU())), (ColorInfo) null, 2, (DefaultConstructorMarker) null), (Boolean) null, (ColorScheme) null, (String) null, (FontWeight) null, (Integer) null, 0, (HorizontalAlignment) null, (Size) null, (Padding) null, padding, (List) null, 8188, (DefaultConstructorMarker) null), TestData.Components.INSTANCE.getMonthlyPackageComponent()}), (Boolean) null, new Dimension.Vertical(HorizontalAlignment.CENTER, FlexDistribution.START), (Size) null, (Float) null, new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5204getCyan0d7_KjU())), (ColorInfo) null, 2, (DefaultConstructorMarker) null), (Background) null, (Padding) null, (Padding) null, (com.revenuecat.purchases.paywalls.components.properties.Shape) null, (Border) null, (Shadow) null, (Badge) null, (StackComponent.Overflow) null, (List) null, 32730, (DefaultConstructorMarker) null), new Background.Color(new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5203getBlue0d7_KjU())), new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5210getRed0d7_KjU())))), new StickyFooterComponent(new StackComponent(CollectionsKt.listOf(new TextComponent(LocalizationKey.m13088constructorimpl("sticky-footer"), new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5202getBlack0d7_KjU())), (ColorInfo) null, 2, (DefaultConstructorMarker) null), (Boolean) null, (ColorScheme) null, (String) null, (FontWeight) (0 == true ? 1 : 0), (Integer) null, 0, (HorizontalAlignment) (0 == true ? 1 : 0), (Size) (0 == true ? 1 : 0), padding, (Padding) (0 == true ? 1 : 0), (List) null, 8188, (DefaultConstructorMarker) null)), (Boolean) null, new Dimension.Vertical(HorizontalAlignment.CENTER, FlexDistribution.START), (Size) null, (Float) null, new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5213getWhite0d7_KjU())), (ColorInfo) null, 2, (DefaultConstructorMarker) null), (Background) null, (Padding) null, (Padding) null, new Shape.Rectangle(new CornerRadiuses.Dp(10.0d, 10.0d, 0.0d, 0.0d)), (Border) null, new Shadow(new ColorScheme(new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5202getBlack0d7_KjU())), new ColorInfo.Hex(ColorKt.m5230toArgb8_81llA(Color.INSTANCE.m5214getYellow0d7_KjU()))), 10.0d, 0.0d, -5.0d), (Badge) null, (StackComponent.Overflow) null, (List) null, 30170, (DefaultConstructorMarker) null)))), MapsKt.mapOf(TuplesKt.to(LocaleId.m13051boximpl(LocaleId.m13052constructorimpl("en_US")), MapsKt.mapOf(TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("hello-world")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("Hello, world!"))), TuplesKt.to(LocalizationKey.m13087boximpl(LocalizationKey.m13088constructorimpl("sticky-footer")), LocalizationData.Text.m13069boximpl(LocalizationData.Text.m13070constructorimpl("Sticky Footer")))))), LocaleId.m13052constructorimpl("en_US"), 0, (List) null, (ExitOffers) null, (ProductChangeConfig) null, 960, (DefaultConstructorMarker) null)), null, 80, null);
        Result resultValidatePaywallComponentsDataOrNullForPreviews = PreviewHelpersKt.validatePaywallComponentsDataOrNullForPreviews(offering, composer, 0);
        PaywallValidationResult.Components components = resultValidatePaywallComponentsDataOrNullForPreviews != null ? (PaywallValidationResult.Components) com.revenuecat.purchases.ui.revenuecatui.helpers.ResultKt.getOrThrow(resultValidatePaywallComponentsDataOrNullForPreviews) : null;
        Intrinsics.checkNotNull(components);
        PaywallState.Loaded.Components componentsPaywallState$default = OfferingToStateMapperKt.toComponentsPaywallState$default(offering, components, null, new Function0<Date>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt.previewHelloWorldPaywallState.1
            @Override // kotlin.jvm.functions.Function0
            public final Date invoke() {
                return new Date(LoadedPaywallComponentsKt.MILLIS_2025_01_25);
            }
        }, new MockPurchasesType(null, null, null, null, 15, null), null, null, 48, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return componentsPaywallState$default;
    }

    static /* synthetic */ ButtonComponentStyle.Action.NavigateTo.Destination.Sheet previewBottomSheet$default(Size size, int i, Object obj) {
        if ((i & 1) != 0) {
            size = null;
        }
        return previewBottomSheet(size);
    }

    private static final ButtonComponentStyle.Action.NavigateTo.Destination.Sheet previewBottomSheet(Size size) {
        return new ButtonComponentStyle.Action.NavigateTo.Destination.Sheet("", "", PreviewHelpersKt.m13122previewStackComponentStyle7SJwSw(CollectionsKt.listOf((Object[]) new TextComponentStyle[]{PreviewHelpersKt.previewTextComponentStyle$default("This is a bottom sheet.", null, 0, null, null, null, null, null, false, null, null, null, null, null, null, null, 65534, null), PreviewHelpersKt.previewTextComponentStyle$default("This is a bottom sheet.", null, 0, null, null, null, null, null, false, null, null, null, null, null, null, null, 65534, null), PreviewHelpersKt.previewTextComponentStyle$default("This is a bottom sheet.", null, 0, null, null, null, null, null, false, null, null, null, null, null, null, null, 65534, null)}), (31966 & 2) != 0 ? new Dimension.Vertical(HorizontalAlignment.CENTER, FlexDistribution.START) : null, (31966 & 4) != 0, (31966 & 8) != 0 ? new Size(new SizeConstraint.Fixed(200, null), SizeConstraint.Fit.INSTANCE) : null, (31966 & 16) != 0 ? Dp.m7925constructorimpl(16) : 0.0f, (31966 & 32) != 0 ? BackgroundStyles.Color.m13174boximpl(BackgroundStyles.Color.m13175constructorimpl(new ColorStyles(ColorStyle.Solid.m13196boximpl(ColorStyle.Solid.m13197constructorimpl(Color.INSTANCE.m5210getRed0d7_KjU())), null, 2, null))) : BackgroundStyles.Color.m13174boximpl(BackgroundStyles.Color.m13175constructorimpl(new ColorStyles(ColorStyle.Solid.m13196boximpl(ColorStyle.Solid.m13197constructorimpl(Color.INSTANCE.m5213getWhite0d7_KjU())), null, 2, null))), (31966 & 64) != 0 ? PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(0)) : null, (31966 & 128) != 0 ? PaddingKt.m1161PaddingValues0680j_4(Dp.m7925constructorimpl(0)) : null, (31966 & 256) != 0 ? new Shape.Rectangle(new CornerRadiuses.Dp(20.0d)) : new Shape.Rectangle(new CornerRadiuses.Dp(16.0d, 16.0d, 0.0d, 0.0d)), (31966 & 512) != 0 ? new BorderStyles(Dp.m7925constructorimpl(2), new ColorStyles(ColorStyle.Solid.m13196boximpl(ColorStyle.Solid.m13197constructorimpl(Color.INSTANCE.m5203getBlue0d7_KjU())), null, 2, null), null) : null, (31966 & 1024) != 0 ? null : null, (31966 & 2048) != 0 ? null : null, (31966 & 4096) != 0 ? null : null, (31966 & 8192) == 0 ? null : null, (31966 & 16384) != 0 ? CountdownComponent.CountFrom.DAYS : null), true, size);
    }
}
