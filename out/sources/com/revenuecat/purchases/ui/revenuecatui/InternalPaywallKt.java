package com.revenuecat.purchases.ui.revenuecatui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.revenuecat.purchases.CustomerInfo;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.paywalls.components.ButtonComponent;
import com.revenuecat.purchases.ui.revenuecatui.components.LoadedPaywallComponentsKt;
import com.revenuecat.purchases.ui.revenuecatui.components.PaywallAction;
import com.revenuecat.purchases.ui.revenuecatui.composables.CloseButtonKt;
import com.revenuecat.purchases.ui.revenuecatui.composables.ErrorDialogKt;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallState;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallStateKt;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelFactory;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl;
import com.revenuecat.purchases.ui.revenuecatui.data.processed.PaywallTemplate;
import com.revenuecat.purchases.ui.revenuecatui.extensions.ModifierExtensionsKt;
import com.revenuecat.purchases.ui.revenuecatui.fonts.PaywallThemeKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.ContextExtensionsKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.HelperFunctionsKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.Logger;
import com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallResourceProviderKt;
import com.revenuecat.purchases.ui.revenuecatui.templates.Template1Kt;
import com.revenuecat.purchases.ui.revenuecatui.templates.Template2Kt;
import com.revenuecat.purchases.ui.revenuecatui.templates.Template3Kt;
import com.revenuecat.purchases.ui.revenuecatui.templates.Template4Kt;
import com.revenuecat.purchases.ui.revenuecatui.templates.Template5Kt;
import com.revenuecat.purchases.ui.revenuecatui.templates.Template7Kt;
import com.revenuecat.purchases.ui.revenuecatui.utils.URLOpener;
import com.revenuecat.purchases.ui.revenuecatui.utils.URLOpeningMethod;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: InternalPaywall.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\n\u001a-\u0010\f\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eH\u0001¢\u0006\u0002\u0010\u0011\u001a1\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u0019*\u00020\tH\u0003¢\u0006\u0002\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u001c*\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010\u001e\u001a\u001c\u0010\u001f\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002¨\u0006$"}, d2 = {"InternalPaywall", "", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/revenuecat/purchases/ui/revenuecatui/PaywallOptions;", "viewModel", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallViewModel;", "(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallOptions;Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallViewModel;Landroidx/compose/runtime/Composer;II)V", "LoadedPaywall", "state", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Legacy;", "(Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Legacy;Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallViewModel;Landroidx/compose/runtime/Composer;I)V", "TemplatePaywall", "getPaywallViewModel", "shouldDisplayBlock", "Lkotlin/Function1;", "Lcom/revenuecat/purchases/CustomerInfo;", "", "(Lcom/revenuecat/purchases/ui/revenuecatui/PaywallOptions;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallViewModel;", "rememberPaywallActionHandler", "Lkotlin/Function2;", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallViewModel;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "configurationWithOverriddenLocale", "Landroid/content/res/Configuration;", "(Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Legacy;Landroidx/compose/runtime/Composer;I)Landroid/content/res/Configuration;", "contextWithConfiguration", "Landroid/content/Context;", "configuration", "(Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Legacy;Landroid/content/res/Configuration;Landroidx/compose/runtime/Composer;I)Landroid/content/Context;", "handleUrlDestination", "url", "", FirebaseAnalytics.Param.METHOD, "Lcom/revenuecat/purchases/paywalls/components/ButtonComponent$UrlMethod;", "revenuecatui_defaultsBc8Release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InternalPaywallKt {

    /* JADX INFO: compiled from: InternalPaywall.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PaywallTemplate.values().length];
            try {
                iArr[PaywallTemplate.TEMPLATE_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaywallTemplate.TEMPLATE_2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaywallTemplate.TEMPLATE_3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaywallTemplate.TEMPLATE_4.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaywallTemplate.TEMPLATE_5.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PaywallTemplate.TEMPLATE_7.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ButtonComponent.UrlMethod.values().length];
            try {
                iArr2[ButtonComponent.UrlMethod.IN_APP_BROWSER.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ButtonComponent.UrlMethod.EXTERNAL_BROWSER.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ButtonComponent.UrlMethod.DEEP_LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ButtonComponent.UrlMethod.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InternalPaywall(final PaywallOptions options, PaywallViewModel paywallViewModel, Composer composer, final int i, final int i2) {
        int i3;
        PaywallViewModel paywallViewModel2;
        final PaywallViewModel paywallViewModel3;
        boolean z;
        Object objRememberedValue;
        final ColorScheme colorScheme;
        final boolean zIsSystemInDarkTheme;
        boolean zChanged;
        Object objRememberedValue2;
        final PaywallState paywallState;
        Intrinsics.checkNotNullParameter(options, "options");
        Composer composerStartRestartGroup = composer.startRestartGroup(458565693);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InternalPaywall)63@3412L40,63@3400L52,67@3490L11,68@3519L21,69@3556L145,69@3545L156,74@3735L29,76@3826L482,76@3776L532,90@4364L646,90@4314L696,112@5335L537,108@5130L742:InternalPaywall.kt#ao8ymz");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(options) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                paywallViewModel2 = paywallViewModel;
                int i4 = composerStartRestartGroup.changed(paywallViewModel2) ? 32 : 16;
                i3 |= i4;
            } else {
                paywallViewModel2 = paywallViewModel;
            }
            i3 |= i4;
        } else {
            paywallViewModel2 = paywallViewModel;
        }
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "61@3362L28");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                paywallViewModel3 = paywallViewModel2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                composerStartRestartGroup.startReplaceGroup(-1568496844);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):InternalPaywall.kt#9igjgp");
                int i5 = (i3 & 112) ^ 48;
                if (i5 <= 32) {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt$InternalPaywall$1$1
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
                                paywallViewModel3.closePaywall();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        composerStartRestartGroup.endReplaceGroup();
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
                        colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable);
                        zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceGroup(-1568492131);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):InternalPaywall.kt#9igjgp");
                        if (i5 <= 32) {
                            zChanged = ((i5 <= 32 && composerStartRestartGroup.changed(paywallViewModel3)) || (i3 & 48) == 32) | composerStartRestartGroup.changed(colorScheme) | composerStartRestartGroup.changed(zIsSystemInDarkTheme);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt$InternalPaywall$2$1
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
                                        paywallViewModel3.refreshStateIfLocaleChanged();
                                        paywallViewModel3.refreshStateIfColorsChanged(colorScheme, zIsSystemInDarkTheme);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                composerStartRestartGroup.endReplaceGroup();
                                EffectsKt.SideEffect((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                                paywallState = (PaywallState) FlowExtKt.collectAsStateWithLifecycle(paywallViewModel3.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7).getValue();
                                PaywallThemeKt.PaywallTheme(options.getFontProvider(), ComposableLambdaKt.rememberComposableLambda(-1925201086, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                        invoke(composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i6) {
                                        ComposerKt.sourceInformation(composer2, "C81@4078L224,77@3836L466:InternalPaywall.kt#ao8ymz");
                                        if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1925201086, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous> (InternalPaywall.kt:77)");
                                            }
                                            PaywallState paywallState2 = paywallState;
                                            boolean z2 = (paywallState2 instanceof PaywallState.Loading) || (paywallState2 instanceof PaywallState.Error);
                                            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null);
                                            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null);
                                            final PaywallOptions paywallOptions = options;
                                            final PaywallViewModel paywallViewModel4 = paywallViewModel3;
                                            AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(272980506, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.3.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, Integer num) {
                                                    invoke(animatedVisibilityScope, composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer3, int i7) {
                                                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                                    ComposerKt.sourceInformation(composer3, "C85@4254L23,82@4092L200:InternalPaywall.kt#ao8ymz");
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(272980506, i7, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous>.<anonymous> (InternalPaywall.kt:82)");
                                                    }
                                                    PaywallMode mode = paywallOptions.getMode();
                                                    boolean shouldDisplayDismissButton = paywallOptions.getShouldDisplayDismissButton();
                                                    PaywallViewModel paywallViewModel5 = paywallViewModel4;
                                                    composer3.startReplaceGroup(1191290337);
                                                    ComposerKt.sourceInformation(composer3, "CC(remember):InternalPaywall.kt#9igjgp");
                                                    boolean zChanged2 = composer3.changed(paywallViewModel5);
                                                    InternalPaywallKt$InternalPaywall$3$1$1$1 internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue = composer3.rememberedValue();
                                                    if (zChanged2 || internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                                        internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue = new InternalPaywallKt$InternalPaywall$3$1$1$1(paywallViewModel5);
                                                        composer3.updateRememberedValue(internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue);
                                                    }
                                                    composer3.endReplaceGroup();
                                                    LoadingPaywallKt.LoadingPaywall(mode, shouldDisplayDismissButton, (Function0<Unit>) ((KFunction) internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue), composer3, 0);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer2.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                                PaywallThemeKt.PaywallTheme(options.getFontProvider(), ComposableLambdaKt.rememberComposableLambda(-1460021447, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.4
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                        invoke(composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i6) {
                                        ComposerKt.sourceInformation(composer2, "C95@4591L413,91@4374L630:InternalPaywall.kt#ao8ymz");
                                        if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1460021447, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous> (InternalPaywall.kt:91)");
                                            }
                                            boolean z2 = paywallState instanceof PaywallState.Loaded.Legacy;
                                            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null);
                                            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null);
                                            final PaywallState paywallState2 = paywallState;
                                            final PaywallViewModel paywallViewModel4 = paywallViewModel3;
                                            AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(-2131421167, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.4.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, Integer num) {
                                                    invoke(animatedVisibilityScope, composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer3, int i7) {
                                                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                                    ComposerKt.sourceInformation(composer3, "C97@4664L51:InternalPaywall.kt#ao8ymz");
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-2131421167, i7, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous>.<anonymous> (InternalPaywall.kt:96)");
                                                    }
                                                    PaywallState paywallState3 = paywallState2;
                                                    if (paywallState3 instanceof PaywallState.Loaded.Legacy) {
                                                        InternalPaywallKt.LoadedPaywall((PaywallState.Loaded.Legacy) paywallState3, paywallViewModel4, composer3, 0);
                                                    } else {
                                                        Logger.INSTANCE.e("State is not loaded while transitioning animation. This may happen if state changes from being loaded to a different state. This should not happen.");
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer2.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                                AnimatedVisibilityKt.AnimatedVisibility(paywallState instanceof PaywallState.Loaded.Components, (Modifier) null, EnterExitTransitionKt.fadeIn$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null), (String) null, ComposableLambdaKt.rememberComposableLambda(1024882965, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.5
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                                        invoke(animatedVisibilityScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i6) {
                                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                        ComposerKt.sourceInformation(composer2, "C117@5546L39,115@5459L141:InternalPaywall.kt#ao8ymz");
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1024882965, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous> (InternalPaywall.kt:113)");
                                        }
                                        if (paywallState instanceof PaywallState.Loaded.Components) {
                                            paywallViewModel3.trackPaywallImpressionIfNeeded();
                                            LoadedPaywallComponentsKt.LoadedPaywallComponents((PaywallState.Loaded.Components) paywallState, InternalPaywallKt.rememberPaywallActionHandler(paywallViewModel3, composer2, 0), null, composer2, 0, 4);
                                        } else {
                                            Logger.INSTANCE.e("State is not Loaded.Components while transitioning animation. This may happen if state changes from being loaded to a different state. This should not happen.");
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                                composerStartRestartGroup = composerStartRestartGroup;
                                if (!(paywallState instanceof PaywallState.Loading)) {
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            }
                        } else {
                            zChanged = ((i5 <= 32 && composerStartRestartGroup.changed(paywallViewModel3)) || (i3 & 48) == 32) | composerStartRestartGroup.changed(colorScheme) | composerStartRestartGroup.changed(zIsSystemInDarkTheme);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (zChanged) {
                            }
                        }
                    }
                } else {
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                    }
                }
            } else {
                if ((i2 & 2) != 0) {
                    paywallViewModel2 = getPaywallViewModel(options, null, composerStartRestartGroup, i3 & 14, 2);
                    i3 &= -113;
                }
                paywallViewModel3 = paywallViewModel2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(458565693, i3, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall (InternalPaywall.kt:62)");
                }
                composerStartRestartGroup.startReplaceGroup(-1568496844);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):InternalPaywall.kt#9igjgp");
                int i52 = (i3 & 112) ^ 48;
                z = (i52 <= 32 && composerStartRestartGroup.changed(paywallViewModel3)) || (i3 & 48) == 32;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt$InternalPaywall$1$1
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
                            paywallViewModel3.closePaywall();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
                colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable);
                zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1568492131);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):InternalPaywall.kt#9igjgp");
                zChanged = ((i52 <= 32 && composerStartRestartGroup.changed(paywallViewModel3)) || (i3 & 48) == 32) | composerStartRestartGroup.changed(colorScheme) | composerStartRestartGroup.changed(zIsSystemInDarkTheme);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt$InternalPaywall$2$1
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
                            paywallViewModel3.refreshStateIfLocaleChanged();
                            paywallViewModel3.refreshStateIfColorsChanged(colorScheme, zIsSystemInDarkTheme);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.SideEffect((Function0) objRememberedValue2, composerStartRestartGroup, 0);
                paywallState = (PaywallState) FlowExtKt.collectAsStateWithLifecycle(paywallViewModel3.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7).getValue();
                PaywallThemeKt.PaywallTheme(options.getFontProvider(), ComposableLambdaKt.rememberComposableLambda(-1925201086, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        ComposerKt.sourceInformation(composer2, "C81@4078L224,77@3836L466:InternalPaywall.kt#ao8ymz");
                        if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1925201086, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous> (InternalPaywall.kt:77)");
                            }
                            PaywallState paywallState2 = paywallState;
                            boolean z2 = (paywallState2 instanceof PaywallState.Loading) || (paywallState2 instanceof PaywallState.Error);
                            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null);
                            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null);
                            final PaywallOptions paywallOptions = options;
                            final PaywallViewModel paywallViewModel4 = paywallViewModel3;
                            AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(272980506, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.3.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, Integer num) {
                                    invoke(animatedVisibilityScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer3, int i7) {
                                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                    ComposerKt.sourceInformation(composer3, "C85@4254L23,82@4092L200:InternalPaywall.kt#ao8ymz");
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(272980506, i7, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous>.<anonymous> (InternalPaywall.kt:82)");
                                    }
                                    PaywallMode mode = paywallOptions.getMode();
                                    boolean shouldDisplayDismissButton = paywallOptions.getShouldDisplayDismissButton();
                                    PaywallViewModel paywallViewModel5 = paywallViewModel4;
                                    composer3.startReplaceGroup(1191290337);
                                    ComposerKt.sourceInformation(composer3, "CC(remember):InternalPaywall.kt#9igjgp");
                                    boolean zChanged2 = composer3.changed(paywallViewModel5);
                                    InternalPaywallKt$InternalPaywall$3$1$1$1 internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue = composer3.rememberedValue();
                                    if (zChanged2 || internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue = new InternalPaywallKt$InternalPaywall$3$1$1$1(paywallViewModel5);
                                        composer3.updateRememberedValue(internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue);
                                    }
                                    composer3.endReplaceGroup();
                                    LoadingPaywallKt.LoadingPaywall(mode, shouldDisplayDismissButton, (Function0<Unit>) ((KFunction) internalPaywallKt$InternalPaywall$3$1$1$1RememberedValue), composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                PaywallThemeKt.PaywallTheme(options.getFontProvider(), ComposableLambdaKt.rememberComposableLambda(-1460021447, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        ComposerKt.sourceInformation(composer2, "C95@4591L413,91@4374L630:InternalPaywall.kt#ao8ymz");
                        if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1460021447, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous> (InternalPaywall.kt:91)");
                            }
                            boolean z2 = paywallState instanceof PaywallState.Loaded.Legacy;
                            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null);
                            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null);
                            final PaywallState paywallState2 = paywallState;
                            final PaywallViewModel paywallViewModel4 = paywallViewModel3;
                            AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(-2131421167, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.4.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, Integer num) {
                                    invoke(animatedVisibilityScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer3, int i7) {
                                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                    ComposerKt.sourceInformation(composer3, "C97@4664L51:InternalPaywall.kt#ao8ymz");
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2131421167, i7, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous>.<anonymous> (InternalPaywall.kt:96)");
                                    }
                                    PaywallState paywallState3 = paywallState2;
                                    if (paywallState3 instanceof PaywallState.Loaded.Legacy) {
                                        InternalPaywallKt.LoadedPaywall((PaywallState.Loaded.Legacy) paywallState3, paywallViewModel4, composer3, 0);
                                    } else {
                                        Logger.INSTANCE.e("State is not loaded while transitioning animation. This may happen if state changes from being loaded to a different state. This should not happen.");
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                AnimatedVisibilityKt.AnimatedVisibility(paywallState instanceof PaywallState.Loaded.Components, (Modifier) null, EnterExitTransitionKt.fadeIn$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(UIConstant.INSTANCE.defaultAnimation(), 0.0f, 2, null), (String) null, ComposableLambdaKt.rememberComposableLambda(1024882965, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, Integer num) {
                        invoke(animatedVisibilityScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer2, int i6) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        ComposerKt.sourceInformation(composer2, "C117@5546L39,115@5459L141:InternalPaywall.kt#ao8ymz");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1024882965, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous> (InternalPaywall.kt:113)");
                        }
                        if (paywallState instanceof PaywallState.Loaded.Components) {
                            paywallViewModel3.trackPaywallImpressionIfNeeded();
                            LoadedPaywallComponentsKt.LoadedPaywallComponents((PaywallState.Loaded.Components) paywallState, InternalPaywallKt.rememberPaywallActionHandler(paywallViewModel3, composer2, 0), null, composer2, 0, 4);
                        } else {
                            Logger.INSTANCE.e("State is not Loaded.Components while transitioning animation. This may happen if state changes from being loaded to a different state. This should not happen.");
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                composerStartRestartGroup = composerStartRestartGroup;
                if (!(paywallState instanceof PaywallState.Loading)) {
                    composerStartRestartGroup.startReplaceGroup(-1376267212);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (paywallState instanceof PaywallState.Error) {
                    composerStartRestartGroup.startReplaceGroup(-1376222975);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "131@6029L171,131@5979L221");
                    PaywallThemeKt.PaywallTheme(options.getFontProvider(), ComposableLambdaKt.rememberComposableLambda(-1440901149, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i6) {
                            ComposerKt.sourceInformation(composer2, "C132@6047L139:InternalPaywall.kt#ao8ymz");
                            if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1440901149, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous> (InternalPaywall.kt:132)");
                                }
                                ErrorDialogKt.ErrorDialog(options.getDismissRequest(), ((PaywallState.Error) paywallState).getErrorMessage(), composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (paywallState instanceof PaywallState.Loaded) {
                    composerStartRestartGroup.startReplaceGroup(-1375934830);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*141@6341L188");
                    final PurchasesError value = paywallViewModel3.getActionError().getValue();
                    if (value != null) {
                        final ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2015353972, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt$InternalPaywall$7$errorDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i6) {
                                ComposerKt.sourceInformation(composer2, "C143@6417L27,142@6363L148:InternalPaywall.kt#ao8ymz");
                                if ((i6 & 3) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2015353972, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous>.<anonymous> (InternalPaywall.kt:142)");
                                    }
                                    PaywallViewModel paywallViewModel4 = paywallViewModel3;
                                    composer2.startReplaceGroup(1191359557);
                                    ComposerKt.sourceInformation(composer2, "CC(remember):InternalPaywall.kt#9igjgp");
                                    boolean zChanged2 = composer2.changed(paywallViewModel4);
                                    InternalPaywallKt$InternalPaywall$7$errorDialog$1$1$1 internalPaywallKt$InternalPaywall$7$errorDialog$1$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChanged2 || internalPaywallKt$InternalPaywall$7$errorDialog$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        internalPaywallKt$InternalPaywall$7$errorDialog$1$1$1RememberedValue = new InternalPaywallKt$InternalPaywall$7$errorDialog$1$1$1(paywallViewModel4);
                                        composer2.updateRememberedValue(internalPaywallKt$InternalPaywall$7$errorDialog$1$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ErrorDialogKt.ErrorDialog((Function0) ((KFunction) internalPaywallKt$InternalPaywall$7$errorDialog$1$1$1RememberedValue), value.getMessage(), composer2, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54);
                        PaywallState.Loaded loaded = (PaywallState.Loaded) paywallState;
                        if (loaded instanceof PaywallState.Loaded.Legacy) {
                            composerStartRestartGroup.startReplaceGroup(-1503591538);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "148@6664L17,148@6614L67");
                            PaywallThemeKt.PaywallTheme(options.getFontProvider(), ComposableLambdaKt.rememberComposableLambda(-533250649, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt$InternalPaywall$7$1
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
                                    ComposerKt.sourceInformation(composer2, "C148@6666L13:InternalPaywall.kt#ao8ymz");
                                    if ((i6 & 3) == 2 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-533250649, i6, -1, "com.revenuecat.purchases.ui.revenuecatui.InternalPaywall.<anonymous>.<anonymous> (InternalPaywall.kt:148)");
                                    }
                                    composableLambdaRememberComposableLambda.invoke(composer2, 6);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (loaded instanceof PaywallState.Loaded.Components) {
                            composerStartRestartGroup.startReplaceGroup(-1503587592);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "149@6739L13");
                            composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(633455255);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1375402250);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            paywallViewModel3 = paywallViewModel2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.InternalPaywall.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i6) {
                    InternalPaywallKt.InternalPaywall(options, paywallViewModel3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoadedPaywall(final PaywallState.Loaded.Legacy legacy, final PaywallViewModel paywallViewModel, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1252678312);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoadedPaywall)159@7009L18,162@7127L126,167@7306L349,160@7043L1298:InternalPaywall.kt#ao8ymz");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(legacy) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(paywallViewModel) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1252678312, i2, -1, "com.revenuecat.purchases.ui.revenuecatui.LoadedPaywall (InternalPaywall.kt:157)");
            }
            paywallViewModel.trackPaywallImpressionIfNeeded();
            final long jM13445getBackground0d7_KjU = legacy.getTemplateConfiguration().getCurrentColors(composerStartRestartGroup, 0).m13445getBackground0d7_KjU();
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zIsInFullScreenMode = PaywallStateKt.isInFullScreenMode(legacy);
            composerStartRestartGroup.startReplaceGroup(-492485278);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):InternalPaywall.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(jM13445getBackground0d7_KjU);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (Function1) new Function1<Modifier, Modifier>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt$LoadedPaywall$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Modifier invoke(Modifier conditional) {
                        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
                        return BackgroundKt.m593backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), jM13445getBackground0d7_KjU, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierConditional = ModifierExtensionsKt.conditional(companion, zIsInFullScreenMode, (Function1) objRememberedValue);
            boolean z = !PaywallStateKt.isInFullScreenMode(legacy);
            composerStartRestartGroup.startReplaceGroup(-492479327);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):InternalPaywall.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(jM13445getBackground0d7_KjU);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = (Function1) new Function1<Modifier, Modifier>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt$LoadedPaywall$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Modifier invoke(Modifier conditional) {
                        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
                        return BackgroundKt.m593backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1535RoundedCornerShapea9UjIt4$default(UIConstant.INSTANCE.m13116getDefaultCornerRadiusD9Ej5fM(), UIConstant.INSTANCE.m13116getDefaultCornerRadiusD9Ej5fM(), 0.0f, 0.0f, 12, null)), jM13445getBackground0d7_KjU, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierConditional2 = ModifierExtensionsKt.conditional(modifierConditional, z, (Function1) objRememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierConditional2);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 188813162, "C178@7699L35,181@7818L7,182@7881L39,184@7987L77,180@7744L320,189@8187L13,191@8301L23,187@8073L262:InternalPaywall.kt#ao8ymz");
            int i3 = i2 & 14;
            Configuration configurationConfigurationWithOverriddenLocale = configurationWithOverriddenLocale(legacy, composerStartRestartGroup, i3);
            ProvidableCompositionLocal<Activity> localActivity = HelperFunctionsKt.getLocalActivity();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{localActivity.provides(ContextExtensionsKt.getActivity((Context) objConsume)), AndroidCompositionLocals_androidKt.getLocalContext().provides(contextWithConfiguration(legacy, configurationConfigurationWithOverriddenLocale, composerStartRestartGroup, i3)), AndroidCompositionLocals_androidKt.getLocalConfiguration().provides(configurationConfigurationWithOverriddenLocale)}, ComposableLambdaKt.rememberComposableLambda(1771404190, true, new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt$LoadedPaywall$3$1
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
                    ComposerKt.sourceInformation(composer2, "C185@8001L53:InternalPaywall.kt#ao8ymz");
                    if ((i4 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1771404190, i4, -1, "com.revenuecat.purchases.ui.revenuecatui.LoadedPaywall.<anonymous>.<anonymous> (InternalPaywall.kt:185)");
                    }
                    InternalPaywallKt.TemplatePaywall(legacy, paywallViewModel, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            boolean shouldDisplayDismissButton = legacy.getShouldDisplayDismissButton();
            Color colorM13449getCloseButtonQN2ZGVo = PaywallStateKt.getCurrentColors(legacy, composerStartRestartGroup, i3).m13449getCloseButtonQN2ZGVo();
            boolean zBooleanValue = paywallViewModel.getActionInProgress().getValue().booleanValue();
            composerStartRestartGroup.startReplaceGroup(2084320186);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):InternalPaywall.kt#9igjgp");
            boolean z2 = (i2 & 112) == 32;
            InternalPaywallKt$LoadedPaywall$3$2$1 internalPaywallKt$LoadedPaywall$3$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || internalPaywallKt$LoadedPaywall$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                internalPaywallKt$LoadedPaywall$3$2$1RememberedValue = new InternalPaywallKt$LoadedPaywall$3$2$1(paywallViewModel);
                composerStartRestartGroup.updateRememberedValue(internalPaywallKt$LoadedPaywall$3$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            CloseButtonKt.m13284CloseButtondrOMvmE(boxScopeInstance, shouldDisplayDismissButton, colorM13449getCloseButtonQN2ZGVo, zBooleanValue, (Function0) ((KFunction) internalPaywallKt$LoadedPaywall$3$2$1RememberedValue), composerStartRestartGroup, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.LoadedPaywall.4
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
                    InternalPaywallKt.LoadedPaywall(legacy, paywallViewModel, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TemplatePaywall(PaywallState.Loaded.Legacy legacy, PaywallViewModel paywallViewModel, Composer composer, final int i) {
        int i2;
        final PaywallState.Loaded.Legacy legacy2;
        final PaywallViewModel paywallViewModel2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1883481085);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TemplatePaywall):InternalPaywall.kt#ao8ymz");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(legacy) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(paywallViewModel) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1883481085, i2, -1, "com.revenuecat.purchases.ui.revenuecatui.TemplatePaywall (InternalPaywall.kt:197)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[legacy.getTemplateConfiguration().getTemplate().ordinal()]) {
                case 1:
                    legacy2 = legacy;
                    paywallViewModel2 = paywallViewModel;
                    composerStartRestartGroup.startReplaceGroup(-820493570);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "199@8539L47");
                    Template1Kt.Template1(legacy2, paywallViewModel2, composerStartRestartGroup, i2 & 126);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 2:
                    composerStartRestartGroup.startReplaceGroup(-820490818);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "200@8625L47");
                    legacy2 = legacy;
                    paywallViewModel2 = paywallViewModel;
                    Template2Kt.Template2(legacy2, paywallViewModel2, null, composerStartRestartGroup, i2 & 126, 4);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
                case 3:
                    composerStartRestartGroup.startReplaceGroup(-820488066);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "201@8711L47");
                    Template3Kt.Template3(legacy, paywallViewModel, composerStartRestartGroup, i2 & 126);
                    composerStartRestartGroup.endReplaceGroup();
                    legacy2 = legacy;
                    paywallViewModel2 = paywallViewModel;
                    break;
                case 4:
                    composerStartRestartGroup.startReplaceGroup(-820485314);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "202@8797L47");
                    Template4Kt.Template4(legacy, paywallViewModel, composerStartRestartGroup, i2 & 126);
                    composerStartRestartGroup.endReplaceGroup();
                    legacy2 = legacy;
                    paywallViewModel2 = paywallViewModel;
                    break;
                case 5:
                    composerStartRestartGroup.startReplaceGroup(-820482562);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "203@8883L47");
                    Template5Kt.Template5(legacy, paywallViewModel, composerStartRestartGroup, i2 & 126);
                    composerStartRestartGroup.endReplaceGroup();
                    legacy2 = legacy;
                    paywallViewModel2 = paywallViewModel;
                    break;
                case 6:
                    composerStartRestartGroup.startReplaceGroup(-820479810);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "204@8969L47");
                    Template7Kt.Template7(legacy, paywallViewModel, composerStartRestartGroup, i2 & 126);
                    composerStartRestartGroup.endReplaceGroup();
                    legacy2 = legacy;
                    paywallViewModel2 = paywallViewModel;
                    break;
                default:
                    legacy2 = legacy;
                    paywallViewModel2 = paywallViewModel;
                    composerStartRestartGroup.startReplaceGroup(334980787);
                    composerStartRestartGroup.endReplaceGroup();
                    break;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            legacy2 = legacy;
            paywallViewModel2 = paywallViewModel;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.InternalPaywallKt.TemplatePaywall.1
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
                    InternalPaywallKt.TemplatePaywall(legacy2, paywallViewModel2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    public static final PaywallViewModel getPaywallViewModel(PaywallOptions options, Function1<? super CustomerInfo, Boolean> function1, Composer composer, int i, int i2) {
        CreationExtras.Empty defaultViewModelCreationExtras;
        Intrinsics.checkNotNullParameter(options, "options");
        composer.startReplaceGroup(-1725540891);
        ComposerKt.sourceInformation(composer, "C(getPaywallViewModel)214@9234L7,220@9502L11,221@9527L21,223@9625L17,215@9281L379:InternalPaywall.kt#ao8ymz");
        Function1<? super CustomerInfo, Boolean> function12 = (i2 & 2) != 0 ? null : function1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1725540891, i, -1, "com.revenuecat.purchases.ui.revenuecatui.getPaywallViewModel (InternalPaywall.kt:213)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context applicationContext = ((Context) objConsume).getApplicationContext();
        String strValueOf = String.valueOf(options.hashCode());
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        PaywallViewModelFactory paywallViewModelFactory = new PaywallViewModelFactory(PaywallResourceProviderKt.toResourceProvider(applicationContext), options, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable), DarkThemeKt.isSystemInDarkTheme(composer, 0), function12, HelperFunctionsKt.isInPreviewMode(composer, 0));
        composer.startReplaceableGroup(1729797275);
        ComposerKt.sourceInformation(composer, "CC(viewModel)P(3,2,1)*54@2502L7,64@2877L63:ViewModel.kt#3tja67");
        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, 6);
        if (current == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        if (current instanceof HasDefaultViewModelProviderFactory) {
            defaultViewModelCreationExtras = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
        } else {
            defaultViewModelCreationExtras = CreationExtras.Empty.INSTANCE;
        }
        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) Reflection.getOrCreateKotlinClass(PaywallViewModelImpl.class), current, strValueOf, paywallViewModelFactory, defaultViewModelCreationExtras, composer, 0, 0);
        composer.endReplaceableGroup();
        PaywallViewModelImpl paywallViewModelImpl = (PaywallViewModelImpl) viewModel;
        paywallViewModelImpl.updateOptions(options);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return paywallViewModelImpl;
    }

    private static final Context contextWithConfiguration(PaywallState.Loaded.Legacy legacy, Configuration configuration, Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 2083869389, "C(contextWithConfiguration)233@9890L7:InternalPaywall.kt#ao8ymz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2083869389, i, -1, "com.revenuecat.purchases.ui.revenuecatui.contextWithConfiguration (InternalPaywall.kt:232)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) objConsume;
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        if (contextCreateConfigurationContext != null) {
            context = contextCreateConfigurationContext;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return context;
    }

    private static final Configuration configurationWithOverriddenLocale(PaywallState.Loaded.Legacy legacy, Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 761546839, "C(configurationWithOverriddenLocale)242@10227L7:InternalPaywall.kt#ao8ymz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(761546839, i, -1, "com.revenuecat.purchases.ui.revenuecatui.configurationWithOverriddenLocale (InternalPaywall.kt:241)");
        }
        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localConfiguration);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Configuration configuration = new Configuration((Configuration) objConsume);
        configuration.setLocale(legacy.getTemplateConfiguration().getLocale());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return configuration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function2<PaywallAction.External, Continuation<? super Unit>, Object> rememberPaywallActionHandler(PaywallViewModel paywallViewModel, Composer composer, int i) {
        composer.startReplaceGroup(-1933557776);
        ComposerKt.sourceInformation(composer, "C(rememberPaywallActionHandler)250@10489L7,252@10560L2001:InternalPaywall.kt#ao8ymz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1933557776, i, -1, "com.revenuecat.purchases.ui.revenuecatui.rememberPaywallActionHandler (InternalPaywall.kt:249)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) objConsume;
        Activity activity = ContextExtensionsKt.getActivity(context);
        composer.startReplaceGroup(-1197214327);
        ComposerKt.sourceInformation(composer, "CC(remember):InternalPaywall.kt#9igjgp");
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(paywallViewModel)) || (i & 6) == 4;
        InternalPaywallKt$rememberPaywallActionHandler$1$1 internalPaywallKt$rememberPaywallActionHandler$1$1RememberedValue = composer.rememberedValue();
        if (z || internalPaywallKt$rememberPaywallActionHandler$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            internalPaywallKt$rememberPaywallActionHandler$1$1RememberedValue = new InternalPaywallKt$rememberPaywallActionHandler$1$1(paywallViewModel, activity, context, null);
            composer.updateRememberedValue(internalPaywallKt$rememberPaywallActionHandler$1$1RememberedValue);
        }
        Function2<PaywallAction.External, Continuation<? super Unit>, Object> function2 = (Function2) internalPaywallKt$rememberPaywallActionHandler$1$1RememberedValue;
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleUrlDestination(Context context, String str, ButtonComponent.UrlMethod urlMethod) {
        URLOpeningMethod uRLOpeningMethod;
        int i = WhenMappings.$EnumSwitchMapping$1[urlMethod.ordinal()];
        if (i == 1) {
            uRLOpeningMethod = URLOpeningMethod.IN_APP_BROWSER;
        } else if (i == 2) {
            uRLOpeningMethod = URLOpeningMethod.EXTERNAL_BROWSER;
        } else {
            if (i != 3) {
                if (i == 4) {
                    Logger.INSTANCE.e("Ignoring button click with unknown open method for URL: '" + str + "'. This is a bug in the SDK.");
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            uRLOpeningMethod = URLOpeningMethod.DEEP_LINK;
        }
        URLOpener.INSTANCE.openURL$revenuecatui_defaultsBc8Release(context, str, uRLOpeningMethod);
    }
}
