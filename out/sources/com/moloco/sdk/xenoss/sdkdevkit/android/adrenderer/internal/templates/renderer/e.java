package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.webkit.WebView;
import com.moloco.sdk.internal.MolocoLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes14.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f9336a = new e();
    public static final String b = "WebViewRenderingChecker";
    public static final int c = 10;
    public static final int d = 200;
    public static final int e = 0;

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.WebViewRenderingChecker", f = "WebViewRenderingChecker.kt", i = {0}, l = {34}, m = "isMostlyBlack", n = {"bitmap"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9337a;
        public /* synthetic */ Object b;
        public int d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return e.this.a(null, 0.0f, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.WebViewRenderingChecker$isMostlyBlack$2", f = "WebViewRenderingChecker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9338a;
        public final /* synthetic */ Bitmap b;
        public final /* synthetic */ float c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, float f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = bitmap;
            this.c = f;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f9338a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(e.f9336a.a(this.b) >= this.c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(WebView webView, float f, Continuation<? super Boolean> continuation) throws Throwable {
        a aVar;
        Throwable th;
        Bitmap bitmap;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int width = webView.getWidth();
            int height = webView.getHeight();
            if (width <= 0 || height <= 0) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, b, "Skipping rendering check: WebView has zero size (" + width + 'x' + height + ')', null, false, 12, null);
                return Boxing.boxBoolean(false);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            try {
                webView.draw(new Canvas(bitmapCreateBitmap));
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                b bVar = new b(bitmapCreateBitmap, f, null);
                aVar.f9337a = bitmapCreateBitmap;
                aVar.d = 1;
                Object objWithContext = BuildersKt.withContext(coroutineDispatcher, bVar, aVar);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithContext;
                bitmap = bitmapCreateBitmap;
            } catch (Throwable th2) {
                th = th2;
                bitmap = bitmapCreateBitmap;
                bitmap.recycle();
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = (Bitmap) aVar.f9337a;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                bitmap.recycle();
                throw th;
            }
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        bitmap.recycle();
        return Boxing.boxBoolean(zBooleanValue);
    }

    public static /* synthetic */ Object a(e eVar, WebView webView, float f, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.9f;
        }
        return eVar.a(webView, f, continuation);
    }

    public final float a(Bitmap bitmap) {
        int width = bitmap.getWidth() * bitmap.getHeight();
        int[] iArr = new int[width];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < width; i4++) {
            int i5 = iArr[i4];
            int iAlpha = Color.alpha(i5);
            boolean z = iAlpha >= 200;
            if (z) {
                i2++;
            } else if (iAlpha < 50) {
                i3++;
            }
            if (z && Color.red(i5) < 10 && Color.green(i5) < 10 && Color.blue(i5) < 10) {
                i++;
            }
        }
        float f = i / width;
        MolocoLogger.info$default(MolocoLogger.INSTANCE, b, "Pixel breakdown: total=" + width + ", opaque=" + i2 + ", transparent=" + i3 + ", opaqueBlack=" + i + ", opaqueBlackRatio=" + f, null, false, 12, null);
        return f;
    }
}
