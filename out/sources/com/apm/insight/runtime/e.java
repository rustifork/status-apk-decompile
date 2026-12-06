package com.apm.insight.runtime;

import com.apm.insight.entity.Header;

/* JADX INFO: compiled from: ConfigPropGetter.java */
/* JADX INFO: loaded from: classes9.dex */
public class e {
    private static final e b = new e() { // from class: com.apm.insight.runtime.e.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Header f4610a = null;

        @Override // com.apm.insight.runtime.e
        public final Object b(String str) {
            if (this.f4610a == null) {
                this.f4610a = Header.b(com.apm.insight.e.g());
            }
            return this.f4610a.f().opt(str);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f4609a;

    e() {
        this(b);
    }

    private e(e eVar) {
        this.f4609a = eVar;
    }

    public Object b(String str) {
        e eVar = this.f4609a;
        if (eVar != null) {
            return eVar.b(str);
        }
        return null;
    }

    public Object a(String str) {
        e eVar = this.f4609a;
        if (eVar != null) {
            return eVar.a(str);
        }
        return null;
    }
}
