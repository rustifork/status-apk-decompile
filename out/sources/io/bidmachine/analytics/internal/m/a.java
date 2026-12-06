package io.bidmachine.analytics.internal.m;

import android.content.Context;
import io.bidmachine.analytics.internal.a.C6090a;
import io.bidmachine.analytics.internal.g.C6101c;
import io.bidmachine.analytics.internal.g.EnumC6099a;
import io.bidmachine.analytics.internal.g.EnumC6105g;
import io.bidmachine.analytics.internal.g.h;
import io.bidmachine.analytics.internal.h.InterfaceC6106a;
import io.bidmachine.analytics.internal.h.InterfaceC6107b;
import io.bidmachine.analytics.internal.i.AbstractC6112a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends AbstractC6112a implements InterfaceC6107b, InterfaceC6106a {
    private final C6090a d;
    private InterfaceC6107b e;
    private String f;
    private C1765a g;
    private final Object h = new Object();
    private final Map i = new LinkedHashMap();
    private b j;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.m.a$a, reason: collision with other inner class name */
    public static final class C1765a implements AbstractC6112a.InterfaceC1761a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10220a;
        private final long b;

        public /* synthetic */ C1765a(String str, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j);
        }

        public final long a() {
            return this.b;
        }

        public final String b() {
            return this.f10220a;
        }

        private C1765a(String str, long j) {
            this.f10220a = str;
            this.b = j;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10221a;
        private final long b;
        private final int c;
        private final Float d;
        private final EnumC6105g e;
        private final String f;
        private final String g;
        private final boolean h;
        private final Float i;

        public b(String str, long j, int i, Float f, EnumC6105g enumC6105g, String str2, String str3, boolean z) {
            this.f10221a = str;
            this.b = j;
            this.c = i;
            this.d = f;
            this.e = enumC6105g;
            this.f = str2;
            this.g = str3;
            this.h = z;
            this.i = f != null ? Float.valueOf(f.floatValue() * 1000) : null;
        }

        public final b a(String str, long j, int i, Float f, EnumC6105g enumC6105g, String str2, String str3, boolean z) {
            return new b(str, j, i, f, enumC6105g, str2, str3, z);
        }

        public final int b() {
            return this.c;
        }

        public final Float c() {
            return this.i;
        }

        public final String d() {
            return this.f10221a;
        }

        public final String e() {
            return this.f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f10221a, bVar.f10221a) && this.b == bVar.b && this.c == bVar.c && Intrinsics.areEqual((Object) this.d, (Object) bVar.d) && this.e == bVar.e && Intrinsics.areEqual(this.f, bVar.f) && Intrinsics.areEqual(this.g, bVar.g) && this.h == bVar.h;
        }

        public final Float f() {
            return this.d;
        }

        public final EnumC6105g g() {
            return this.e;
        }

        public final long h() {
            return this.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v15, types: [int] */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v20 */
        public int hashCode() {
            int iHashCode = ((((this.f10221a.hashCode() * 31) + Long.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31;
            Float f = this.d;
            int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
            EnumC6105g enumC6105g = this.e;
            int iHashCode3 = (iHashCode2 + (enumC6105g == null ? 0 : enumC6105g.hashCode())) * 31;
            String str = this.f;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.g;
            int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z = this.h;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode5 + r1;
        }

        public final boolean i() {
            return this.h;
        }

        public String toString() {
            return super.toString();
        }

        public static /* synthetic */ b a(b bVar, String str, long j, int i, Float f, EnumC6105g enumC6105g, String str2, String str3, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = bVar.f10221a;
            }
            if ((i2 & 2) != 0) {
                j = bVar.b;
            }
            if ((i2 & 4) != 0) {
                i = bVar.c;
            }
            if ((i2 & 8) != 0) {
                f = bVar.d;
            }
            if ((i2 & 16) != 0) {
                enumC6105g = bVar.e;
            }
            if ((i2 & 32) != 0) {
                str2 = bVar.f;
            }
            if ((i2 & 64) != 0) {
                str3 = bVar.g;
            }
            if ((i2 & 128) != 0) {
                z = bVar.h;
            }
            String str4 = str3;
            boolean z2 = z;
            return bVar.a(str, j, i, f, enumC6105g, str2, str4, z2);
        }

        public final String a() {
            return this.g;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ b(String str, long j, int i, Float f, EnumC6105g enumC6105g, String str2, String str3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            String str4;
            EnumC6105g enumC6105g2;
            String str5;
            int i3;
            Float f2;
            str = (i2 & 1) != 0 ? UUID.randomUUID().toString() : str;
            i = (i2 & 4) != 0 ? 0 : i;
            f = (i2 & 8) != 0 ? null : f;
            enumC6105g = (i2 & 16) != 0 ? null : enumC6105g;
            str2 = (i2 & 32) != 0 ? null : str2;
            str3 = (i2 & 64) != 0 ? null : str3;
            if ((i2 & 128) != 0) {
                z2 = false;
                str5 = str2;
                str4 = str3;
                f2 = f;
                enumC6105g2 = enumC6105g;
                i3 = i;
            } else {
                z2 = z;
                str4 = str3;
                enumC6105g2 = enumC6105g;
                str5 = str2;
                i3 = i;
                f2 = f;
            }
            this(str, j, i3, f2, enumC6105g2, str5, str4, z2);
        }
    }

    public a(C6090a c6090a) {
        this.d = c6090a;
    }

    private final void b(EnumC6099a enumC6099a, b bVar) {
        Float f;
        EnumC6105g enumC6105gG;
        String str = this.f;
        if (str == null || (f = bVar.f()) == null) {
            return;
        }
        float fFloatValue = f.floatValue();
        if (fFloatValue > 0.0f && (enumC6105gG = bVar.g()) != null) {
            this.d.c().d().a(new C6101c(bVar.d(), str, bVar.h(), enumC6099a, fFloatValue, enumC6105gG));
        }
    }

    private final void c(EnumC6099a enumC6099a, b bVar) {
        b bVarA;
        synchronized (this.h) {
            b bVar2 = this.j;
            if (Intrinsics.areEqual(bVar2 != null ? bVar2.d() : null, bVar.d())) {
                b bVar3 = this.j;
                bVarA = b.a(bVar, null, 0L, bVar3 != null ? bVar3.b() : 0, null, null, null, null, false, 251, null);
            } else {
                b bVar4 = this.j;
                bVarA = b.a(bVar, null, 0L, (bVar4 != null ? bVar4.b() : 0) + 1, null, null, null, null, false, 251, null);
            }
            this.j = bVarA;
            b bVar5 = (b) this.i.get(enumC6099a);
            this.i.put(enumC6099a, bVar5 == null ? b.a(bVar, null, 0L, 1, null, null, null, null, false, 251, null) : Intrinsics.areEqual(bVar.d(), bVar5.d()) ? b.a(bVar, null, 0L, bVar5.b(), null, null, null, null, false, 251, null) : b.a(bVar, null, 0L, bVar5.b() + 1, null, null, null, null, false, 251, null));
            Unit unit = Unit.INSTANCE;
        }
    }

    public void a(AbstractC6112a.b bVar) {
        this.f = bVar.c();
        this.e = bVar.a();
        AbstractC6112a.InterfaceC1761a interfaceC1761aB = bVar.b();
        C1765a c1765a = interfaceC1761aB instanceof C1765a ? (C1765a) interfaceC1761aB : null;
        this.g = c1765a;
        if (c1765a != null) {
            Result.m15023boximpl(this.d.c().d().a(c1765a.a()));
        }
    }

    public abstract b b(Map map);

    public abstract EnumC6099a c(Map map);

    @Override // io.bidmachine.analytics.internal.h.AbstractC6109d
    public void f(Context context) {
        synchronized (this.h) {
            this.i.clear();
            this.j = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // io.bidmachine.analytics.internal.h.InterfaceC6107b
    public void a(Map map) {
        b bVarB;
        a();
        InterfaceC6107b interfaceC6107b = this.e;
        if (interfaceC6107b != null) {
            interfaceC6107b.a(map);
        }
        EnumC6099a enumC6099aC = c(map);
        if (enumC6099aC == null || (bVarB = b(map)) == null) {
            return;
        }
        a(enumC6099aC, bVarB);
    }

    private final void a(EnumC6099a enumC6099a, b bVar) {
        c(enumC6099a, bVar);
        b(enumC6099a, bVar);
    }

    @Override // io.bidmachine.analytics.internal.h.InterfaceC6107b
    public void a(h hVar) {
        InterfaceC6107b interfaceC6107b = this.e;
        if (interfaceC6107b != null) {
            interfaceC6107b.a(hVar);
        }
    }

    public final b a(EnumC6099a enumC6099a) {
        b bVar;
        synchronized (this.h) {
            bVar = (b) this.i.get(enumC6099a);
        }
        return bVar;
    }

    @Override // io.bidmachine.analytics.internal.h.InterfaceC6106a
    public Object a(String str) {
        C1765a c1765a;
        String strB;
        if (!Intrinsics.areEqual(str, "iaa") || (c1765a = this.g) == null || (strB = c1765a.b()) == null) {
            return null;
        }
        Object objA = this.d.c().d().a(strB);
        Boolean bool = (Boolean) (Result.m15030isFailureimpl(objA) ? null : objA);
        a();
        return bool;
    }

    public final b b() {
        b bVar;
        synchronized (this.h) {
            bVar = this.j;
        }
        return bVar;
    }
}
