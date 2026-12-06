package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.cq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC4397cq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f6384a;
    public final ArrayList b;
    public final ArrayList c;
    public final WeakReference d;

    public RunnableC4397cq(AbstractC4509gq visibilityTracker, AtomicBoolean isPaused) {
        Intrinsics.checkNotNullParameter(visibilityTracker, "visibilityTracker");
        Intrinsics.checkNotNullParameter(isPaused, "isPaused");
        this.f6384a = isPaused;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new WeakReference(visibilityTracker);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        if (this.f6384a.get()) {
            String str = "runnable is pause " + this;
            return;
        }
        AbstractC4509gq abstractC4509gq = (AbstractC4509gq) this.d.get();
        if (abstractC4509gq != null) {
            abstractC4509gq.j = false;
            for (Map.Entry entry : abstractC4509gq.f6458a.entrySet()) {
                View view = (View) entry.getKey();
                C4453eq c4453eq = (C4453eq) entry.getValue();
                int i = c4453eq.f6421a;
                View view2 = c4453eq.c;
                byte b = abstractC4509gq.c;
                boolean z = true;
                if (b == 1) {
                    Q7 q7 = T7.k;
                    if (q7.b(view2, view, i) && q7.a(view, view, i)) {
                        this.b.add(view);
                    } else {
                        this.c.add(view);
                    }
                } else if (b == 2) {
                    String str2 = "viewability type PIXEL " + this;
                    Q7 q72 = T7.k;
                    Intrinsics.checkNotNull(q72, "null cannot be cast to non-null type com.inmobi.ads.viewability.inmobi.HtmlPollingVisibilityTracker.HtmlVisibilityChecker");
                    boolean zB = q72.b(view2, view, i);
                    boolean zA = q72.a(view, view, i);
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (view instanceof Ej) {
                        Rect rect = new Rect();
                        if (view.getGlobalVisibleRect(rect)) {
                            Ej ej = (Ej) view;
                            int[] iArr = new int[2];
                            ej.getLocationInWindow(iArr);
                            int[] viewableFrameArray = ej.getViewableFrameArray();
                            int i2 = iArr[0] + (viewableFrameArray != null ? viewableFrameArray[0] : 0);
                            int i3 = iArr[1] + (viewableFrameArray != null ? viewableFrameArray[1] : 0);
                            if (rect.intersect(new Rect(i2, i3, i2 + (viewableFrameArray != null ? viewableFrameArray[2] : 0), (viewableFrameArray != null ? viewableFrameArray[3] : 0) + i3))) {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(ej.getWidth(), ej.getHeight(), Bitmap.Config.ARGB_8888);
                                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, new Paint());
                                ej.draw(canvas);
                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, AbstractC4487g4.b(ej.getWidth() / AbstractC4601k6.b()), AbstractC4487g4.b(ej.getHeight() / AbstractC4601k6.b()), true);
                                Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                                int[] viewableFrameArray2 = ej.getViewableFrameArray();
                                int iMin = Math.min(bitmapCreateScaledBitmap.getWidth(), viewableFrameArray2 != null ? viewableFrameArray2[0] : 0);
                                int iMin2 = Math.min(bitmapCreateScaledBitmap.getHeight(), viewableFrameArray2 != null ? viewableFrameArray2[1] : 0);
                                int iMin3 = Math.min(viewableFrameArray2 != null ? viewableFrameArray2[2] : 0, bitmapCreateScaledBitmap.getWidth() - iMin);
                                int iMin4 = Math.min(viewableFrameArray2 != null ? viewableFrameArray2[3] : 0, bitmapCreateScaledBitmap.getHeight() - iMin2);
                                Bitmap bitmapCreateBitmap2 = (iMin3 <= 0 || iMin4 <= 0) ? null : Bitmap.createBitmap(bitmapCreateScaledBitmap, iMin, iMin2, iMin3, iMin4);
                                if (bitmapCreateBitmap2 != null) {
                                    int height = bitmapCreateBitmap2.getHeight() * bitmapCreateBitmap2.getWidth();
                                    int[] iArr2 = new int[height];
                                    bitmapCreateBitmap2.getPixels(iArr2, 0, bitmapCreateBitmap2.getWidth(), 0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight());
                                    int i4 = 0;
                                    for (int i5 = 0; i5 < height; i5++) {
                                        int i6 = iArr2[i5];
                                        if (i6 > -16777216 && i6 < 0 && (i4 = i4 + 1) >= ej.getMinimumPixelsPainted()) {
                                            break;
                                        }
                                    }
                                    z = false;
                                    String str3 = zB + ServerSentEventKt.SPACE + zA + ServerSentEventKt.SPACE + z;
                                    if (!zB) {
                                    }
                                    this.c.add(view);
                                }
                            }
                        }
                    } else {
                        z = false;
                        String str32 = zB + ServerSentEventKt.SPACE + zA + ServerSentEventKt.SPACE + z;
                        if (!zB && zA && z) {
                            this.b.add(view);
                        } else {
                            this.c.add(view);
                        }
                    }
                } else {
                    Q7 q73 = T7.k;
                    if (q73.b(view2, view, i) && q73.a(view, view, i)) {
                        this.b.add(view);
                    } else {
                        this.c.add(view);
                    }
                }
            }
        }
        InterfaceC4424dq interfaceC4424dq = abstractC4509gq != null ? abstractC4509gq.h : null;
        if (interfaceC4424dq != null) {
            interfaceC4424dq.a(this.b, this.c);
        }
        this.b.clear();
        this.c.clear();
        if (abstractC4509gq != null) {
            abstractC4509gq.d();
        }
    }
}
