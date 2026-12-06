package com.mbridge.msdk.config.component.common.express;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.common.express.operator.f;
import com.mbridge.msdk.config.component.common.express.operator.g;
import com.mbridge.msdk.config.component.common.express.operator.h;
import com.mbridge.msdk.config.component.common.express.operator.i;
import com.mbridge.msdk.config.component.common.express.operator.j;
import com.mbridge.msdk.config.component.common.express.operator.k;
import com.mbridge.msdk.config.component.common.express.operator.l;
import com.mbridge.msdk.config.component.common.express.operator.m;
import com.mbridge.msdk.config.component.common.express.operator.n;
import com.mbridge.msdk.config.component.common.express.operator.o;
import com.mbridge.msdk.config.component.common.express.operator.p;
import com.mbridge.msdk.config.component.common.express.operator.q;
import com.mbridge.msdk.config.component.common.express.operator.r;
import com.mbridge.msdk.config.component.common.express.operator.s;
import com.mbridge.msdk.config.component.common.express.operator.t;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.List;

/* JADX INFO: compiled from: ExpressionOperator.java */
/* JADX INFO: loaded from: classes13.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f6995a;
    private final com.mbridge.msdk.config.component.common.express.operator.d b;
    private final com.mbridge.msdk.config.component.common.express.operator.e c;
    private final g d;
    private final f e;
    private final r f;
    private final t g;
    private final p h;
    private final n i;
    private final m j;
    private final com.mbridge.msdk.config.component.common.express.operator.b k;
    private final j l;
    private final l m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.c f6996n;
    private final s o;
    private final k p;
    private final q q;
    private final o r;
    private final i s;
    private final h t;
    private final com.mbridge.msdk.config.component.common.express.operator.a u;

    public d() {
        com.mbridge.msdk.config.component.common.express.operator.parts.c cVar = new com.mbridge.msdk.config.component.common.express.operator.parts.c();
        this.f6995a = cVar;
        this.b = new com.mbridge.msdk.config.component.common.express.operator.d(cVar);
        this.c = new com.mbridge.msdk.config.component.common.express.operator.e(cVar);
        this.d = new g(cVar);
        this.e = new f(cVar);
        this.f = new r(cVar);
        this.g = new t(cVar);
        this.h = new p(cVar);
        this.i = new n(cVar);
        this.j = new m(cVar);
        this.k = new com.mbridge.msdk.config.component.common.express.operator.b(cVar);
        this.l = new j(cVar);
        this.m = new l(cVar);
        this.f6996n = new com.mbridge.msdk.config.component.common.express.operator.c(cVar);
        this.o = new s(cVar);
        this.p = new k();
        this.q = new q(cVar);
        this.r = new o(cVar);
        this.s = new i(cVar);
        this.t = new h(cVar);
        this.u = new com.mbridge.msdk.config.component.common.express.operator.a();
    }

    public Object a(String str, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.startsWith("\"") && str.endsWith("\"") && str.replace("\\\"", "").split("\"").length == 2) {
            return str.substring(1, str.length() - 1);
        }
        try {
            Object objA = new a().a(str).a(this, e.OTHER, aVar);
            return objA == null ? "" : objA;
        } catch (Exception e) {
            q0.a("ExpressionOperator", "execute-e: " + e.getMessage());
            return "";
        }
    }

    public Object a(Object obj, List<Object> list, String str, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        b bVar = new b();
        bVar.a(obj);
        bVar.a(list);
        bVar.a(str);
        return a(bVar, aVar);
    }

    private Object a(b bVar, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        String strB = bVar.b();
        Object objA = bVar.a();
        List<Object> listC = bVar.c();
        try {
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarB = this.r.b(strB, objA, listC, aVar);
            if (aVarB.b()) {
                return aVarB.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA = this.u.a(strB, objA, listC, aVar);
            if (aVarA.b()) {
                return aVarA.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA2 = this.e.a(strB, objA, listC);
            if (aVarA2.b()) {
                return aVarA2.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA3 = this.d.a(strB, objA, listC);
            if (aVarA3.b()) {
                return aVarA3.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA4 = this.c.a(strB, objA, listC);
            if (aVarA4.b()) {
                return aVarA4.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA5 = this.f.a(strB, objA, listC);
            if (aVarA5.b()) {
                return aVarA5.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA6 = this.m.a(strB, objA, listC);
            if (aVarA6.b()) {
                return aVarA6.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA7 = this.i.a(strB, objA, listC);
            if (aVarA7.b()) {
                return aVarA7.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA8 = this.g.a(strB, objA, listC);
            if (aVarA8.b()) {
                return aVarA8.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarI = this.h.i(strB, objA, listC);
            if (aVarI.b()) {
                return aVarI.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarB2 = this.j.b(strB, objA, listC);
            if (aVarB2.b()) {
                return aVarB2.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA9 = this.k.a(strB, objA, listC);
            if (aVarA9.b()) {
                return aVarA9.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA10 = this.o.a(strB, objA, listC);
            if (aVarA10.b()) {
                return aVarA10.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA11 = this.q.a(strB, objA, listC);
            if (aVarA11.b()) {
                return aVarA11.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarB3 = this.p.b(strB, objA, listC);
            if (aVarB3.b()) {
                return aVarB3.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA12 = this.b.a(strB, objA, listC);
            if (aVarA12.b()) {
                return aVarA12.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA13 = this.s.a(strB, objA, listC);
            if (aVarA13.b()) {
                return aVarA13.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA14 = this.t.a(strB, objA, listC);
            if (aVarA14.b()) {
                return aVarA14.a();
            }
            com.mbridge.msdk.config.component.common.express.operator.parts.a aVarA15 = this.l.a(strB, objA, listC);
            return aVarA15.b() ? aVarA15.a() : strB;
        } catch (Exception e) {
            q0.b("ExpressionOperator", e.getMessage(), e);
            return null;
        }
    }
}
