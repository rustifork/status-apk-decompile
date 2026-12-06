package com.moloco.sdk.xenoss.sdkdevkit.android.core.services;

import io.bidmachine.iab.vast.tags.VastTagName;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public interface a {

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC1650a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f9832a = 0;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$a, reason: collision with other inner class name */
        public static final class C1651a extends AbstractC1650a {
            public static final C1651a b = new C1651a();
            public static final int c = 0;

            public C1651a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$b */
        public static final class b extends AbstractC1650a {
            public static final int c = 0;
            public final long b;

            public b(long j) {
                super(null);
                this.b = j;
            }

            public final long a() {
                return this.b;
            }

            public final long b() {
                return this.b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.b == ((b) obj).b;
            }

            public int hashCode() {
                return Long.hashCode(this.b);
            }

            public String toString() {
                return "AppForeground(lastBgTimestamp=" + this.b + ')';
            }

            public final b a(long j) {
                return new b(j);
            }

            public static /* synthetic */ b a(b bVar, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = bVar.b;
                }
                return bVar.a(j);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c */
        public static final class c {
            public static final int d = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final EnumC1652a f9833a;
            public final f b;
            public final g c;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a, reason: collision with other inner class name */
            public static final class EnumC1652a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final EnumC1652a f9834a = new EnumC1652a("NONE", 0);
                public static final EnumC1652a b = new EnumC1652a("CLOSE", 1);
                public static final EnumC1652a c = new EnumC1652a("SKIP", 2);
                public static final EnumC1652a d = new EnumC1652a("SKIP_DEC", 3);
                public static final EnumC1652a e = new EnumC1652a("MUTE", 4);
                public static final EnumC1652a f = new EnumC1652a("UNMUTE", 5);
                public static final EnumC1652a g = new EnumC1652a(VastTagName.CTA, 6);
                public static final EnumC1652a h = new EnumC1652a("REPLAY", 7);
                public static final EnumC1652a i = new EnumC1652a("AD_BADGE", 8);
                public static final /* synthetic */ EnumC1652a[] j;
                public static final /* synthetic */ EnumEntries k;

                static {
                    EnumC1652a[] enumC1652aArrA = a();
                    j = enumC1652aArrA;
                    k = EnumEntriesKt.enumEntries(enumC1652aArrA);
                }

                public EnumC1652a(String str, int i2) {
                }

                public static final /* synthetic */ EnumC1652a[] a() {
                    return new EnumC1652a[]{f9834a, b, c, d, e, f, g, h, i};
                }

                public static EnumEntries<EnumC1652a> b() {
                    return k;
                }

                public static EnumC1652a valueOf(String str) {
                    return (EnumC1652a) Enum.valueOf(EnumC1652a.class, str);
                }

                public static EnumC1652a[] values() {
                    return (EnumC1652a[]) j.clone();
                }
            }

            public c(EnumC1652a buttonType, f position, g size) {
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                Intrinsics.checkNotNullParameter(position, "position");
                Intrinsics.checkNotNullParameter(size, "size");
                this.f9833a = buttonType;
                this.b = position;
                this.c = size;
            }

            public final EnumC1652a a() {
                return this.f9833a;
            }

            public final f b() {
                return this.b;
            }

            public final g c() {
                return this.c;
            }

            public final EnumC1652a d() {
                return this.f9833a;
            }

            public final f e() {
                return this.b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return this.f9833a == cVar.f9833a && Intrinsics.areEqual(this.b, cVar.b) && Intrinsics.areEqual(this.c, cVar.c);
            }

            public final g f() {
                return this.c;
            }

            public int hashCode() {
                return (((this.f9833a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
            }

            public String toString() {
                return "Button(buttonType=" + this.f9833a + ", position=" + this.b + ", size=" + this.c + ')';
            }

            public final c a(EnumC1652a buttonType, f position, g size) {
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                Intrinsics.checkNotNullParameter(position, "position");
                Intrinsics.checkNotNullParameter(size, "size");
                return new c(buttonType, position, size);
            }

            public static /* synthetic */ c a(c cVar, EnumC1652a enumC1652a, f fVar, g gVar, int i, Object obj) {
                if ((i & 1) != 0) {
                    enumC1652a = cVar.f9833a;
                }
                if ((i & 2) != 0) {
                    fVar = cVar.b;
                }
                if ((i & 4) != 0) {
                    gVar = cVar.c;
                }
                return cVar.a(enumC1652a, fVar, gVar);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$e */
        public static final class e extends AbstractC1650a {
            public static final e b = new e();
            public static final int c = 0;

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$f */
        public static final class f {
            public static final int c = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final float f9835a;
            public final float b;

            public f(float f, float f2) {
                this.f9835a = f;
                this.b = f2;
            }

            public final float a() {
                return this.f9835a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.f9835a;
            }

            public final float d() {
                return this.b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return Float.compare(this.f9835a, fVar.f9835a) == 0 && Float.compare(this.b, fVar.b) == 0;
            }

            public int hashCode() {
                return (Float.hashCode(this.f9835a) * 31) + Float.hashCode(this.b);
            }

            public String toString() {
                return "Position(topLeftXDp=" + this.f9835a + ", topLeftYDp=" + this.b + ')';
            }

            public final f a(float f, float f2) {
                return new f(f, f2);
            }

            public static /* synthetic */ f a(f fVar, float f, float f2, int i, Object obj) {
                if ((i & 1) != 0) {
                    f = fVar.f9835a;
                }
                if ((i & 2) != 0) {
                    f2 = fVar.b;
                }
                return fVar.a(f, f2);
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$g */
        public static final class g {
            public static final int c = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final float f9836a;
            public final float b;

            public g(float f, float f2) {
                this.f9836a = f;
                this.b = f2;
            }

            public final float a() {
                return this.f9836a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.b;
            }

            public final float d() {
                return this.f9836a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar = (g) obj;
                return Float.compare(this.f9836a, gVar.f9836a) == 0 && Float.compare(this.b, gVar.b) == 0;
            }

            public int hashCode() {
                return (Float.hashCode(this.f9836a) * 31) + Float.hashCode(this.b);
            }

            public String toString() {
                return "Size(widthDp=" + this.f9836a + ", heightDp=" + this.b + ')';
            }

            public final g a(float f, float f2) {
                return new g(f, f2);
            }

            public static /* synthetic */ g a(g gVar, float f, float f2, int i, Object obj) {
                if ((i & 1) != 0) {
                    f = gVar.f9836a;
                }
                if ((i & 2) != 0) {
                    f2 = gVar.b;
                }
                return gVar.a(f, f2);
            }
        }

        public /* synthetic */ AbstractC1650a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$d */
        public static final class d extends AbstractC1650a {
            public static final int f = 8;
            public final f b;
            public final f c;
            public final g d;
            public final List<c> e;

            public /* synthetic */ d(f fVar, f fVar2, g gVar, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(fVar, (i & 2) != 0 ? null : fVar2, (i & 4) != 0 ? null : gVar, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
            }

            public final List<c> a() {
                return this.e;
            }

            public final f b() {
                return this.b;
            }

            public final f c() {
                return this.c;
            }

            public final g d() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(f clickPosition, f fVar, g gVar, List<c> buttonLayout) {
                super(null);
                Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
                Intrinsics.checkNotNullParameter(buttonLayout, "buttonLayout");
                this.b = clickPosition;
                this.c = fVar;
                this.d = gVar;
                this.e = buttonLayout;
            }
        }

        public AbstractC1650a() {
        }
    }

    Object a(long j, AbstractC1650a abstractC1650a, String str, Continuation<? super String> continuation);
}
