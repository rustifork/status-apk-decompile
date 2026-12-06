package com.mbridge.msdk.click;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.u0;
import java.net.URI;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: SocketRequestTask.java */
/* JADX INFO: loaded from: classes12.dex */
public class l extends com.mbridge.msdk.foundation.same.task.a {
    private final Context b;
    private final String c;
    private final String d;
    private final String e;
    private final CampaignEx f;
    private final boolean g;
    private final boolean h;
    private final int i;
    private final boolean j;
    private com.mbridge.msdk.click.entity.a k;
    private JumpLoaderResult l;
    private g m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f6956n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Semaphore f6955a = new Semaphore(0);
    private final o.f o = new a();

    public l(com.mbridge.msdk.click.entity.b bVar) {
        this.b = bVar.c();
        this.c = bVar.e();
        this.d = bVar.b();
        this.e = bVar.d();
        this.f = bVar.a();
        this.g = bVar.g();
        this.h = bVar.i();
        this.i = bVar.f();
        this.j = bVar.h();
    }

    @Override // com.mbridge.msdk.foundation.same.task.a
    public void cancelTask() {
    }

    @Override // com.mbridge.msdk.foundation.same.task.a
    public void pauseTask(boolean z) {
    }

    @Override // com.mbridge.msdk.foundation.same.task.a
    public void runTask() {
        JumpLoaderResult jumpLoaderResult;
        g gVar = this.m;
        if (gVar != null) {
            gVar.b(null);
        }
        JumpLoaderResult jumpLoaderResult2 = new JumpLoaderResult();
        this.l = jumpLoaderResult2;
        jumpLoaderResult2.setUrl(this.c);
        JumpLoaderResult jumpLoaderResultC = c(this.c);
        this.l = jumpLoaderResultC;
        if (jumpLoaderResultC != null && !TextUtils.isEmpty(jumpLoaderResultC.getExceptionMsg())) {
            this.l.setSuccess(true);
        }
        if (this.mState != a.b.RUNNING) {
            k kVar = this.f6956n;
            if (kVar != null) {
                kVar.a(this.l);
                return;
            }
            return;
        }
        JumpLoaderResult jumpLoaderResult3 = this.l;
        if (jumpLoaderResult3 != null && !jumpLoaderResult3.isSuccess()) {
            k kVar2 = this.f6956n;
            if (kVar2 != null) {
                kVar2.a(this.l);
                return;
            }
            return;
        }
        com.mbridge.msdk.click.entity.a aVar = this.k;
        if (aVar != null && (jumpLoaderResult = this.l) != null) {
            jumpLoaderResult.setStatusCode(aVar.f);
        }
        m.a(this.f, this.l, this.k, this.d, this.e, this.b, this.o, this.f6956n, this.f6955a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        return m.a(str, this.f, this.l);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0165 A[LOOP:0: B:16:0x003c->B:66:0x0165, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016d A[EDGE_INSN: B:73:0x016d->B:67:0x016d BREAK  A[LOOP:0: B:16:0x003c->B:66:0x0165], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private JumpLoaderResult c(String str) {
        String scheme;
        String str2;
        String strA;
        int i;
        int i2;
        String str3;
        String strA2 = a(str);
        JumpLoaderResult jumpLoaderResult = new JumpLoaderResult();
        n nVar = new n();
        i iVar = new i();
        String host = "";
        try {
        } catch (Exception e) {
            e = e;
            scheme = "";
        }
        if (!URLUtil.isNetworkUrl(strA2)) {
            str2 = "";
            strA = strA2;
            i = 0;
            while (true) {
                if (i >= 10) {
                }
                strA = a(str3);
                i++;
            }
            jumpLoaderResult.setjumpDone(true);
            jumpLoaderResult.setUrl(str3);
            return jumpLoaderResult;
        }
        URI uriCreate = URI.create(strA2);
        scheme = uriCreate.getScheme();
        try {
            host = uriCreate.getHost();
        } catch (Exception e2) {
            e = e2;
            q0.b("SocketRequestTask", e.getMessage());
        }
        str2 = host;
        host = scheme;
        strA = strA2;
        i = 0;
        while (true) {
            if (i >= 10) {
                break;
            }
            if (this.mState != a.b.RUNNING) {
                return null;
            }
            if (strA.startsWith("tcp")) {
                this.k = nVar.a(strA, this.f, this.g, this.h);
                i2 = 3;
            } else {
                this.k = iVar.a(strA, this.g, this.h, this.f);
                i2 = 1;
            }
            com.mbridge.msdk.click.entity.a aVar = this.k;
            if (aVar == null) {
                jumpLoaderResult.setUrl(strA);
                jumpLoaderResult.setSuccess(false);
                break;
            }
            if (TextUtils.isEmpty(aVar.h)) {
                int i3 = this.k.f;
                if (i3 == 200) {
                    jumpLoaderResult.setjumpDone(true);
                    jumpLoaderResult.setUrl(strA);
                    jumpLoaderResult.setSuccess(true);
                    String str4 = this.k.g;
                    jumpLoaderResult.setContent(str4 != null ? str4 : null);
                } else if (i3 == 301 || i3 == 302 || i3 == 307) {
                    jumpLoaderResult.setSuccess(true);
                    jumpLoaderResult.setIs302Jump(true);
                    if (TextUtils.isEmpty(this.k.f6950a)) {
                        jumpLoaderResult.setjumpDone(true);
                        jumpLoaderResult.setUrl(strA);
                        break;
                    }
                    str3 = this.k.f6950a;
                    if (str3.startsWith("http")) {
                        if (!u0.a.b(str3)) {
                            jumpLoaderResult.setjumpDone(true);
                            jumpLoaderResult.setUrl(str3);
                            break;
                        }
                        strA = a(str3);
                        i++;
                    } else {
                        if (!str3.startsWith(DomExceptionUtils.SEPARATOR) || TextUtils.isEmpty(host) || TextUtils.isEmpty(str2)) {
                            break;
                        }
                        str3 = host + "://" + str2 + str3;
                        str2 = null;
                        host = null;
                        if (!u0.a.b(str3)) {
                        }
                    }
                } else {
                    jumpLoaderResult.setjumpDone(false);
                    jumpLoaderResult.setUrl(strA);
                    if (i == 0) {
                        com.mbridge.msdk.click.retry.a.b().a(strA, this.k.h, this.f, this.e, this.g, this.h, this.i);
                    }
                }
            } else {
                jumpLoaderResult.setUrl(strA);
                jumpLoaderResult.setExceptionMsg(this.k.h);
                jumpLoaderResult.setType(i2);
                jumpLoaderResult.setHeader(this.k.a());
                jumpLoaderResult.setSuccess(false);
                if (i == 0) {
                    com.mbridge.msdk.click.retry.a.b().a(strA, this.k.h, this.f, this.e, this.g, this.h, this.i);
                }
            }
        }
        jumpLoaderResult.setjumpDone(true);
        jumpLoaderResult.setUrl(str3);
        return jumpLoaderResult;
        q0.b("SocketRequestTask", e.getMessage());
        str2 = host;
        host = scheme;
        strA = strA2;
        i = 0;
        while (true) {
            if (i >= 10) {
            }
            strA = a(str3);
            i++;
        }
        jumpLoaderResult.setjumpDone(true);
        jumpLoaderResult.setUrl(str3);
        return jumpLoaderResult;
    }

    /* JADX INFO: compiled from: SocketRequestTask.java */
    class a implements o.f {
        a() {
        }

        @Override // com.mbridge.msdk.click.o.f
        public boolean a(String str) {
            boolean zB = l.this.b(str);
            if (zB) {
                a();
            }
            return zB;
        }

        @Override // com.mbridge.msdk.click.o.f
        public boolean b(String str) {
            return false;
        }

        @Override // com.mbridge.msdk.click.o.f
        public boolean c(String str) {
            boolean zB = l.this.b(str);
            if (zB) {
                a();
            }
            return zB;
        }

        @Override // com.mbridge.msdk.click.o.f
        public void a(String str, boolean z, String str2) {
            l.this.b(str);
            l.this.l.setContent(str2);
            a();
        }

        private void a() {
            synchronized (this) {
                l.this.l.setSuccess(true);
                if (l.this.f6956n != null) {
                    l.this.f6956n.a(l.this.l);
                }
                l.this.a();
            }
        }

        @Override // com.mbridge.msdk.click.o.f
        public void a(int i, String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                l.this.l.setExceptionMsg(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                l.this.l.setContent(str3);
            }
            l.this.b(str);
            a();
        }
    }

    public void a(g gVar) {
        this.m = gVar;
    }

    public void a(k kVar) {
        this.f6956n = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.f6955a.release();
    }

    private String a(String str) {
        if (this.j) {
            String strA = com.mbridge.msdk.setting.b.a(this.b, str);
            if (!TextUtils.isEmpty(strA)) {
                str = str + strA;
            }
        }
        return com.mbridge.msdk.util.b.a() ? m.a(this.f, str) : str;
    }
}
