package com.inmobi.media;

import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.n9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4691n9 extends AbstractC4840sh {
    public final P7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4691n9(Gh dao) {
        super(dao);
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.d = new P7(dao, new C4663m9(this), this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0092, code lost:
    
        if (r8 == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d3, code lost:
    
        if (r8.a(r0) != r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C4388ch c4388ch, EnumC4756ph enumC4756ph, InterfaceC4728oh interfaceC4728oh, ContinuationImpl continuationImpl) {
        C4633l9 c4633l9;
        if (continuationImpl instanceof C4633l9) {
            c4633l9 = (C4633l9) continuationImpl;
            int i = c4633l9.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4633l9.c = i - Integer.MIN_VALUE;
            } else {
                c4633l9 = new C4633l9(this, continuationImpl);
            }
        }
        Object obj = c4633l9.f6549a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4633l9.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (enumC4756ph == EnumC4756ph.c) {
                AbstractC4840sh.a(c4388ch, interfaceC4728oh);
                return Unit.INSTANCE;
            }
            if (AbstractC4584jh.a(c4388ch)) {
                String str = "Ping resolved successfully: " + c4388ch.f6375a.b;
                c4633l9.c = 1;
                AbstractC4840sh.b(c4388ch, interfaceC4728oh);
                Object objA = this.f6711a.f5897a.a("pings", "id=?", new String[]{c4388ch.f6375a.b}, c4633l9);
                if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
                if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
            } else {
                String str2 = "Ping resolution failed: " + c4388ch.f6375a.b + ", Status Code: " + c4388ch.b + ", Error: " + c4388ch.c;
                c4633l9.c = 2;
                if (a(c4388ch, interfaceC4728oh, c4633l9) != coroutine_suspended) {
                    P7 p7 = this.d;
                    c4633l9.c = 3;
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        P7 p72 = this.d;
        c4633l9.c = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Vg vg, ContinuationImpl continuationImpl) {
        C4576j9 c4576j9;
        if (continuationImpl instanceof C4576j9) {
            c4576j9 = (C4576j9) continuationImpl;
            int i = c4576j9.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4576j9.d = i - Integer.MIN_VALUE;
            } else {
                c4576j9 = new C4576j9(this, continuationImpl);
            }
        }
        Object objA = c4576j9.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4576j9.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            C4612kg c4612kg = this.c;
            c4576j9.f6506a = vg;
            c4576j9.d = 1;
            objA = c4612kg.a(vg, c4576j9);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vg = c4576j9.f6506a;
            ResultKt.throwOnFailure(objA);
        }
        Of of = (Of) objA;
        return new C4388ch(vg, of.c(), of.e());
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01eb, code lost:
    
        if (r0.a(r4) == r5) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0133, code lost:
    
        if (a((com.inmobi.media.C4388ch) r0, r6, r2, r4) != r5) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x019c, code lost:
    
        if (r0.a(r4) == r5) goto L107;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018e  */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.inmobi.media.Vg] */
    /* JADX WARN: Type inference failed for: r17v1, types: [com.inmobi.media.Vg] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3, types: [com.inmobi.media.Vg] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.inmobi.media.n9, com.inmobi.media.sh] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.inmobi.media.Vg] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [com.inmobi.media.ph, java.lang.Enum, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18, types: [com.inmobi.media.Vg] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20, types: [com.inmobi.media.Vg] */
    /* JADX WARN: Type inference failed for: r3v21, types: [com.inmobi.media.Vg] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.inmobi.media.Vg] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.inmobi.media.Vg] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.inmobi.media.ph, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Vg vg, ContinuationImpl continuationImpl) {
        C4604k9 c4604k9;
        ?? r6;
        InterfaceC4728oh interfaceC4728oh;
        ?? r17;
        int i;
        Object objB;
        InterfaceC4728oh interfaceC4728oh2;
        ?? r2 = vg;
        ?? r3 = "Resolving ping: ";
        if (continuationImpl instanceof C4604k9) {
            c4604k9 = (C4604k9) continuationImpl;
            int i2 = c4604k9.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4604k9.f = i2 - Integer.MIN_VALUE;
            } else {
                c4604k9 = new C4604k9(this, continuationImpl);
            }
        }
        Object obj = c4604k9.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c4604k9.f;
        try {
        } catch (Error e) {
            e = e;
        } catch (Exception e2) {
            e = e2;
        }
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                String str = "Resolving ping: " + r2.b + " for ownerId: " + r2.h;
                WeakReference weakReference = (WeakReference) this.b.get(r2.h);
                InterfaceC4728oh interfaceC4728oh3 = weakReference != null ? (InterfaceC4728oh) weakReference.get() : null;
                Intrinsics.checkNotNullParameter("in_progress", "<set-?>");
                r2.l = "in_progress";
                c4604k9.f6528a = r2;
                c4604k9.b = interfaceC4728oh3;
                c4604k9.f = 1;
                Object objA = a(r2, c4604k9);
                if (objA != coroutine_suspended) {
                    interfaceC4728oh = interfaceC4728oh3;
                    r17 = r2;
                    obj = objA;
                    r2 = (EnumC4756ph) obj;
                    if (r2 != 0) {
                    }
                    if (i != 1) {
                    }
                    ?? r32 = r17;
                    InterfaceC4728oh interfaceC4728oh4 = interfaceC4728oh;
                    c4604k9.f6528a = r32;
                    c4604k9.b = r2;
                    c4604k9.c = interfaceC4728oh4;
                    c4604k9.f = 2;
                    objB = b(r32, c4604k9);
                    if (objB != coroutine_suspended) {
                    }
                }
            } catch (Error e3) {
                e = e3;
                r3 = r2;
                r6 = 0;
                String str2 = "Error resolving ping: " + e.getMessage();
                WeakReference weakReference2 = (WeakReference) this.b.get(r3.h);
                AbstractC4840sh.a(0, e.getMessage(), (short) 2251, r3, System.currentTimeMillis(), weakReference2 != null ? (InterfaceC4728oh) weakReference2.get() : null);
                if (r6 != EnumC4756ph.c) {
                    P7 p7 = this.d;
                    c4604k9.f6528a = null;
                    c4604k9.b = null;
                    c4604k9.c = null;
                    c4604k9.f = 5;
                }
                return Unit.INSTANCE;
            } catch (Exception e4) {
                e = e4;
                r3 = r2;
                r6 = 0;
                String str3 = "Error resolving ping: " + e.getMessage();
                WeakReference weakReference3 = (WeakReference) this.b.get(r3.h);
                AbstractC4840sh.a(0, e.getMessage(), (short) 2250, r3, System.currentTimeMillis(), weakReference3 != null ? (InterfaceC4728oh) weakReference3.get() : null);
                if (r6 != EnumC4756ph.c) {
                    P7 p72 = this.d;
                    c4604k9.f6528a = null;
                    c4604k9.b = null;
                    c4604k9.c = null;
                    c4604k9.f = 4;
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            InterfaceC4728oh interfaceC4728oh5 = (InterfaceC4728oh) c4604k9.b;
            r3 = c4604k9.f6528a;
            try {
                ResultKt.throwOnFailure(obj);
                interfaceC4728oh = interfaceC4728oh5;
                r17 = r3;
                try {
                    r2 = (EnumC4756ph) obj;
                    if (r2 != 0) {
                        i = -1;
                    } else {
                        try {
                            i = AbstractC4549i9.f6487a[r2.ordinal()];
                        } catch (Error e5) {
                            e = e5;
                            r3 = r17;
                            r6 = r2;
                            String str22 = "Error resolving ping: " + e.getMessage();
                            WeakReference weakReference22 = (WeakReference) this.b.get(r3.h);
                            AbstractC4840sh.a(0, e.getMessage(), (short) 2251, r3, System.currentTimeMillis(), weakReference22 != null ? (InterfaceC4728oh) weakReference22.get() : null);
                            if (r6 != EnumC4756ph.c) {
                            }
                            return Unit.INSTANCE;
                        } catch (Exception e6) {
                            e = e6;
                            r3 = r17;
                            r6 = r2;
                            String str32 = "Error resolving ping: " + e.getMessage();
                            WeakReference weakReference32 = (WeakReference) this.b.get(r3.h);
                            AbstractC4840sh.a(0, e.getMessage(), (short) 2250, r3, System.currentTimeMillis(), weakReference32 != null ? (InterfaceC4728oh) weakReference32.get() : null);
                            if (r6 != EnumC4756ph.c) {
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    if (i != 1) {
                        if (i == 2) {
                            AbstractC4840sh.a(0, "Database capacity exceeded for pings", (short) 2248, r17, System.currentTimeMillis(), interfaceC4728oh);
                            return Unit.INSTANCE;
                        }
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    ?? r322 = r17;
                    InterfaceC4728oh interfaceC4728oh42 = interfaceC4728oh;
                    c4604k9.f6528a = r322;
                    c4604k9.b = r2;
                    c4604k9.c = interfaceC4728oh42;
                    c4604k9.f = 2;
                    objB = b(r322, c4604k9);
                    if (objB != coroutine_suspended) {
                        interfaceC4728oh2 = interfaceC4728oh42;
                        obj = objB;
                        r6 = r2;
                        r3 = r322;
                        c4604k9.f6528a = r3;
                        c4604k9.b = r6;
                        c4604k9.c = null;
                        c4604k9.f = 3;
                    }
                } catch (Error e7) {
                    e = e7;
                    r3 = r17;
                    r2 = 0;
                } catch (Exception e8) {
                    e = e8;
                    r3 = r17;
                    r2 = 0;
                }
            } catch (Error e9) {
                e = e9;
                r6 = 0;
                String str222 = "Error resolving ping: " + e.getMessage();
                WeakReference weakReference222 = (WeakReference) this.b.get(r3.h);
                AbstractC4840sh.a(0, e.getMessage(), (short) 2251, r3, System.currentTimeMillis(), weakReference222 != null ? (InterfaceC4728oh) weakReference222.get() : null);
                if (r6 != EnumC4756ph.c) {
                }
                return Unit.INSTANCE;
            } catch (Exception e10) {
                e = e10;
                r6 = 0;
                String str322 = "Error resolving ping: " + e.getMessage();
                WeakReference weakReference322 = (WeakReference) this.b.get(r3.h);
                AbstractC4840sh.a(0, e.getMessage(), (short) 2250, r3, System.currentTimeMillis(), weakReference322 != null ? (InterfaceC4728oh) weakReference322.get() : null);
                if (r6 != EnumC4756ph.c) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                Vg vg2 = c4604k9.f6528a;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i3 != 4 && i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        interfaceC4728oh2 = c4604k9.c;
        EnumC4756ph enumC4756ph = (EnumC4756ph) c4604k9.b;
        Vg vg3 = c4604k9.f6528a;
        try {
            ResultKt.throwOnFailure(obj);
            r6 = enumC4756ph;
            r3 = vg3;
        } catch (Error e11) {
            e = e11;
            r6 = enumC4756ph;
            r3 = vg3;
            String str2222 = "Error resolving ping: " + e.getMessage();
            WeakReference weakReference2222 = (WeakReference) this.b.get(r3.h);
            AbstractC4840sh.a(0, e.getMessage(), (short) 2251, r3, System.currentTimeMillis(), weakReference2222 != null ? (InterfaceC4728oh) weakReference2222.get() : null);
            if (r6 != EnumC4756ph.c) {
            }
            return Unit.INSTANCE;
        } catch (Exception e12) {
            e = e12;
            r6 = enumC4756ph;
            r3 = vg3;
            String str3222 = "Error resolving ping: " + e.getMessage();
            WeakReference weakReference3222 = (WeakReference) this.b.get(r3.h);
            AbstractC4840sh.a(0, e.getMessage(), (short) 2250, r3, System.currentTimeMillis(), weakReference3222 != null ? (InterfaceC4728oh) weakReference3222.get() : null);
            if (r6 != EnumC4756ph.c) {
            }
            return Unit.INSTANCE;
        }
        try {
            c4604k9.f6528a = r3;
            c4604k9.b = r6;
            c4604k9.c = null;
            c4604k9.f = 3;
        } catch (Error e13) {
            e = e13;
            String str22222 = "Error resolving ping: " + e.getMessage();
            WeakReference weakReference22222 = (WeakReference) this.b.get(r3.h);
            AbstractC4840sh.a(0, e.getMessage(), (short) 2251, r3, System.currentTimeMillis(), weakReference22222 != null ? (InterfaceC4728oh) weakReference22222.get() : null);
            if (r6 != EnumC4756ph.c) {
            }
        } catch (Exception e14) {
            e = e14;
            String str32222 = "Error resolving ping: " + e.getMessage();
            WeakReference weakReference32222 = (WeakReference) this.b.get(r3.h);
            AbstractC4840sh.a(0, e.getMessage(), (short) 2250, r3, System.currentTimeMillis(), weakReference32222 != null ? (InterfaceC4728oh) weakReference32222.get() : null);
            if (r6 != EnumC4756ph.c) {
            }
        }
    }
}
