package io.bidmachine.rendering.internal.meanbackground;

import io.bidmachine.util.ColorUtils;
import io.bidmachine.util.ColorUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f11071a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Integer f11072a;
        private final float b;
        private final float c;
        private final float d;

        public a(Integer num, float f, float f2, float f3) {
            this.f11072a = num;
            this.b = f;
            this.c = f2;
            this.d = f3;
        }

        public final float a() {
            return this.b;
        }

        public final Integer b() {
            return this.f11072a;
        }

        public final float c() {
            return this.d;
        }

        public final float d() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f11072a, aVar.f11072a) && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0;
        }

        public int hashCode() {
            Integer num = this.f11072a;
            return ((((((num == null ? 0 : num.hashCode()) * 31) + Float.hashCode(this.b)) * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d);
        }

        public String toString() {
            return "Config(backgroundColor=" + this.f11072a + ", alphaThreshold=" + this.b + ", tolerance=" + this.c + ", brightnessThreshold=" + this.d + ')';
        }
    }

    public c(a config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f11071a = config;
    }

    public final boolean a(int i, boolean z) {
        if (z && this.f11071a.b() == null) {
            if (ColorUtilsKt.alphaToRatio$default(i, 0.0f, 1, null) <= this.f11071a.a()) {
                return false;
            }
        } else if (this.f11071a.b() != null) {
            if (ColorUtils.INSTANCE.dist(i, this.f11071a.b().intValue()) <= this.f11071a.d()) {
                return false;
            }
        } else if (ColorUtilsKt.brightness(i) < this.f11071a.c()) {
            return false;
        }
        return true;
    }
}
