package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes14.dex */
public final class B {

    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ViewTreeObserver f9364a;
        public final /* synthetic */ View.OnLayoutChangeListener b;
        public final /* synthetic */ ViewTreeObserver.OnScrollChangedListener c;
        public final /* synthetic */ View d;
        public final /* synthetic */ int[] e;
        public final /* synthetic */ a.AbstractC1650a.c.EnumC1652a f;
        public final /* synthetic */ Ref.ObjectRef<a.AbstractC1650a.c> g;
        public final /* synthetic */ Function1<a.AbstractC1650a.c, Unit> h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(View.OnLayoutChangeListener onLayoutChangeListener, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, View view, int[] iArr, a.AbstractC1650a.c.EnumC1652a enumC1652a, Ref.ObjectRef<a.AbstractC1650a.c> objectRef, Function1<? super a.AbstractC1650a.c, Unit> function1) {
            this.b = onLayoutChangeListener;
            this.c = onScrollChangedListener;
            this.d = view;
            this.e = iArr;
            this.f = enumC1652a;
            this.g = objectRef;
            this.h = function1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            v.addOnLayoutChangeListener(this.b);
            ViewTreeObserver viewTreeObserver = v.getViewTreeObserver();
            ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.c;
            this.f9364a = viewTreeObserver;
            viewTreeObserver.addOnScrollChangedListener(onScrollChangedListener);
            B.c(this.d, this.e, this.f, this.g, this.h);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            v.removeOnLayoutChangeListener(this.b);
            ViewTreeObserver viewTreeObserver = this.f9364a;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    viewTreeObserver = null;
                }
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnScrollChangedListener(this.c);
                }
            }
            this.f9364a = null;
        }
    }

    public static final Unit a(Modifier modifier, a.AbstractC1650a.c.EnumC1652a enumC1652a, Function1 function1, Function3 function3, int i, int i2, Composer composer, int i3) {
        a(modifier, enumC1652a, function1, function3, composer, i | 1, i2);
        return Unit.INSTANCE;
    }

    public static final void b(View view, int[] iArr, a.AbstractC1650a.c.EnumC1652a enumC1652a, Ref.ObjectRef objectRef, Function1 function1) {
        c(view, iArr, enumC1652a, objectRef, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void c(View view, int[] iArr, a.AbstractC1650a.c.EnumC1652a enumC1652a, Ref.ObjectRef<a.AbstractC1650a.c> objectRef, Function1<? super a.AbstractC1650a.c, Unit> function1) {
        float f = view.getResources().getDisplayMetrics().density;
        view.getLocationOnScreen(iArr);
        ?? cVar = new a.AbstractC1650a.c(enumC1652a, new a.AbstractC1650a.f(iArr[0] / f, iArr[1] / f), new a.AbstractC1650a.g(view.getWidth() / f, view.getHeight() / f));
        if (!com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.c.f9424a.a((a.AbstractC1650a.c) cVar) || Intrinsics.areEqual((Object) cVar, objectRef.element)) {
            return;
        }
        objectRef.element = cVar;
        function1.invoke(cVar);
    }

    public static final void a(Modifier modifier, final a.AbstractC1650a.c.EnumC1652a buttonType, final Function1<? super a.AbstractC1650a.c, Unit> onButtonRendered, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1040306081);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(buttonType) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(onButtonRendered) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(content) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1040306081, i3, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.TrackableButton (TrackableButton.kt:27)");
            }
            composerStartRestartGroup.startReplaceableGroup(-334646762);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.b.a(buttonType), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            a.AbstractC1650a.c cVarA = a(mutableState);
            composerStartRestartGroup.startReplaceableGroup(-334642210);
            boolean zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(onButtonRendered);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.B$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return B.a(onButtonRendered, mutableState, (a.AbstractC1650a.c) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            content.invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.modifiers.a.a(modifier, cVarA, (Function1<? super a.AbstractC1650a.c, Unit>) objRememberedValue2), composerStartRestartGroup, Integer.valueOf((i3 >> 6) & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.B$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return B.a(modifier2, buttonType, onButtonRendered, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit a(Function1 function1, MutableState mutableState, a.AbstractC1650a.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        a(mutableState, it);
        function1.invoke(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c] */
    public static final void a(final View view, final a.AbstractC1650a.c.EnumC1652a buttonType, final Function1<? super a.AbstractC1650a.c, Unit> onButtonRendered) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(onButtonRendered, "onButtonRendered");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.b.a(buttonType);
        final int[] iArr = new int[2];
        a aVar = new a(new View.OnLayoutChangeListener() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.B$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                B.a(view, iArr, buttonType, objectRef, onButtonRendered, view2, i, i2, i3, i4, i5, i6, i7, i8);
            }
        }, new ViewTreeObserver.OnScrollChangedListener() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.B$$ExternalSyntheticLambda3
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                B.b(view, iArr, buttonType, objectRef, onButtonRendered);
            }
        }, view, iArr, buttonType, objectRef, onButtonRendered);
        view.addOnAttachStateChangeListener(aVar);
        if (view.isAttachedToWindow()) {
            aVar.onViewAttachedToWindow(view);
        }
    }

    public static final void a(View view, int[] iArr, a.AbstractC1650a.c.EnumC1652a enumC1652a, Ref.ObjectRef objectRef, Function1 function1, View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        c(view, iArr, enumC1652a, objectRef, function1);
    }

    public static final a.AbstractC1650a.c a(MutableState<a.AbstractC1650a.c> mutableState) {
        return mutableState.getValue();
    }

    public static final void a(MutableState<a.AbstractC1650a.c> mutableState, a.AbstractC1650a.c cVar) {
        mutableState.setValue(cVar);
    }
}
