package io.bidmachine.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public enum y {
    STRICT(0),
    MODERATE(1),
    OPEN(2);

    public static final a b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10857a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final y a(Integer num) {
            for (y yVar : y.values()) {
                int iB = yVar.b();
                if (num != null && iB == num.intValue()) {
                    return yVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    y(int i) {
        this.f10857a = i;
    }

    public final int b() {
        return this.f10857a;
    }

    public static final y a(Integer num) {
        return b.a(num);
    }
}
