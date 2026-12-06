package com.mbridge.msdk.config.component.vc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.view.ViewGroup;
import com.mbridge.msdk.config.activity.MBRewardVideoActivity;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes13.dex */
public class VCCpt extends com.mbridge.msdk.config.component.base.a {
    private static ConcurrentHashMap<String, VCCpt> l;
    final String h = "1200001";
    final String i = "1200002";
    private String j;
    private com.mbridge.msdk.config.component.vc.model.a k;

    private static class b implements com.mbridge.msdk.config.activity.lifecycle.a, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7144a;

        private b() {
        }

        public void a(String str) {
            this.f7144a = str;
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void b() {
            VCCpt vCCpt;
            if (VCCpt.l == null || VCCpt.l.isEmpty() || (vCCpt = (VCCpt) VCCpt.l.get(this.f7144a)) == null) {
                return;
            }
            vCCpt.a(vCCpt.a("902007", (Map<String, Object>) new HashMap()));
            vCCpt.c("onResume");
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void c() {
            VCCpt vCCpt;
            if (VCCpt.l == null || VCCpt.l.isEmpty() || (vCCpt = (VCCpt) VCCpt.l.get(this.f7144a)) == null) {
                return;
            }
            vCCpt.a(vCCpt.a("902009", (Map<String, Object>) new HashMap()));
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void e() {
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void f() {
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void onStart() {
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void a(ViewGroup viewGroup) {
            VCCpt vCCpt;
            if (VCCpt.l == null || VCCpt.l.isEmpty() || (vCCpt = (VCCpt) VCCpt.l.get(this.f7144a)) == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                vCCpt.a(viewGroup);
            }
            Object objB = vCCpt.d.b(c.c("sdk_context"));
            if (objB instanceof Map) {
                ((Map) objB).put(c.c("rootView"), viewGroup);
            } else {
                HashMap map = new HashMap();
                map.put(c.c("rootView"), viewGroup);
                vCCpt.d.a(c.c("sdk_context"), map);
            }
            HashMap map2 = new HashMap();
            try {
                Configuration configuration = viewGroup.getContext().getResources().getConfiguration();
                map2.put("current_orientation", String.valueOf(configuration == null ? 0 : configuration.orientation));
            } catch (Throwable th) {
                q0.b("VCCpt", th.getMessage());
            }
            vCCpt.a(vCCpt.a("902002", (Map<String, Object>) new HashMap(map2)));
            vCCpt.a(vCCpt.a("902003", (Map<String, Object>) new HashMap(map2)));
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void a() {
            VCCpt vCCpt;
            if (VCCpt.l == null || VCCpt.l.isEmpty() || (vCCpt = (VCCpt) VCCpt.l.get(this.f7144a)) == null) {
                return;
            }
            vCCpt.a(vCCpt.a("902006", (Map<String, Object>) new HashMap()));
            vCCpt.c("onStop");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = this.d;
        if (aVar == null) {
            return;
        }
        Object objB = aVar.b(c.c("sdk_context"));
        try {
            if (objB instanceof Map) {
                Object obj = ((Map) objB).get("lifecycleListeners");
                if (obj instanceof List) {
                    List<com.mbridge.msdk.config.component.vc.inter.a> list = (List) obj;
                    if (list.isEmpty()) {
                        return;
                    }
                    synchronized (list) {
                        for (com.mbridge.msdk.config.component.vc.inter.a aVar2 : list) {
                            if (aVar2 != null) {
                                aVar2.a(str);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage(), th);
        }
    }

    private void h() {
        a(a("902005", (Map<String, Object>) new HashMap()));
        l();
        if (e() == null || !(e().getContext() instanceof Activity)) {
            return;
        }
        ((Activity) e().getContext()).finish();
    }

    private void i() {
        String strA = this.k.a();
        try {
            if (strA.equals(c.c("319"))) {
                m();
            } else if (strA.equals(c.c("307"))) {
                h();
            }
            if (this.k.f() == 1) {
                n();
            }
        } catch (Exception e) {
            q0.b("VCCpt", "Error in doRenderTemplateAction", e);
            a("1200002", "Root view render fail");
        }
    }

    private com.mbridge.msdk.config.activity.backdispatcher.a j() {
        try {
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = this.d;
            if (aVar == null) {
                return null;
            }
            Object objB = aVar.b(c.c("sdk_context"));
            if (objB instanceof Map) {
                Object obj = ((Map) objB).get("backInvocationCallback");
                if (obj instanceof com.mbridge.msdk.config.activity.backdispatcher.a) {
                    return (com.mbridge.msdk.config.activity.backdispatcher.a) obj;
                }
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        a(a("902010", (Map<String, Object>) new HashMap()));
    }

    private void l() {
        try {
            Object objB = this.d.b(c.c("sdk_context"));
            if (objB instanceof Map) {
                Map map = (Map) objB;
                Object obj = map.get("lifecycleListeners");
                if (obj instanceof List) {
                    ((List) obj).clear();
                }
                Object obj2 = map.get(c.c("component_cache"));
                if (obj2 instanceof Map) {
                    ((Map) obj2).clear();
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    n();
                }
                map.remove("backInvocationCallback");
            }
            ConcurrentHashMap<String, VCCpt> concurrentHashMap = l;
            if (concurrentHashMap != null) {
                concurrentHashMap.remove(this.j);
                if (l.isEmpty()) {
                    l = null;
                }
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage(), th);
        }
    }

    private void m() {
        Intent intent = new Intent(com.mbridge.msdk.foundation.controller.c.n().d(), (Class<?>) MBRewardVideoActivity.class);
        intent.putExtra("155", this.k.c());
        intent.putExtra("154", this.k.d());
        intent.putExtra("157", this.k.g());
        intent.putExtra("158", this.k.b());
        intent.putExtra("156", this.k.e());
        b bVar = new b();
        bVar.a(this.j);
        intent.putExtra("lifecycleCallbackByActivity", bVar);
        try {
            if (com.mbridge.msdk.foundation.controller.c.n() != null && com.mbridge.msdk.foundation.controller.c.n().f() != null) {
                ((Activity) com.mbridge.msdk.foundation.controller.c.n().f()).startActivity(intent);
                return;
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage());
        }
        intent.addFlags(268435456);
        com.mbridge.msdk.foundation.controller.c.n().d().startActivity(intent);
    }

    private void n() {
        Context context;
        com.mbridge.msdk.config.activity.backdispatcher.a aVarJ;
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                ViewGroup viewGroupE = e();
                if (viewGroupE != null && (context = viewGroupE.getContext()) != null && (context instanceof Activity) && (aVarJ = j()) != null) {
                    aVarJ.a(((Activity) context).getWindow());
                }
            } catch (Throwable th) {
                q0.b("VCCpt", th.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        this.f = "902001";
        this.k = new com.mbridge.msdk.config.component.vc.model.a(map);
        this.j = UUID.randomUUID().toString();
        if (l == null) {
            l = new ConcurrentHashMap<>();
        }
        l.put(this.j, this);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        super.d();
        i();
        a("902011", (HashMap<String, Object>) null);
    }

    private void a(String str, String str2) {
        a("902008", str, str2);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ViewGroup viewGroup) {
        com.mbridge.msdk.config.component.vc.model.a aVar;
        if (Build.VERSION.SDK_INT < 33 || viewGroup == null || (aVar = this.k) == null || aVar.f() == 1) {
            return;
        }
        try {
            Context context = viewGroup.getContext();
            if (context != null && (context instanceof Activity)) {
                com.mbridge.msdk.config.activity.backdispatcher.a aVar2 = new com.mbridge.msdk.config.activity.backdispatcher.a();
                aVar2.a(((Activity) context).getWindow(), new com.mbridge.msdk.config.activity.backdispatcher.b() { // from class: com.mbridge.msdk.config.component.vc.VCCpt$$ExternalSyntheticLambda0
                    @Override // com.mbridge.msdk.config.activity.backdispatcher.b
                    public final void a() {
                        this.f$0.k();
                    }
                });
                a(aVar2);
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage());
        }
    }

    private void a(Object obj) {
        try {
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = this.d;
            if (aVar == null) {
                return;
            }
            Object objB = aVar.b(c.c("sdk_context"));
            if (objB instanceof Map) {
                ((Map) objB).put("backInvocationCallback", obj);
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage());
        }
    }
}
