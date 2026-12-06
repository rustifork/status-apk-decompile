package io.bidmachine.rendering.internal.meanbackground;

import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
public interface d {

    public static final class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11073a;

        public a(int i) {
            this.f11073a = i;
        }

        public int a() {
            return this.f11073a;
        }

        @Override // io.bidmachine.rendering.internal.meanbackground.d
        public int a(int i, int i2, int i3) {
            return RangesKt.coerceIn((int) (i3 * (Math.min(i, i2) / a())), 1, Math.max(1, i3));
        }
    }

    int a(int i, int i2, int i3);
}
