package com.mbridge.msdk.config.component.status;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class StatusCpt extends com.mbridge.msdk.config.component.base.a {
    private static c k;
    private static e l;
    private static d m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static a f7129n;
    String h = "";
    Map<String, Object> i = null;
    Map<String, Object> j = null;

    private void g() {
        boolean zC = c("916002");
        boolean zC2 = c("916005");
        boolean z = c("916004") || c("916003");
        boolean zC3 = c("916006");
        if (zC || zC2 || z || zC3) {
            return;
        }
        f7129n = null;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        this.f = "916001";
        if (map == null) {
            return;
        }
        this.j = map;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void c(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.i = map;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        String strValueOf;
        List<String> list;
        super.d();
        Map<String, Object> map = this.i;
        if (map == null || map.isEmpty()) {
            return;
        }
        if (f7129n == null) {
            f7129n = new a() { // from class: com.mbridge.msdk.config.component.status.StatusCpt$$ExternalSyntheticLambda0
                @Override // com.mbridge.msdk.config.component.status.a
                public final void a(com.mbridge.msdk.config.component.base.b bVar) {
                    this.f$0.b(bVar);
                }
            };
        }
        if (d("916002")) {
            if (!c("916002")) {
                c cVar = k;
                if (cVar != null) {
                    cVar.b(f7129n);
                    k.d();
                }
                k = null;
            } else if (k == null) {
                c cVar2 = new c();
                k = cVar2;
                cVar2.a(f7129n);
            }
        }
        if (d("916003") || d("916004")) {
            if (c("916003") || c("916004")) {
                b bVar = com.mbridge.msdk.foundation.controller.a.s;
                if (bVar != null) {
                    bVar.a(f7129n);
                }
            } else {
                b bVar2 = com.mbridge.msdk.foundation.controller.a.s;
                if (bVar2 != null) {
                    bVar2.b(f7129n);
                }
            }
        }
        if (d("916005")) {
            if (!c("916005")) {
                e eVar = l;
                if (eVar != null) {
                    eVar.b(f7129n);
                    l.d();
                }
                l = null;
            } else if (l == null) {
                e eVar2 = new e();
                l = eVar2;
                eVar2.a(f7129n);
            }
        }
        if (d("916006")) {
            Map<String, Object> map2 = this.j;
            if (map2 != null) {
                Object obj = map2.get(com.mbridge.msdk.config.component.common.util.c.c(DownloadModel.FILE_NAME));
                if (obj == null) {
                    obj = "";
                }
                strValueOf = String.valueOf(obj);
                list = (this.j.containsKey(com.mbridge.msdk.config.component.common.util.c.c("key_list")) && (this.j.get(com.mbridge.msdk.config.component.common.util.c.c("key_list")) instanceof List)) ? (List) this.j.get(com.mbridge.msdk.config.component.common.util.c.c("key_list")) : null;
            } else {
                strValueOf = null;
                list = null;
            }
            if (!c("916006")) {
                d dVar = m;
                if (dVar != null) {
                    dVar.b(f7129n);
                }
                m = null;
            } else if (m == null) {
                d dVar2 = new d(strValueOf);
                m = dVar2;
                dVar2.a(list);
                m.a(f7129n);
            }
        }
        g();
        a(a("916007", (Map<String, Object>) null));
    }

    private boolean c(String str) {
        Object obj = this.i.get(str);
        if (obj instanceof Map) {
            return String.valueOf(((Map) obj).get(com.mbridge.msdk.config.component.common.util.c.c("17"))).equals("1");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.mbridge.msdk.config.component.base.b bVar) {
        String strC = bVar.c();
        strC.hashCode();
        strC.hashCode();
        switch (strC) {
            case "916002":
                String strValueOf = String.valueOf(bVar.b().get("networkType"));
                if (TextUtils.isEmpty(this.h)) {
                    this.h = strValueOf;
                    break;
                } else if (!this.h.equals(strValueOf)) {
                    this.h = strValueOf;
                    a(a(bVar.c(), bVar.b()));
                    break;
                }
                break;
            case "916003":
            case "916004":
            case "916005":
            case "916006":
                a(a(bVar.c(), bVar.b()));
                break;
        }
    }

    private boolean d(String str) {
        Object obj;
        Object obj2 = this.i.get(str);
        if (!(obj2 instanceof Map) || (obj = ((Map) obj2).get(com.mbridge.msdk.config.component.common.util.c.c("17"))) == null) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        return strValueOf.equals("1") || strValueOf.equals("0");
    }
}
