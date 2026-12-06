package com.revenuecat.purchases.ui.revenuecatui.components.pkg;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.revenuecat.purchases.ui.revenuecatui.components.stack.StackComponentViewKt;
import com.revenuecat.purchases.ui.revenuecatui.components.style.PackageComponentStyle;
import com.revenuecat.purchases.ui.revenuecatui.components.style.StackComponentStyle;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallState;
import com.revenuecat.purchases.ui.revenuecatui.extensions.ModifierExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"PackageComponentView", "", "style", "Lcom/revenuecat/purchases/ui/revenuecatui/components/style/PackageComponentStyle;", "state", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components;", "clickHandler", "Lkotlin/Function2;", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction;", "Lkotlin/coroutines/Continuation;", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/revenuecat/purchases/ui/revenuecatui/components/style/PackageComponentStyle;Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "revenuecatui_defaultsBc8Release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final /* synthetic */ class PackageComponentViewKt {
    /* JADX WARN: Removed duplicated region for block: B:50:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void PackageComponentView(final PackageComponentStyle style, final PaywallState.Loaded.Components state, final Function2 clickHandler, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean zChangedInstance;
        PackageComponentViewKt$PackageComponentView$1$1 packageComponentViewKt$PackageComponentView$1$1RememberedValue;
        boolean z;
        Object objRememberedValue;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2117109345);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PackageComponentView)P(3,2)24@932L196,28@1190L188,21@823L562:PackageComponentView.kt#axw9sz");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(style) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(state) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(clickHandler) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i4 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2117109345, i3, -1, "com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentView (PackageComponentView.kt:20)");
                }
                StackComponentStyle stackComponentStyle = style.getStackComponentStyle();
                composerStartRestartGroup.startReplaceGroup(-1617526607);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PackageComponentView.kt#9igjgp");
                int i5 = i3 & 14;
                zChangedInstance = (i5 != 4) | composerStartRestartGroup.changedInstance(clickHandler);
                packageComponentViewKt$PackageComponentView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || packageComponentViewKt$PackageComponentView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    packageComponentViewKt$PackageComponentView$1$1RememberedValue = new PackageComponentViewKt$PackageComponentView$1$1(style, clickHandler, null);
                    composerStartRestartGroup.updateRememberedValue(packageComponentViewKt$PackageComponentView$1$1RememberedValue);
                }
                Function2 function2 = (Function2) packageComponentViewKt$PackageComponentView$1$1RememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                boolean zIsSelectable = style.isSelectable();
                composerStartRestartGroup.startReplaceGroup(-1617518359);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PackageComponentView.kt#9igjgp");
                int i6 = i3 & 112;
                z = (i6 != 32) | (i5 != 4);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = (Function1) new Function1<Modifier, Modifier>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt$PackageComponentView$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Modifier invoke(Modifier conditional) {
                            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
                            PaywallState.Loaded.Components.SelectedPackageInfo selectedPackageInfo = state.getSelectedPackageInfo();
                            boolean z2 = !Intrinsics.areEqual(selectedPackageInfo != null ? selectedPackageInfo.getUniqueId() : null, style.getUniqueId());
                            final PaywallState.Loaded.Components components = state;
                            final PackageComponentStyle packageComponentStyle = style;
                            return ClickableKt.m632clickableXHw0xAI$default(conditional, z2, null, null, new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt$PackageComponentView$2$1.1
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
                                    components.update(packageComponentStyle.getUniqueId());
                                }
                            }, 6, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                StackComponentViewKt.StackComponentView(stackComponentStyle, state, function2, ModifierExtensionsKt.conditional(modifier4, zIsSelectable, (Function1) objRememberedValue), 0.0f, composerStartRestartGroup, i6, 16);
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt.PackageComponentView.3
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

                    public final void invoke(Composer composer2, int i7) {
                        PackageComponentViewKt.PackageComponentView(style, state, clickHandler, modifier3, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
                return;
            }
            return;
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) == 1170) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            StackComponentStyle stackComponentStyle2 = style.getStackComponentStyle();
            composerStartRestartGroup.startReplaceGroup(-1617526607);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PackageComponentView.kt#9igjgp");
            int i52 = i3 & 14;
            zChangedInstance = (i52 != 4) | composerStartRestartGroup.changedInstance(clickHandler);
            packageComponentViewKt$PackageComponentView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                packageComponentViewKt$PackageComponentView$1$1RememberedValue = new PackageComponentViewKt$PackageComponentView$1$1(style, clickHandler, null);
                composerStartRestartGroup.updateRememberedValue(packageComponentViewKt$PackageComponentView$1$1RememberedValue);
                Function2 function22 = (Function2) packageComponentViewKt$PackageComponentView$1$1RememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                boolean zIsSelectable2 = style.isSelectable();
                composerStartRestartGroup.startReplaceGroup(-1617518359);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PackageComponentView.kt#9igjgp");
                int i62 = i3 & 112;
                z = (i62 != 32) | (i52 != 4);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = (Function1) new Function1<Modifier, Modifier>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt$PackageComponentView$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Modifier invoke(Modifier conditional) {
                            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
                            PaywallState.Loaded.Components.SelectedPackageInfo selectedPackageInfo = state.getSelectedPackageInfo();
                            boolean z2 = !Intrinsics.areEqual(selectedPackageInfo != null ? selectedPackageInfo.getUniqueId() : null, style.getUniqueId());
                            final PaywallState.Loaded.Components components = state;
                            final PackageComponentStyle packageComponentStyle = style;
                            return ClickableKt.m632clickableXHw0xAI$default(conditional, z2, null, null, new Function0<Unit>() { // from class: com.revenuecat.purchases.ui.revenuecatui.components.pkg.PackageComponentViewKt$PackageComponentView$2$1.1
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
                                    components.update(packageComponentStyle.getUniqueId());
                                }
                            }, 6, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    composerStartRestartGroup.endReplaceGroup();
                    StackComponentViewKt.StackComponentView(stackComponentStyle2, state, function22, ModifierExtensionsKt.conditional(modifier4, zIsSelectable2, (Function1) objRememberedValue), 0.0f, composerStartRestartGroup, i62, 16);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = modifier4;
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }
}
