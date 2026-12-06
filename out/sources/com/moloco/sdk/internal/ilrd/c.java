package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.IlrdRequest;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes14.dex */
public interface c {

    public interface a {

        /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.c$a$a, reason: collision with other inner class name */
        public static final class C1503a implements a {
            public static final int b = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IlrdRequest.LevelPlayImpression f8692a;

            public C1503a(IlrdRequest.LevelPlayImpression impression) {
                Intrinsics.checkNotNullParameter(impression, "impression");
                this.f8692a = impression;
            }

            public final IlrdRequest.LevelPlayImpression a() {
                return this.f8692a;
            }

            public final IlrdRequest.LevelPlayImpression b() {
                return this.f8692a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1503a) && Intrinsics.areEqual(this.f8692a, ((C1503a) obj).f8692a);
            }

            public int hashCode() {
                return this.f8692a.hashCode();
            }

            public String toString() {
                return "LevelPlay(impression=" + this.f8692a + ')';
            }

            public final C1503a a(IlrdRequest.LevelPlayImpression impression) {
                Intrinsics.checkNotNullParameter(impression, "impression");
                return new C1503a(impression);
            }

            public static /* synthetic */ C1503a a(C1503a c1503a, IlrdRequest.LevelPlayImpression levelPlayImpression, int i, Object obj) {
                if ((i & 1) != 0) {
                    levelPlayImpression = c1503a.f8692a;
                }
                return c1503a.a(levelPlayImpression);
            }
        }

        public static final class b implements a {
            public static final int b = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IlrdRequest.MaxImpression f8693a;

            public b(IlrdRequest.MaxImpression impression) {
                Intrinsics.checkNotNullParameter(impression, "impression");
                this.f8693a = impression;
            }

            public final IlrdRequest.MaxImpression a() {
                return this.f8693a;
            }

            public final IlrdRequest.MaxImpression b() {
                return this.f8693a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f8693a, ((b) obj).f8693a);
            }

            public int hashCode() {
                return this.f8693a.hashCode();
            }

            public String toString() {
                return "Max(impression=" + this.f8693a + ')';
            }

            public final b a(IlrdRequest.MaxImpression impression) {
                Intrinsics.checkNotNullParameter(impression, "impression");
                return new b(impression);
            }

            public static /* synthetic */ b a(b bVar, IlrdRequest.MaxImpression maxImpression, int i, Object obj) {
                if ((i & 1) != 0) {
                    maxImpression = bVar.f8693a;
                }
                return bVar.a(maxImpression);
            }
        }
    }

    com.moloco.sdk.internal.ilrd.model.a a();

    Object b();

    SharedFlow<a> c();

    StateFlow<g> getState();
}
