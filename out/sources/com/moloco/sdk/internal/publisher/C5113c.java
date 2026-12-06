package com.moloco.sdk.internal.publisher;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5113c {
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<t, Duration> f8806a;
    public final long b;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.c$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8807a;

        static {
            int[] iArr = new int[t.values().length];
            try {
                iArr[t.f8894a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[t.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[t.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[t.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[t.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[t.g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[t.f.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f8807a = iArr;
        }
    }

    public /* synthetic */ C5113c(Map map, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, j);
    }

    public final Map<t, Duration> a() {
        return this.f8806a;
    }

    public final long b() {
        return this.b;
    }

    public final Map<t, Duration> c() {
        return this.f8806a;
    }

    public final long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5113c)) {
            return false;
        }
        C5113c c5113c = (C5113c) obj;
        return Intrinsics.areEqual(this.f8806a, c5113c.f8806a) && Duration.m16396equalsimpl0(this.b, c5113c.b);
    }

    public int hashCode() {
        return (this.f8806a.hashCode() * 31) + Duration.m16412hashCodeimpl(this.b);
    }

    public String toString() {
        return "AdCreatorConfiguration(adTimeouts=" + this.f8806a + ", defaultTimeoutDuration=" + ((Object) Duration.m16431toStringimpl(this.b)) + ')';
    }

    public C5113c(Map<t, Duration> adTimeouts, long j) {
        Intrinsics.checkNotNullParameter(adTimeouts, "adTimeouts");
        this.f8806a = adTimeouts;
        this.b = j;
    }

    public final C5113c a(Map<t, Duration> adTimeouts, long j) {
        Intrinsics.checkNotNullParameter(adTimeouts, "adTimeouts");
        return new C5113c(adTimeouts, j, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C5113c a(C5113c c5113c, Map map, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            map = c5113c.f8806a;
        }
        if ((i & 2) != 0) {
            j = c5113c.b;
        }
        return c5113c.a(map, j);
    }

    public /* synthetic */ C5113c(Map map, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long duration;
        if ((i & 1) != 0) {
            t[] tVarArrValues = t.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(tVarArrValues.length), 16));
            for (t tVar : tVarArrValues) {
                switch (a.f8807a[tVar.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        duration = DurationKt.toDuration(5, DurationUnit.SECONDS);
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        duration = DurationKt.toDuration(15, DurationUnit.SECONDS);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                linkedHashMap.put(tVar, Duration.m16389boximpl(duration));
            }
            map = linkedHashMap;
        }
        this(map, (i & 2) != 0 ? DurationKt.toDuration(5, DurationUnit.SECONDS) : j, null);
    }
}
