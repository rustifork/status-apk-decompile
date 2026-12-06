package io.bidmachine.analytics.internal.i;

import io.bidmachine.analytics.internal.h.AbstractC6109d;
import io.bidmachine.analytics.internal.h.InterfaceC6107b;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.i.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6112a extends AbstractC6109d {

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.i.a$a, reason: collision with other inner class name */
    public interface InterfaceC1761a {
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.i.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10183a;
        private final InterfaceC6107b b;
        private final InterfaceC1761a c;

        public b(String str, InterfaceC6107b interfaceC6107b, InterfaceC1761a interfaceC1761a) {
            this.f10183a = str;
            this.b = interfaceC6107b;
            this.c = interfaceC1761a;
        }

        public final InterfaceC6107b a() {
            return this.b;
        }

        public final InterfaceC1761a b() {
            return this.c;
        }

        public final String c() {
            return this.f10183a;
        }
    }
}
