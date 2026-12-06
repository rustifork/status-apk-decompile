package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.setting.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: UnitCacheCtroller.java */
/* JADX INFO: loaded from: classes14.dex */
public class l {
    private com.mbridge.msdk.videocommon.listener.a c;
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> e;
    private Context h;
    private String j;
    private com.mbridge.msdk.videocommon.setting.c k;
    private int m;
    private k p;
    private boolean q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<CampaignEx> f8539a = new ArrayList();
    private boolean b = true;
    private String d = "";
    private c f = new a();
    private CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> g = new CopyOnWriteArrayList<>();
    private long i = 3600;
    private int l = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    m f8540n = null;
    m o = null;

    /* JADX INFO: compiled from: UnitCacheCtroller.java */
    class a implements c {
        a() {
        }

        @Override // com.mbridge.msdk.videocommon.download.c
        public void onProgress(long j, int i) {
            if (i == 5 || i == 4) {
                l.this.b = true;
                l.this.d();
            }
            if (i == 2) {
                l.this.b = true;
            }
        }
    }

    public l(Context context, List<CampaignEx> list, String str, int i) {
        this.m = 1;
        try {
            boolean zB = j.a().b(i);
            this.q = zB;
            if (zB) {
                this.j = str;
                this.m = i;
                this.p = new k(list, str, i);
                return;
            }
        } catch (Exception unused) {
            this.p = null;
            this.q = false;
        }
        this.h = com.mbridge.msdk.foundation.controller.c.n().d();
        List<CampaignEx> list2 = this.f8539a;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.j = str;
        this.m = i;
        a(this.f8539a);
    }

    private boolean a(CampaignEx.c cVar) {
        return true;
    }

    public CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> c() {
        k kVar;
        return (!this.q || (kVar = this.p) == null) ? this.g : kVar.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x019e A[Catch: all -> 0x022c, TryCatch #1 {, blocks: (B:11:0x0016, B:13:0x001f, B:14:0x0021, B:15:0x0027, B:17:0x002d, B:20:0x0036, B:21:0x003e, B:23:0x0044, B:26:0x0054, B:29:0x005b, B:31:0x0061, B:32:0x0063, B:35:0x006f, B:36:0x007f, B:38:0x0090, B:40:0x0094, B:41:0x009c, B:42:0x00a0, B:48:0x00b5, B:50:0x00b9, B:51:0x00cd, B:53:0x00d1, B:55:0x00d7, B:57:0x00db, B:59:0x00df, B:60:0x00f3, B:62:0x00f7, B:74:0x0125, B:76:0x012a, B:78:0x0130, B:82:0x016d, B:83:0x0171, B:85:0x0176, B:89:0x017e, B:92:0x0183, B:94:0x0187, B:95:0x0190, B:97:0x0194, B:101:0x019e, B:102:0x01a2, B:104:0x01c7, B:107:0x01cc, B:109:0x01d0, B:113:0x01de, B:117:0x01e7, B:119:0x01f2, B:121:0x01f6, B:124:0x01fa, B:127:0x0200, B:129:0x020b, B:133:0x0213, B:134:0x0218, B:140:0x0225, B:139:0x0222, B:63:0x00fc, B:65:0x0100, B:69:0x0115, B:70:0x011b, B:72:0x011f, B:141:0x022a), top: B:149:0x0016, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db A[Catch: all -> 0x022c, TryCatch #1 {, blocks: (B:11:0x0016, B:13:0x001f, B:14:0x0021, B:15:0x0027, B:17:0x002d, B:20:0x0036, B:21:0x003e, B:23:0x0044, B:26:0x0054, B:29:0x005b, B:31:0x0061, B:32:0x0063, B:35:0x006f, B:36:0x007f, B:38:0x0090, B:40:0x0094, B:41:0x009c, B:42:0x00a0, B:48:0x00b5, B:50:0x00b9, B:51:0x00cd, B:53:0x00d1, B:55:0x00d7, B:57:0x00db, B:59:0x00df, B:60:0x00f3, B:62:0x00f7, B:74:0x0125, B:76:0x012a, B:78:0x0130, B:82:0x016d, B:83:0x0171, B:85:0x0176, B:89:0x017e, B:92:0x0183, B:94:0x0187, B:95:0x0190, B:97:0x0194, B:101:0x019e, B:102:0x01a2, B:104:0x01c7, B:107:0x01cc, B:109:0x01d0, B:113:0x01de, B:117:0x01e7, B:119:0x01f2, B:121:0x01f6, B:124:0x01fa, B:127:0x0200, B:129:0x020b, B:133:0x0213, B:134:0x0218, B:140:0x0225, B:139:0x0222, B:63:0x00fc, B:65:0x0100, B:69:0x0115, B:70:0x011b, B:72:0x011f, B:141:0x022a), top: B:149:0x0016, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0190 A[Catch: all -> 0x022c, TryCatch #1 {, blocks: (B:11:0x0016, B:13:0x001f, B:14:0x0021, B:15:0x0027, B:17:0x002d, B:20:0x0036, B:21:0x003e, B:23:0x0044, B:26:0x0054, B:29:0x005b, B:31:0x0061, B:32:0x0063, B:35:0x006f, B:36:0x007f, B:38:0x0090, B:40:0x0094, B:41:0x009c, B:42:0x00a0, B:48:0x00b5, B:50:0x00b9, B:51:0x00cd, B:53:0x00d1, B:55:0x00d7, B:57:0x00db, B:59:0x00df, B:60:0x00f3, B:62:0x00f7, B:74:0x0125, B:76:0x012a, B:78:0x0130, B:82:0x016d, B:83:0x0171, B:85:0x0176, B:89:0x017e, B:92:0x0183, B:94:0x0187, B:95:0x0190, B:97:0x0194, B:101:0x019e, B:102:0x01a2, B:104:0x01c7, B:107:0x01cc, B:109:0x01d0, B:113:0x01de, B:117:0x01e7, B:119:0x01f2, B:121:0x01f6, B:124:0x01fa, B:127:0x0200, B:129:0x020b, B:133:0x0213, B:134:0x0218, B:140:0x0225, B:139:0x0222, B:63:0x00fc, B:65:0x0100, B:69:0x0115, B:70:0x011b, B:72:0x011f, B:141:0x022a), top: B:149:0x0016, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        int iG;
        ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap;
        com.mbridge.msdk.videocommon.listener.a aVar;
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.j();
            return;
        }
        b();
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null) {
            synchronized (copyOnWriteArrayList) {
                if (!a(this.g)) {
                    this.b = true;
                }
                for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.g) {
                    if (map != null) {
                        Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                            if (value != null && !value.t()) {
                                if (this.m == 95) {
                                    this.b = true;
                                }
                                int iO = value.o();
                                CampaignEx campaignExH = value.h();
                                if (campaignExH != null && iO == 0) {
                                    iO = com.mbridge.msdk.videocommon.download.b.getInstance().b(campaignExH.getId(), campaignExH.getVideoUrlEncode());
                                }
                                int i = iO;
                                value.a(new b(campaignExH));
                                int iB = b(campaignExH);
                                if (this.m == 1) {
                                    if (this.f8540n == null) {
                                        this.f8540n = m.i(this.j);
                                    }
                                    iB = a(campaignExH);
                                }
                                int i2 = iB;
                                value.d(i2);
                                int i3 = this.m;
                                if (i3 == 94 || i3 == 287 || i3 == 95) {
                                    if (this.k == null) {
                                        this.k = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.n().b(), this.j, this.m == 287);
                                    }
                                    com.mbridge.msdk.videocommon.setting.c cVar = this.k;
                                    iG = cVar != null ? cVar.g() : 0;
                                } else {
                                    if (i3 == 298) {
                                        if (this.o == null) {
                                            this.o = com.mbridge.msdk.setting.i.b().d(com.mbridge.msdk.foundation.controller.c.n().b(), this.j);
                                        }
                                        m mVar = this.o;
                                        iG = mVar != null ? mVar.i() : 0;
                                        if (this.m == 1) {
                                            if (this.f8540n == null) {
                                                this.f8540n = com.mbridge.msdk.setting.i.b().d(com.mbridge.msdk.foundation.controller.c.n().b(), this.j);
                                            }
                                            m mVar2 = this.f8540n;
                                            if (mVar2 != null) {
                                                iG = mVar2.i();
                                            }
                                        }
                                    }
                                    if (this.m == 1) {
                                    }
                                }
                                value.b(iG);
                                int videoCtnType = campaignExH != null ? campaignExH.getVideoCtnType() : 1;
                                value.e(videoCtnType);
                                q0.b("UnitCacheCtroller", "ready_rate : " + i2 + " cd_rate : " + iG + " videoCtnType : " + videoCtnType);
                                if (a(value, b(campaignExH))) {
                                    String videoUrlEncode = campaignExH != null ? campaignExH.getVideoUrlEncode() : "";
                                    com.mbridge.msdk.videocommon.listener.a aVar2 = this.c;
                                    if (aVar2 != null) {
                                        int i4 = this.m;
                                        if (i4 == 297 || i4 == 298) {
                                            try {
                                                aVar2.a(videoUrlEncode);
                                            } catch (Exception e) {
                                                if (MBridgeConstans.DEBUG) {
                                                    q0.b("UnitCacheCtroller", e.getMessage());
                                                }
                                            }
                                            concurrentHashMap = this.e;
                                            if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                                                aVar = this.e.get((campaignExH != null ? campaignExH.getRequestId() : "") + "_" + campaignExH.getSecondRequestIndex());
                                                if (aVar != null) {
                                                    try {
                                                        aVar.a(videoUrlEncode);
                                                    } catch (Exception e2) {
                                                        if (MBridgeConstans.DEBUG) {
                                                            q0.b("UnitCacheCtroller", e2.getMessage());
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            concurrentHashMap = this.e;
                                            if (concurrentHashMap != null) {
                                                aVar = this.e.get((campaignExH != null ? campaignExH.getRequestId() : "") + "_" + campaignExH.getSecondRequestIndex());
                                                if (aVar != null) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (i != 1 && (i != 5 || !a(value, i2))) {
                                    if (i == 4) {
                                        continue;
                                    } else {
                                        if (m0.s(this.h) != 9 && this.l == 2) {
                                            return;
                                        }
                                        if (i == 2 || this.b) {
                                            value.a(this.f);
                                            if (a(value, i2)) {
                                                int i5 = this.m;
                                                if (i5 == 94 || i5 == 287) {
                                                    value.B();
                                                }
                                            } else {
                                                int i6 = this.m;
                                                if (i6 == 1 || i6 == 95 || i6 == 298) {
                                                    this.b = false;
                                                }
                                                value.B();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void e() {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.k();
            return;
        }
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.g) {
                        if (map != null) {
                            Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                                if (value != null && value.o() == 1) {
                                    value.c("playing and stop download");
                                    value.g();
                                    this.g.remove(map);
                                    return;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("UnitCacheCtroller", th.getMessage());
                }
            }
        }
    }

    public void f(CampaignEx campaignEx) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.h(campaignEx);
            return;
        }
        List<CampaignEx> list = this.f8539a;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        a(this.f8539a);
    }

    public void b(List<CampaignEx> list) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.a(list);
            return;
        }
        List<CampaignEx> list2 = this.f8539a;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        a(this.f8539a);
    }

    public void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.a(aVar);
        } else {
            this.c = aVar;
        }
    }

    private int c(CampaignEx campaignEx) {
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.o == null) {
                    this.o = com.mbridge.msdk.setting.i.b().d(com.mbridge.msdk.foundation.controller.c.n().b(), this.j);
                }
                return this.o.C();
            }
            if (campaignEx.getAdType() == 42) {
                return a((CampaignEx) null);
            }
            if (this.k == null) {
                this.k = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.n().b(), this.j, false);
            }
            return this.k.w();
        } catch (Throwable th) {
            q0.b("UnitCacheCtroller", th.getMessage(), th);
            return 100;
        }
    }

    public void a(String str, com.mbridge.msdk.videocommon.listener.a aVar) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.a(str, aVar);
            return;
        }
        if (this.e == null) {
            this.e = new ConcurrentHashMap<>();
        }
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.e.put(str, aVar);
    }

    /* JADX INFO: compiled from: UnitCacheCtroller.java */
    class b implements com.mbridge.msdk.videocommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f8542a;

        b(CampaignEx campaignEx) {
            this.f8542a = campaignEx;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            com.mbridge.msdk.videocommon.listener.a aVar;
            if (l.this.c != null) {
                l.this.c.a(str);
            }
            if (l.this.e == null || l.this.e.size() <= 0 || this.f8542a == null || (aVar = (com.mbridge.msdk.videocommon.listener.a) l.this.e.get(this.f8542a.getRequestId() + "_" + this.f8542a.getSecondRequestIndex())) == null) {
                return;
            }
            aVar.a(str);
            l.this.e.remove(this.f8542a.getRequestId() + "_" + this.f8542a.getSecondRequestIndex());
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            com.mbridge.msdk.videocommon.listener.a aVar;
            if (l.this.c != null) {
                l.this.c.a(str, str2);
            }
            CampaignEx campaignEx = this.f8542a;
            if (campaignEx == null || campaignEx.getRsIgnoreCheckRule() == null || this.f8542a.getRsIgnoreCheckRule().size() <= 0 || !this.f8542a.getRsIgnoreCheckRule().contains(0)) {
                if (l.this.e == null || l.this.e.size() <= 0 || this.f8542a == null || (aVar = (com.mbridge.msdk.videocommon.listener.a) l.this.e.get(this.f8542a.getRequestId() + "_" + this.f8542a.getSecondRequestIndex())) == null) {
                    return;
                }
                aVar.a(str, str2);
                l.this.e.remove(this.f8542a.getRequestId() + "_" + this.f8542a.getSecondRequestIndex());
                return;
            }
            q0.c("UnitCacheCtroller", "Is not check video download status");
        }
    }

    public void b() {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList;
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.a();
            return;
        }
        if (s0.a().a("u_n_c_e_d", true) || (copyOnWriteArrayList = this.g) == null) {
            return;
        }
        try {
            synchronized (copyOnWriteArrayList) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = 0;
                while (i < this.g.size()) {
                    Map<String, com.mbridge.msdk.videocommon.download.a> map = this.g.get(i);
                    Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                        if (value != null) {
                            if (jCurrentTimeMillis - value.n() > this.i * 1000 && value.o() == 1) {
                                value.c("download timeout");
                                value.c(this.l);
                                value.g();
                                this.g.remove(map);
                                i--;
                            }
                            if (value.o() != 1 && value.o() != 5 && value.o() != 0) {
                                value.g();
                                this.g.remove(map);
                                i--;
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(List<CampaignEx> list) {
        String str;
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList;
        if (list == null || list.size() == 0) {
            return;
        }
        if (list.get(0) != null) {
            this.d = list.get(0).getCurrentLocalRid();
        }
        a();
        b();
        int i = this.m;
        if (i == 1) {
            try {
                if (!TextUtils.isEmpty(this.j)) {
                    m mVarE = com.mbridge.msdk.setting.i.b().e(com.mbridge.msdk.foundation.controller.c.n().b(), this.j);
                    this.f8540n = mVarE;
                    if (mVarE == null) {
                        this.f8540n = m.i(this.j);
                    }
                    m mVar = this.f8540n;
                    if (mVar != null) {
                        this.i = mVar.p();
                        this.l = this.f8540n.q();
                    }
                }
            } catch (Exception unused) {
                q0.b("UnitCacheCtroller", "make sure your had put native video jar into your project");
                return;
            }
        } else if (i == 287) {
            try {
                com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
                if (aVarC == null) {
                    com.mbridge.msdk.videocommon.setting.b.b().a();
                }
                if (aVarC != null) {
                    this.i = aVarC.c();
                }
                if (!TextUtils.isEmpty(this.j)) {
                    this.k = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), this.j);
                }
                com.mbridge.msdk.videocommon.setting.c cVar = this.k;
                if (cVar != null) {
                    this.l = cVar.l();
                }
            } catch (Exception unused2) {
                q0.b("UnitCacheCtroller", "make sure your had put reward jar into your project");
                return;
            }
        } else if (i == 298) {
            m mVarA = com.mbridge.msdk.setting.i.b().a(com.mbridge.msdk.foundation.controller.c.n().b(), this.j);
            this.o = mVarA;
            if (mVarA == null) {
                this.o = com.mbridge.msdk.setting.i.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), this.j);
            }
            m mVar2 = this.o;
            if (mVar2 != null) {
                this.i = mVar2.p();
                this.l = this.o.q();
            }
        } else if (i != 94) {
            if (i == 95) {
                try {
                    if (!TextUtils.isEmpty(this.j)) {
                        m mVarE2 = com.mbridge.msdk.setting.i.b().e(com.mbridge.msdk.foundation.controller.c.n().b(), this.j);
                        if (mVarE2 == null) {
                            mVarE2 = m.j(this.j);
                        }
                        if (mVarE2 != null) {
                            this.i = mVarE2.p();
                            this.l = mVarE2.q();
                        }
                    }
                } catch (Exception unused3) {
                    q0.b("UnitCacheCtroller", "make sure your had put feeds jar into your project");
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = list.get(i2);
            if (campaignEx != null) {
                int i3 = this.m;
                if (i3 != 94 && i3 != 287) {
                    str = campaignEx.getId() + campaignEx.getVideoUrlEncode() + campaignEx.getBidToken();
                } else {
                    str = campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
                }
                if ((d(campaignEx) || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && (copyOnWriteArrayList = this.g) != null) {
                    synchronized (copyOnWriteArrayList) {
                        int i4 = 0;
                        while (true) {
                            try {
                                if (i4 < this.g.size()) {
                                    Map<String, com.mbridge.msdk.videocommon.download.a> map = this.g.get(i4);
                                    if (map == null || !map.containsKey(str)) {
                                        i4++;
                                    } else {
                                        com.mbridge.msdk.videocommon.download.a aVar = map.get(str);
                                        if (aVar != null) {
                                            aVar.e(campaignEx);
                                            aVar.c(this.l);
                                            aVar.b(false);
                                            map.remove(str);
                                            map.put(str, aVar);
                                            this.g.set(i4, map);
                                        }
                                        e(campaignEx);
                                    }
                                } else {
                                    com.mbridge.msdk.videocommon.download.a aVar2 = new com.mbridge.msdk.videocommon.download.a(this.h, campaignEx, this.j, this.l);
                                    aVar2.c(this.l);
                                    aVar2.a(this.m);
                                    HashMap map2 = new HashMap();
                                    map2.put(str, aVar2);
                                    this.g.add(map2);
                                    break;
                                }
                            } finally {
                            }
                        }
                    }
                }
            }
        }
        List<CampaignEx> list2 = this.f8539a;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        this.f8539a.clear();
    }

    private void e(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("cache", 1);
                eVar.a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(b(campaignEx)));
                if (b(campaignEx) == 100) {
                    eVar.a("resumed_breakpoint", "2");
                } else {
                    eVar.a("resumed_breakpoint", "1");
                }
                eVar.a("resource_type", 4);
                eVar.a("scenes", "1");
                eVar.a("url", campaignEx.getVideoUrlEncode());
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_download_start", campaignEx, eVar);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    private int b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return c(campaignEx);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015f A[Catch: Exception -> 0x02a6, all -> 0x02a8, TRY_ENTER, TryCatch #1 {all -> 0x02a8, blocks: (B:11:0x001b, B:15:0x0027, B:17:0x0033, B:28:0x006e, B:29:0x0073, B:31:0x007b, B:32:0x008b, B:34:0x0091, B:36:0x009f, B:40:0x00a9, B:41:0x00b3, B:43:0x00b9, B:49:0x00da, B:52:0x00e2, B:55:0x00e9, B:57:0x00f9, B:58:0x0101, B:87:0x015f, B:89:0x0171, B:91:0x017b, B:95:0x0182, B:97:0x0188, B:139:0x0220, B:99:0x0195, B:101:0x019d, B:103:0x019f, B:105:0x01a5, B:107:0x01ab, B:109:0x01ad, B:112:0x01b0, B:114:0x01bd, B:116:0x01c7, B:118:0x01d4, B:124:0x01ee, B:126:0x01f4, B:128:0x01fa, B:130:0x0203, B:132:0x0205, B:138:0x0218, B:143:0x0230, B:146:0x023b, B:148:0x023f, B:150:0x0249, B:152:0x024f, B:154:0x0255, B:156:0x0257, B:159:0x0261, B:161:0x026b, B:163:0x0271, B:165:0x0277, B:62:0x010f, B:64:0x0115, B:66:0x011f, B:69:0x0128, B:71:0x012e, B:73:0x0134, B:75:0x013f, B:77:0x0145, B:79:0x014b, B:81:0x014d, B:83:0x0157, B:85:0x015d, B:183:0x02ad, B:184:0x02b0, B:19:0x0035, B:21:0x0041, B:27:0x0057, B:174:0x029d, B:175:0x02a4, B:25:0x004b), top: B:190:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0182 A[Catch: Exception -> 0x02a6, all -> 0x02a8, TRY_ENTER, TryCatch #1 {all -> 0x02a8, blocks: (B:11:0x001b, B:15:0x0027, B:17:0x0033, B:28:0x006e, B:29:0x0073, B:31:0x007b, B:32:0x008b, B:34:0x0091, B:36:0x009f, B:40:0x00a9, B:41:0x00b3, B:43:0x00b9, B:49:0x00da, B:52:0x00e2, B:55:0x00e9, B:57:0x00f9, B:58:0x0101, B:87:0x015f, B:89:0x0171, B:91:0x017b, B:95:0x0182, B:97:0x0188, B:139:0x0220, B:99:0x0195, B:101:0x019d, B:103:0x019f, B:105:0x01a5, B:107:0x01ab, B:109:0x01ad, B:112:0x01b0, B:114:0x01bd, B:116:0x01c7, B:118:0x01d4, B:124:0x01ee, B:126:0x01f4, B:128:0x01fa, B:130:0x0203, B:132:0x0205, B:138:0x0218, B:143:0x0230, B:146:0x023b, B:148:0x023f, B:150:0x0249, B:152:0x024f, B:154:0x0255, B:156:0x0257, B:159:0x0261, B:161:0x026b, B:163:0x0271, B:165:0x0277, B:62:0x010f, B:64:0x0115, B:66:0x011f, B:69:0x0128, B:71:0x012e, B:73:0x0134, B:75:0x013f, B:77:0x0145, B:79:0x014b, B:81:0x014d, B:83:0x0157, B:85:0x015d, B:183:0x02ad, B:184:0x02b0, B:19:0x0035, B:21:0x0041, B:27:0x0057, B:174:0x029d, B:175:0x02a4, B:25:0x004b), top: B:190:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.mbridge.msdk.videocommon.download.a b(int i, boolean z) {
        com.mbridge.msdk.videocommon.download.a aVar;
        int i2;
        char c;
        int i3;
        List<CampaignEx> listC;
        List<CampaignEx> list;
        com.mbridge.msdk.videocommon.download.a aVar2;
        int i4;
        char c2;
        int iO;
        int i5;
        k kVar;
        int i6 = i;
        boolean z2 = z;
        if (this.q && (kVar = this.p) != null) {
            return kVar.i();
        }
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        com.mbridge.msdk.videocommon.download.a aVar3 = null;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                try {
                    i2 = this.m;
                    c = 287;
                    i3 = 94;
                } catch (Exception e) {
                    e = e;
                    aVar = aVar3;
                }
                try {
                    if (i2 != 94 && i2 != 287) {
                        listC = com.mbridge.msdk.videocommon.cache.a.a().c(this.j, 1);
                        if (listC == null) {
                            return null;
                        }
                    } else {
                        List<CampaignEx> listB = com.mbridge.msdk.videocommon.cache.a.a().b(this.j, 1, z2);
                        if ((listB == null || listB.size() == 0) && (i6 == 94 || i6 == 287)) {
                            listB = com.mbridge.msdk.videocommon.cache.a.a().c(this.j, 1, z2);
                        }
                        if (listB != null) {
                            q0.a("UnitCacheCtroller", "UnitCache isReady campaignList = " + listB.size());
                            listC = listB;
                        } else {
                            q0.a("UnitCacheCtroller", "UnitCache isReady campaignList = 0");
                            return null;
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i7 = 0;
                    while (i7 < this.g.size()) {
                        Map<String, com.mbridge.msdk.videocommon.download.a> map = this.g.get(i7);
                        Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                            if (value == null || value.h() == null) {
                                list = listC;
                                aVar2 = aVar3;
                                i4 = i3;
                            } else {
                                aVar2 = aVar3;
                                CampaignEx campaignExH = value.h();
                                Iterator<CampaignEx> it2 = listC.iterator();
                                boolean z3 = false;
                                while (it2.hasNext()) {
                                    if (campaignExH.getId().equals(it2.next().getId())) {
                                        z3 = true;
                                    }
                                }
                                if (z3 && ((!z2 || campaignExH.isBidCampaign()) && (z2 || !campaignExH.isBidCampaign()))) {
                                    String str = campaignExH.getendcard_url();
                                    String videoUrlEncode = campaignExH.getVideoUrlEncode();
                                    String strJ = "";
                                    if (campaignExH.getRewardTemplateMode() != null) {
                                        strJ = campaignExH.getRewardTemplateMode().j();
                                    }
                                    String str2 = strJ;
                                    CampaignEx.c rewardTemplateMode = campaignExH.getRewardTemplateMode();
                                    if (this.m == i3 || i6 == 287) {
                                        if (TextUtils.isEmpty(str2) || str2.contains(CampaignEx.KEY_IS_CMPT_ENTRY) || a(this.m, campaignExH, str2)) {
                                            if (b(str, campaignExH)) {
                                                if (value.t()) {
                                                    value.y();
                                                } else {
                                                    if (a1.a(videoUrlEncode)) {
                                                        if (a(rewardTemplateMode)) {
                                                            return value;
                                                        }
                                                    } else if (a(value, b(campaignExH)) && a(rewardTemplateMode)) {
                                                        return value;
                                                    }
                                                    boolean zIsEmpty = TextUtils.isEmpty(value.k());
                                                    iO = value.o();
                                                    if (this.m != 298) {
                                                    }
                                                    if (iO != 5) {
                                                    }
                                                    i7--;
                                                    z2 = z;
                                                    listC = list;
                                                    aVar3 = aVar2;
                                                    c = 287;
                                                    i3 = 94;
                                                }
                                            } else {
                                                boolean zIsEmpty2 = TextUtils.isEmpty(value.k());
                                                iO = value.o();
                                                if (this.m != 298 && a(value, b(campaignExH))) {
                                                    return value;
                                                }
                                                if (iO != 5) {
                                                    if (value.t()) {
                                                        value.y();
                                                        this.g.remove(map);
                                                        list = listC;
                                                    } else {
                                                        if (zIsEmpty2) {
                                                            return (a(str, campaignExH) && a(rewardTemplateMode)) ? value : aVar2;
                                                        }
                                                        value.a(0, 0);
                                                        if (this.m == 95) {
                                                            return value;
                                                        }
                                                    }
                                                } else if (!s0.a().a("u_n_c_e_d", true)) {
                                                    long jN = value.n();
                                                    if (value.o() == 1) {
                                                        list = listC;
                                                        if (jCurrentTimeMillis - jN > this.i * 1000) {
                                                            value.c("download timeout");
                                                            value.g();
                                                            this.g.remove(map);
                                                            i7--;
                                                            int i8 = this.m;
                                                            if (i8 != 1) {
                                                                if (i8 == 94) {
                                                                }
                                                            }
                                                            z2 = z;
                                                            listC = list;
                                                            aVar3 = aVar2;
                                                            c = 287;
                                                            i3 = 94;
                                                        }
                                                    } else {
                                                        list = listC;
                                                    }
                                                    if (this.m == 95) {
                                                        if (!value.t()) {
                                                            return value;
                                                        }
                                                        value.y();
                                                        this.g.remove(map);
                                                    } else if (!s0.a().a("u_n_c_e_d", true) && (iO == 4 || iO == 2)) {
                                                        this.g.remove(map);
                                                        value.g();
                                                    } else if (iO == 1) {
                                                        if (!value.t()) {
                                                            if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY && a(value, b(campaignExH)) && a(str, campaignExH) && a(rewardTemplateMode)) {
                                                                return value;
                                                            }
                                                            i5 = this.m;
                                                            i4 = 94;
                                                            c2 = 287;
                                                            return i5 != 94 ? value : value;
                                                        }
                                                        i4 = 94;
                                                        c2 = 287;
                                                        z2 = z;
                                                        c = c2;
                                                        aVar3 = aVar2;
                                                        i3 = i4;
                                                        listC = list;
                                                    } else {
                                                        i5 = this.m;
                                                        i4 = 94;
                                                        c2 = 287;
                                                        if ((i5 != 94 || i5 == 287) && a(value, b(campaignExH)) && a(str, campaignExH) && a(rewardTemplateMode)) {
                                                        }
                                                        z2 = z;
                                                        c = c2;
                                                        aVar3 = aVar2;
                                                        i3 = i4;
                                                        listC = list;
                                                    }
                                                }
                                                i7--;
                                                z2 = z;
                                                listC = list;
                                                aVar3 = aVar2;
                                                c = 287;
                                                i3 = 94;
                                            }
                                        }
                                        list = listC;
                                        i4 = 94;
                                        c2 = 287;
                                        z2 = z;
                                        c = c2;
                                        aVar3 = aVar2;
                                        i3 = i4;
                                        listC = list;
                                    }
                                    i6 = i;
                                }
                                list = listC;
                                i4 = i3;
                            }
                            c2 = c;
                            z2 = z;
                            c = c2;
                            aVar3 = aVar2;
                            i3 = i4;
                            listC = list;
                            i6 = i;
                        }
                        i7++;
                        z2 = z;
                        i3 = i3;
                        listC = listC;
                        i6 = i;
                    }
                    aVar = aVar3;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
                return aVar;
            } finally {
            }
        }
    }

    public l(Context context, CampaignEx campaignEx, String str, int i) {
        this.m = 1;
        try {
            boolean zB = j.a().b(i);
            this.q = zB;
            if (zB) {
                this.j = str;
                this.m = i;
                this.p = new k(campaignEx, str, i);
                return;
            }
        } catch (Exception unused) {
            this.p = null;
            this.q = false;
        }
        this.h = com.mbridge.msdk.foundation.controller.c.n().d();
        List<CampaignEx> list = this.f8539a;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        this.j = str;
        this.m = i;
        a(this.f8539a);
    }

    private boolean d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private void a() {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i = 0;
                    while (i < this.g.size()) {
                        Map<String, com.mbridge.msdk.videocommon.download.a> map = this.g.get(i);
                        Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                            if (value != null && value.h() != null && value.t()) {
                                value.y();
                                this.g.remove(map);
                                i--;
                            }
                        }
                        i++;
                    }
                }
            } catch (Throwable unused) {
                q0.b("UnitCacheCtroller", "cleanDisplayTask ERROR");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0241 A[PHI: r16
      0x0241: PHI (r16v11 java.lang.String) = (r16v10 java.lang.String), (r16v10 java.lang.String), (r16v12 java.lang.String) binds: [B:127:0x0212, B:132:0x0220, B:140:0x023d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0175 A[Catch: Exception -> 0x027f, all -> 0x0293, TryCatch #0 {Exception -> 0x027f, blocks: (B:54:0x00fa, B:85:0x0166, B:87:0x0175, B:89:0x017b, B:91:0x018a, B:93:0x0192, B:95:0x0199, B:97:0x01a0, B:99:0x01a6, B:105:0x01ae, B:107:0x01bd, B:109:0x01c7, B:111:0x01d5, B:128:0x0214, B:131:0x021e, B:133:0x0222, B:135:0x022c, B:137:0x0232, B:139:0x0238, B:147:0x024f, B:149:0x0259, B:151:0x025f, B:153:0x0265, B:125:0x0201, B:57:0x0108, B:59:0x010e, B:61:0x0118, B:64:0x0121, B:66:0x0127, B:68:0x012d, B:70:0x0135, B:72:0x013b, B:74:0x0141, B:76:0x0148, B:78:0x0152, B:80:0x0158), top: B:180:0x00fa }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<com.mbridge.msdk.videocommon.download.a> a(String str, int i, boolean z, List<CampaignEx> list, boolean z2, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        long j;
        String str2;
        String str3;
        int iO;
        int i2;
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            return kVar.a(list, z2);
        }
        List<CampaignEx> list2 = list;
        ArrayList arrayList = new ArrayList();
        String str4 = "";
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null) {
            synchronized (copyOnWriteArrayList) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i3 = 0;
                    while (i3 < this.g.size()) {
                        Map<String, com.mbridge.msdk.videocommon.download.a> map = this.g.get(i3);
                        Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            try {
                                com.mbridge.msdk.videocommon.download.a value = it.next().getValue();
                                if (value != null && value.h() != null) {
                                    CampaignEx campaignExH = value.h();
                                    boolean z3 = false;
                                    for (CampaignEx campaignEx : list2) {
                                        if (campaignExH != null && campaignEx != null && !TextUtils.isEmpty(campaignExH.getRequestId()) && !TextUtils.isEmpty(campaignEx.getRequestId()) && campaignExH.getId().equals(campaignEx.getId()) && campaignExH.getRequestId().equals(campaignEx.getRequestId())) {
                                            if (!TextUtils.isEmpty(campaignEx.getNLRid())) {
                                                campaignExH.setNLRid(campaignEx.getNLRid());
                                            }
                                            z3 = true;
                                        }
                                    }
                                    if (!z3) {
                                        str4 = "campaign is not available";
                                        j = jCurrentTimeMillis;
                                    } else if ((!z || campaignExH.isBidCampaign()) && (z || !campaignExH.isBidCampaign())) {
                                        String str5 = campaignExH.getendcard_url();
                                        String videoUrlEncode = campaignExH.getVideoUrlEncode();
                                        String strJ = "";
                                        if (campaignExH.getRewardTemplateMode() != null) {
                                            strJ = campaignExH.getRewardTemplateMode().j();
                                        }
                                        String str6 = strJ;
                                        String str7 = str4;
                                        try {
                                            CampaignEx.c rewardTemplateMode = campaignExH.getRewardTemplateMode();
                                            j = jCurrentTimeMillis;
                                            if (i == 94 || i == 287) {
                                                if (!TextUtils.isEmpty(str6) && !str6.contains(CampaignEx.KEY_IS_CMPT_ENTRY) && !a(i, campaignExH, str6)) {
                                                    str3 = "template is null or download is not ready";
                                                } else {
                                                    if (b(str5, campaignExH)) {
                                                        if (value.t()) {
                                                            value.y();
                                                            str3 = "task is displayed";
                                                        } else {
                                                            if (a1.a(videoUrlEncode)) {
                                                                if (a(rewardTemplateMode)) {
                                                                    arrayList.add(value);
                                                                    str4 = str7;
                                                                } else {
                                                                    str2 = "image list is downloading or fail";
                                                                }
                                                            } else if (a(value, b(campaignExH), z2) && a(rewardTemplateMode)) {
                                                                arrayList.add(value);
                                                                str4 = str7;
                                                            } else {
                                                                str2 = "video and image list is downloading or fail";
                                                            }
                                                            jCurrentTimeMillis = j;
                                                        }
                                                    } else {
                                                        str2 = "endcard is downloading or fail";
                                                    }
                                                    str7 = str2;
                                                    boolean zIsEmpty = TextUtils.isEmpty(value.k());
                                                    iO = value.o();
                                                    if (iO != 5) {
                                                        if (value.t()) {
                                                            value.y();
                                                            this.g.remove(map);
                                                            i3--;
                                                            str3 = "task is displayed";
                                                        } else {
                                                            if (!zIsEmpty) {
                                                                value.a(0, 0);
                                                                if (i == 95) {
                                                                    arrayList.add(value);
                                                                } else {
                                                                    str3 = "resource path is not effective";
                                                                }
                                                            } else {
                                                                if (!a(str5, campaignExH) || !a(rewardTemplateMode)) {
                                                                    return null;
                                                                }
                                                                arrayList.add(value);
                                                            }
                                                            str4 = str7;
                                                        }
                                                    } else {
                                                        int i4 = i3;
                                                        if (s0.a().a("u_n_c_e_d", true)) {
                                                            i3 = i4;
                                                        } else {
                                                            long jN = value.n();
                                                            if (value.o() != 1 || j - jN <= this.i * 1000) {
                                                                i3 = i4;
                                                            } else {
                                                                value.c("download timeout");
                                                                value.g();
                                                                this.g.remove(map);
                                                                i3 = i4 - 1;
                                                                if (i != 1 && i != 94) {
                                                                    str7 = "video download time over dlct";
                                                                }
                                                                list2 = list;
                                                                str4 = "video download time over dlct";
                                                                jCurrentTimeMillis = j;
                                                            }
                                                            i2 = (iO == 4 || iO == 2) ? 1 : 1;
                                                            this.g.remove(map);
                                                            value.g();
                                                            i3--;
                                                            str3 = "video download stop or pause";
                                                        }
                                                        if (iO == i2) {
                                                            if (value.t()) {
                                                                str3 = "video was displayed";
                                                            } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                                if (a(value, b(campaignExH), z2) && a(str5, campaignExH) && a(rewardTemplateMode)) {
                                                                    arrayList.add(value);
                                                                    str4 = str7;
                                                                } else {
                                                                    str7 = "video or endcard or image list is downloading or fail";
                                                                    if (i != 94) {
                                                                        list2 = list;
                                                                        str4 = str7;
                                                                        jCurrentTimeMillis = j;
                                                                    }
                                                                    if (!a(value, b(campaignExH), z2)) {
                                                                    }
                                                                    str3 = "video or endcard or image list is downloading or fail";
                                                                }
                                                            }
                                                        } else {
                                                            if (i != 94 && i != 287) {
                                                                list2 = list;
                                                                str4 = str7;
                                                                jCurrentTimeMillis = j;
                                                            }
                                                            if (!a(value, b(campaignExH), z2) && a(str5, campaignExH) && a(rewardTemplateMode)) {
                                                                arrayList.add(value);
                                                                str4 = str7;
                                                            } else {
                                                                str3 = "video or endcard or image list is downloading or fail";
                                                            }
                                                        }
                                                    }
                                                }
                                                str4 = str3;
                                            } else {
                                                boolean zIsEmpty2 = TextUtils.isEmpty(value.k());
                                                iO = value.o();
                                                if (iO != 5) {
                                                }
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            str4 = str7;
                                            e.printStackTrace();
                                            if (arrayList.size() == 0) {
                                                eVar.a("is_ready_fail_reason", str4);
                                            }
                                            return arrayList;
                                        }
                                    } else {
                                        list2 = list;
                                    }
                                } else {
                                    j = jCurrentTimeMillis;
                                    str4 = "task or task's campaign is NULL";
                                    i3 = i3;
                                }
                                list2 = list;
                                jCurrentTimeMillis = j;
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                        i3++;
                        list2 = list;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
        }
        try {
            if (arrayList.size() == 0 && eVar != null) {
                eVar.a("is_ready_fail_reason", str4);
            }
        } catch (Throwable th) {
            q0.b("UnitCacheCtroller", th.getMessage());
        }
        return arrayList;
    }

    private boolean b(String str, CampaignEx campaignEx) {
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() == 1 && !d(campaignEx)) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
            return a1.b(H5DownLoadManager.getInstance().getH5ResAddress(str)) || a1.b(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str));
        }
        q0.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
        return true;
    }

    public void b(String str) {
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList;
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.c(str);
            return;
        }
        try {
            synchronized (this.g) {
                if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.g) != null && copyOnWriteArrayList.size() > 0) {
                    for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.g) {
                        if (map != null) {
                            for (Map.Entry<String, com.mbridge.msdk.videocommon.download.a> entry : map.entrySet()) {
                                if (entry != null && TextUtils.equals(entry.getKey(), str)) {
                                    this.g.remove(map);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.b("UnitCacheCtroller", e.getMessage());
            }
        }
    }

    public boolean a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            CampaignEx campaignEx = list.get(i);
            if (campaignEx == null || !a(new com.mbridge.msdk.videocommon.download.a(com.mbridge.msdk.foundation.controller.c.n().d(), campaignEx, str, this.l), b(campaignEx), false) || !a(campaignEx.getendcard_url(), campaignEx)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(com.mbridge.msdk.videocommon.download.a aVar, int i) {
        long jM = aVar.m();
        long j = aVar.j();
        if (TextUtils.isEmpty(aVar.i())) {
            q0.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        if (i == 0) {
            if (aVar.h() != null && !TextUtils.isEmpty(aVar.h().getVideoUrlEncode())) {
                return true;
            }
        } else if (j > 0 && jM * 100 >= j * ((long) i)) {
            if (i != 100 || aVar.o() == 5) {
                return true;
            }
            aVar.g();
            return false;
        }
        return false;
    }

    public static boolean a(com.mbridge.msdk.videocommon.download.a aVar, int i, boolean z) {
        long jM = aVar.m();
        long j = aVar.j();
        if (TextUtils.isEmpty(aVar.i())) {
            q0.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        CampaignEx campaignExH = aVar.h();
        if (campaignExH != null) {
            if (campaignExH.getRsIgnoreCheckRule() != null && campaignExH.getRsIgnoreCheckRule().size() > 0 && campaignExH.getRsIgnoreCheckRule().contains(0)) {
                q0.c("UnitCacheCtroller", "Is not check video download status");
                return true;
            }
            if (campaignExH.getIsTimeoutCheckVideoStatus() == 1 && campaignExH.getVideoCheckType() == 1) {
                return true;
            }
            if (z && campaignExH.getVideoCheckType() == 1) {
                if (i == 0) {
                    return true;
                }
                if ((j != 0 || jM != 0) && jM >= ((long) (i / 100)) * j) {
                    campaignExH.setIsTimeoutCheckVideoStatus(1);
                    return true;
                }
            }
        }
        return a(aVar, i);
    }

    private boolean a(String str, CampaignEx campaignEx) {
        try {
            if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
                return (campaignEx.isDynamicView() && !v0.l(str)) || a1.a(str) || b(str, campaignEx);
            }
            q0.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
            return true;
        } catch (Throwable th) {
            q0.b("UnitCacheCtroller", th.getMessage(), th);
            return false;
        }
    }

    private boolean a(int i, CampaignEx campaignEx, String str) {
        if (campaignEx.isDynamicView()) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
            q0.c("UnitCacheCtroller", "Is not check template download status");
            return true;
        }
        if (!TextUtils.isEmpty(str) && campaignEx.getLoadTimeoutState() == 0) {
            q0.a("UnitCacheCtroller", "check template 下载情况：" + H5DownLoadManager.getInstance().getH5ResAddress(str));
            if (H5DownLoadManager.getInstance().getH5ResAddress(str) == null) {
                return false;
            }
        }
        return true;
    }

    public com.mbridge.msdk.videocommon.download.a a(int i, boolean z) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            return kVar.d();
        }
        try {
            return b(i, z);
        } catch (Throwable th) {
            q0.b("UnitCacheCtroller", th.getMessage(), th);
            return null;
        }
    }

    public com.mbridge.msdk.videocommon.download.a a(String str) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            return kVar.a(str);
        }
        CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
            } catch (Throwable unused) {
                q0.b("UnitCacheCtroller", "failed to get campaignTast by cid");
            }
            for (Map<String, com.mbridge.msdk.videocommon.download.a> map : this.g) {
                if (map != null && map.containsKey(str)) {
                    return map.get(str);
                }
                return null;
            }
            return null;
        }
    }

    private boolean a(CopyOnWriteArrayList<Map<String, com.mbridge.msdk.videocommon.download.a>> copyOnWriteArrayList) {
        try {
            for (Map<String, com.mbridge.msdk.videocommon.download.a> map : copyOnWriteArrayList) {
                if (map != null) {
                    Iterator<Map.Entry<String, com.mbridge.msdk.videocommon.download.a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getValue().o() == 1) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private int a(CampaignEx campaignEx) {
        try {
            m mVar = this.f8540n;
            if (mVar != null) {
                return mVar.C();
            }
            return 100;
        } catch (Exception e) {
            if (!MBridgeConstans.DEBUG) {
                return 100;
            }
            q0.b("UnitCacheCtroller", e.getMessage());
            return 100;
        }
    }
}
