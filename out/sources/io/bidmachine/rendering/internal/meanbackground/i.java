package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import io.bidmachine.util.BitmapUtils;
import io.bidmachine.util.ColorUtils;
import io.bidmachine.util.MathUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f11088a;
    private final m b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11089a;
        private final int b;
        private final int c;
        private final int d;
        private final InterfaceC1829a e;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.i$a$a, reason: collision with other inner class name */
        public interface InterfaceC1829a {

            /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.i$a$a$a, reason: collision with other inner class name */
            public static final class C1830a implements InterfaceC1829a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C1830a f11090a = new C1830a();

                private C1830a() {
                }

                @Override // io.bidmachine.rendering.internal.meanbackground.i.a.InterfaceC1829a
                public int a(int i, int i2, int i3, int i4, int i5) {
                    return MathKt.roundToInt(MathUtils.lerp(i4, i5, (i * i2) / (i3 * i3)));
                }
            }

            int a(int i, int i2, int i3, int i4, int i5);
        }

        public a(int i, int i2, int i3, int i4, InterfaceC1829a samplingStrategy) {
            Intrinsics.checkNotNullParameter(samplingStrategy, "samplingStrategy");
            this.f11089a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = samplingStrategy;
        }

        public final int a() {
            return this.f11089a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11089a == aVar.f11089a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e);
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.f11089a) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + Integer.hashCode(this.d)) * 31) + this.e.hashCode();
        }

        public String toString() {
            return "Config(defaultColor=" + this.f11089a + ", maxDimensionPx=" + this.b + ", minSampleStepPx=" + this.c + ", maxSampleStepPx=" + this.d + ", samplingStrategy=" + this.e + ')';
        }

        public final int a(Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            return this.e.a(rect.width(), rect.height(), this.b, this.c, this.d);
        }
    }

    public i(a config, m pixelsExtractor) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pixelsExtractor, "pixelsExtractor");
        this.f11088a = config;
        this.b = pixelsExtractor;
    }

    public final int a(Bitmap bitmap, Rect rect) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Rect rectClampRect = BitmapUtils.INSTANCE.clampRect(bitmap, rect);
        if (rectClampRect == null) {
            return this.f11088a.a();
        }
        return ColorUtils.INSTANCE.avg(this.b.a(bitmap, rectClampRect), bitmap.hasAlpha(), this.f11088a.a(rectClampRect));
    }
}
