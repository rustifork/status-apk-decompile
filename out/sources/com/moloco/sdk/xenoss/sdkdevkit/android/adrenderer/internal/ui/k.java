package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.ViewCompat;
import coil.Coil;
import coil.ImageLoader;
import coil.compose.SingletonAsyncImageKt;
import coil.request.ImageRequest;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.service_locator.a;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f9396a = new AtomicBoolean(false);

    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f9397a;
        public final /* synthetic */ ImageView b;
        public final /* synthetic */ String c;

        public a(View view, ImageView imageView, String str) {
            this.f9397a = view;
            this.b = imageView;
            this.c = str;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f9397a.removeOnAttachStateChangeListener(this);
            boolean zIsHardwareAccelerated = this.b.isHardwareAccelerated();
            if (!zIsHardwareAccelerated) {
                k.b();
            }
            ImageView imageView = this.b;
            ImageLoader imageLoader = Coil.imageLoader(imageView.getContext());
            ImageRequest.Builder builderTarget = new ImageRequest.Builder(imageView.getContext()).data(this.c).target(imageView);
            builderTarget.allowHardware(zIsHardwareAccelerated);
            imageLoader.enqueue(builderTarget.build());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    public static final Unit a(String str, ContentScale contentScale, Modifier modifier, int i, Composer composer, int i2) {
        a(str, contentScale, modifier, composer, i | 1);
        return Unit.INSTANCE;
    }

    public static final void b() {
        if (f9396a.compareAndSet(false, true)) {
            com.moloco.sdk.internal.services.x xVarB = a.e.f9078a.l().b();
            MetricsRecorder.INSTANCE.withNoMediation().recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.b0.c()).withTag("manufacturer", xVarB.t()).withTag(DeviceRequestsHelper.DEVICE_INFO_MODEL, xVarB.v()).withTag("os_version", xVarB.x()).withTag("api_level", String.valueOf(xVarB.n())));
        }
    }

    public static final void a(final String str, final ContentScale contentScale, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(contentScale, "contentScale");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(481470006);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(contentScale) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(481470006, i2, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.CoilAsyncImage (CoilAsyncImage.kt:35)");
            }
            final boolean zIsHardwareAccelerated = ((View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView())).isHardwareAccelerated();
            composerStartRestartGroup.startReplaceableGroup(313993790);
            boolean zChanged = composerStartRestartGroup.changed(zIsHardwareAccelerated);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.k$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return k.a(zIsHardwareAccelerated);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            EffectsKt.SideEffect((Function0) objRememberedValue, composerStartRestartGroup, 0);
            SingletonAsyncImageKt.m9151AsyncImage3HmZ8SU(new ImageRequest.Builder((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())).data(str).allowHardware(zIsHardwareAccelerated).build(), null, modifier, null, null, null, contentScale, 0.0f, null, 0, composerStartRestartGroup, (i2 & 896) | 48 | ((i2 << 15) & 3670016), 952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.k$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k.a(str, contentScale, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit a(boolean z) {
        if (!z) {
            b();
        }
        return Unit.INSTANCE;
    }

    public static final void a(ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str != null) {
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageLoader imageLoader = Coil.imageLoader(context);
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            imageLoader.enqueue(new ImageRequest.Builder(context2).data(str).build());
        }
        if (ViewCompat.isAttachedToWindow(imageView)) {
            boolean zIsHardwareAccelerated = imageView.isHardwareAccelerated();
            if (!zIsHardwareAccelerated) {
                b();
            }
            ImageLoader imageLoader2 = Coil.imageLoader(imageView.getContext());
            ImageRequest.Builder builderTarget = new ImageRequest.Builder(imageView.getContext()).data(str).target(imageView);
            builderTarget.allowHardware(zIsHardwareAccelerated);
            imageLoader2.enqueue(builderTarget.build());
            return;
        }
        imageView.addOnAttachStateChangeListener(new a(imageView, imageView, str));
    }
}
