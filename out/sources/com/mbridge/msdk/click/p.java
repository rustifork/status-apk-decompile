package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.u0;
import java.net.URI;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: WebViewSpiderLoader.java */
/* JADX INFO: loaded from: classes12.dex */
public class p extends f implements a.InterfaceC1410a {
    private g b;
    private JumpLoaderResult c;
    private boolean e;
    private Context f;
    private com.mbridge.msdk.foundation.same.task.b g;
    private com.mbridge.msdk.click.entity.a h;
    private boolean d = true;
    private Handler i = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: WebViewSpiderLoader.java */
    class a implements k {
        a() {
        }

        @Override // com.mbridge.msdk.click.k
        public void a(JumpLoaderResult jumpLoaderResult) {
            p.this.c = jumpLoaderResult;
        }
    }

    /* JADX INFO: compiled from: WebViewSpiderLoader.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.this.b != null) {
                if (p.this.c.isSuccess()) {
                    p.this.b.a(p.this.c);
                } else {
                    p.this.b.a(p.this.c, p.this.c.getMsg());
                }
            }
        }
    }

    /* JADX INFO: compiled from: WebViewSpiderLoader.java */
    private class c extends com.mbridge.msdk.foundation.same.task.a {
        private final Context b;
        private String c;
        private String d;
        private String e;
        private CampaignEx f;
        private boolean g;
        private boolean h;
        private int i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Semaphore f6968a = new Semaphore(0);
        private o.f j = new a();

        public c(Context context, String str, String str2, String str3, CampaignEx campaignEx, boolean z, boolean z2, int i) {
            this.b = context;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = campaignEx;
            this.g = z;
            this.h = z2;
            this.i = i;
        }

        private boolean a(int i) {
            return i == 200;
        }

        private boolean b(int i) {
            return i == 301 || i == 302 || i == 307;
        }

        private boolean b(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        private boolean c(String str) {
            return str.startsWith(DomExceptionUtils.SEPARATOR);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d(String str) {
            return q.a(str, this.f, p.this.c);
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void pauseTask(boolean z) {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void runTask() {
            if (p.this.b != null) {
                p.this.b.b(null);
            }
            p.this.c = new JumpLoaderResult();
            p.this.c.setUrl(this.c);
            p.this.c = a(this.c, this.g, this.h, this.f, this.i);
            if (!TextUtils.isEmpty(p.this.c.getExceptionMsg())) {
                p.this.c.setSuccess(true);
            }
            if (p.this.d && p.this.c.isSuccess()) {
                if (p.this.h != null) {
                    p.this.c.setStatusCode(p.this.h.f);
                }
                q.a(this.f, p.this.c, p.this.h, this.d, this.e, this.b, this.j, this.f6968a);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f6968a.release();
        }

        /* JADX WARN: Code restructure failed: missing block: B:51:0x013f, code lost:
        
            r2.setjumpDone(true);
            r2.setUrl(r6);
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01f1 A[EDGE_INSN: B:83:0x01f1->B:76:0x01f1 BREAK  A[LOOP:0: B:24:0x005f->B:69:0x019e], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private JumpLoaderResult a(String str, boolean z, boolean z2, CampaignEx campaignEx, int i) {
            String scheme;
            String str2;
            int i2;
            String scheme2 = "";
            if (p.this.e) {
                String strA = com.mbridge.msdk.setting.b.a(this.b, str);
                if (!TextUtils.isEmpty(strA)) {
                    str = str + strA;
                }
            }
            if (com.mbridge.msdk.util.b.a()) {
                str = q.a(this.f, str);
            }
            JumpLoaderResult jumpLoaderResult = new JumpLoaderResult();
            i iVar = new i();
            try {
            } catch (Exception e) {
                e = e;
                scheme = "";
            }
            if (b(str)) {
                str2 = "";
                String strA2 = str;
                String host = str2;
                i2 = 0;
                while (true) {
                    if (i2 >= 10) {
                    }
                    i2++;
                }
                return jumpLoaderResult;
            }
            URI uriCreate = URI.create(str);
            scheme = uriCreate.getScheme();
            try {
                scheme2 = uriCreate.getHost();
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
            str2 = scheme2;
            scheme2 = scheme;
            String strA22 = str;
            String host2 = str2;
            i2 = 0;
            while (true) {
                if (i2 >= 10) {
                    break;
                }
                if (!p.this.d) {
                    return null;
                }
                p.this.h = iVar.a(strA22, z, z2, campaignEx);
                if (p.this.h != null) {
                    if (!TextUtils.isEmpty(p.this.h.h)) {
                        jumpLoaderResult.setUrl(strA22);
                        jumpLoaderResult.setExceptionMsg(p.this.h.h);
                        jumpLoaderResult.setType(1);
                        jumpLoaderResult.setHeader(p.this.h.a());
                        jumpLoaderResult.setSuccess(false);
                        if (i2 == 0) {
                            com.mbridge.msdk.click.retry.a.b().a(strA22, p.this.h.h, campaignEx, this.e, z, z2, i);
                        }
                    } else {
                        jumpLoaderResult.setSuccess(true);
                        if (!b(p.this.h.f)) {
                            if (a(p.this.h.f)) {
                                jumpLoaderResult.setjumpDone(true);
                                jumpLoaderResult.setUrl(strA22);
                                jumpLoaderResult.setContent(p.this.h.g);
                            } else {
                                jumpLoaderResult.setjumpDone(false);
                                jumpLoaderResult.setUrl(strA22);
                                if (i2 == 0) {
                                    com.mbridge.msdk.click.retry.a.b().a(strA22, "error code:" + p.this.h.f, campaignEx, this.e, z, z2, i);
                                }
                            }
                        } else {
                            jumpLoaderResult.setIs302Jump(true);
                            if (!TextUtils.isEmpty(p.this.h.f6950a)) {
                                strA22 = p.this.h.f6950a;
                                if (b(strA22)) {
                                    if (!c(strA22) || TextUtils.isEmpty(scheme2) || TextUtils.isEmpty(host2)) {
                                        break;
                                    }
                                    strA22 = scheme2 + "://" + host2 + strA22;
                                    host2 = null;
                                    scheme2 = null;
                                } else if (!b(strA22)) {
                                    try {
                                        URI uriCreate2 = URI.create(strA22);
                                        scheme2 = uriCreate2.getScheme();
                                        host2 = uriCreate2.getHost();
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                if (!a(strA22)) {
                                    if (p.this.e) {
                                        String strA3 = com.mbridge.msdk.setting.b.a(this.b, strA22);
                                        if (!TextUtils.isEmpty(strA3)) {
                                            strA22 = strA22 + strA3;
                                        }
                                    }
                                    if (com.mbridge.msdk.util.b.a()) {
                                        strA22 = q.a(this.f, strA22);
                                    }
                                    i2++;
                                } else {
                                    jumpLoaderResult.setjumpDone(true);
                                    jumpLoaderResult.setUrl(strA22);
                                    break;
                                }
                            } else {
                                jumpLoaderResult.setjumpDone(true);
                                jumpLoaderResult.setUrl(strA22);
                                break;
                            }
                        }
                    }
                } else {
                    jumpLoaderResult.setUrl(strA22);
                    jumpLoaderResult.setSuccess(false);
                    jumpLoaderResult.setMsg("request url is invalided");
                    break;
                }
            }
            return jumpLoaderResult;
            e.printStackTrace();
            str2 = scheme2;
            scheme2 = scheme;
            String strA222 = str;
            String host22 = str2;
            i2 = 0;
            while (true) {
                if (i2 >= 10) {
                }
                i2++;
            }
            return jumpLoaderResult;
        }

        /* JADX INFO: compiled from: WebViewSpiderLoader.java */
        class a implements o.f {
            a() {
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean a(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean b(String str) {
                return false;
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean c(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            @Override // com.mbridge.msdk.click.o.f
            public void a(String str, boolean z, String str2) {
                c.this.d(str);
                p.this.c.setContent(str2);
                a();
            }

            @Override // com.mbridge.msdk.click.o.f
            public void a(int i, String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    p.this.c.setExceptionMsg(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    p.this.c.setContent(str3);
                }
                c.this.d(str);
                a();
            }

            private void a() {
                synchronized (p.this) {
                    p.this.c.setSuccess(true);
                    c.this.a();
                }
            }
        }

        private boolean a(String str) {
            return u0.a.b(str);
        }
    }

    public p(Context context) {
        this.f = context;
        this.g = new com.mbridge.msdk.foundation.same.task.b(context, 2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void a(String str, g gVar, boolean z, String str2, String str3, CampaignEx campaignEx, boolean z2, boolean z3, int i) {
        com.mbridge.msdk.foundation.same.task.a cVar;
        this.b = gVar;
        this.e = z;
        com.mbridge.msdk.click.entity.b bVar = new com.mbridge.msdk.click.entity.b();
        bVar.a(this.f);
        bVar.c(str);
        bVar.b(z);
        bVar.a(str2);
        bVar.b(str3);
        bVar.a(campaignEx);
        bVar.a(z2);
        bVar.c(z3);
        bVar.a(i);
        if (str.startsWith("tcp")) {
            l lVar = new l(bVar);
            lVar.a(this.b);
            lVar.a(new a());
            cVar = lVar;
        } else {
            cVar = new c(this.f, str, str2, str3, campaignEx, z2, z3, i);
        }
        this.g.b(cVar, this);
    }

    @Override // com.mbridge.msdk.foundation.same.task.a.InterfaceC1410a
    public void a(a.b bVar) {
        if (bVar == a.b.FINISH && this.d) {
            this.i.post(new b());
        }
    }
}
