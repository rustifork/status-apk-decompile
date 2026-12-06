package com.mbridge.msdk.tracker.network.toolbox;

import android.os.SystemClock;
import android.text.TextUtils;
import com.mbridge.msdk.tracker.network.b0;
import com.mbridge.msdk.tracker.network.p;
import com.mbridge.msdk.tracker.network.q;
import com.mbridge.msdk.tracker.network.t;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: BasicNetwork.java */
/* JADX INFO: loaded from: classes14.dex */
public class b implements com.mbridge.msdk.tracker.network.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f8183a;
    protected final c b;

    public b(a aVar) {
        this(aVar, new c(4096));
    }

    private static p b(t<?> tVar) {
        if (tVar == null) {
            return null;
        }
        try {
            if (!tVar.a() || TextUtils.isEmpty(tVar.t())) {
                return null;
            }
            p pVar = new p(tVar.p(), tVar.g() == 0 ? "GET" : "POST");
            pVar.d("queue");
            pVar.e(tVar.d("local_id"));
            pVar.a(tVar.d("ad_type"));
            pVar.i(tVar.r());
            tVar.a(pVar);
            return pVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // com.mbridge.msdk.tracker.network.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q a(t<?> tVar) throws b0 {
        g gVarA;
        byte[] bArr;
        IOException iOException;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        p pVarB = b(tVar);
        while (true) {
            Collections.emptyList();
            try {
                gVarA = this.f8183a.a(tVar, f.a(tVar.d()));
            } catch (IOException e) {
                e = e;
                gVarA = null;
                bArr = null;
            }
            try {
                int iD = gVarA.d();
                a(pVarB, iD);
                List<com.mbridge.msdk.tracker.network.g> listC = gVarA.c();
                if (iD == 304) {
                    return k.a(tVar, SystemClock.elapsedRealtime() - jElapsedRealtime, listC);
                }
                InputStream inputStreamA = gVarA.a();
                byte[] bArrA = inputStreamA != null ? k.a(inputStreamA, gVarA.b(), this.b, pVarB) : new byte[0];
                try {
                    k.a(SystemClock.elapsedRealtime() - jElapsedRealtime, tVar, bArrA, iD);
                    if (iD < 200 || iD > 299) {
                        throw new IOException();
                    }
                    a(pVarB, 1, null);
                    return new q(iD, bArrA, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listC);
                } catch (IOException e2) {
                    iOException = e2;
                    bArr = bArrA;
                    a(pVarB, !TextUtils.equals(iOException.getMessage(), "timeout") ? 3 : 2, iOException);
                    k.a(tVar, k.a(tVar, iOException, jElapsedRealtime, gVarA, bArr));
                }
            } catch (IOException e3) {
                e = e3;
                bArr = null;
                iOException = e;
                a(pVarB, !TextUtils.equals(iOException.getMessage(), "timeout") ? 3 : 2, iOException);
                k.a(tVar, k.a(tVar, iOException, jElapsedRealtime, gVarA, bArr));
            }
            a(pVarB, !TextUtils.equals(iOException.getMessage(), "timeout") ? 3 : 2, iOException);
            k.a(tVar, k.a(tVar, iOException, jElapsedRealtime, gVarA, bArr));
        }
    }

    public b(a aVar, c cVar) {
        this.f8183a = aVar;
        this.b = cVar;
    }

    private static void a(p pVar, int i, Exception exc) {
        if (pVar != null) {
            try {
                pVar.a(exc);
                pVar.a(i);
            } catch (Exception unused) {
            }
        }
    }

    private static void a(p pVar, int i) {
        if (pVar != null) {
            try {
                pVar.b(i);
            } catch (Exception unused) {
            }
        }
    }
}
