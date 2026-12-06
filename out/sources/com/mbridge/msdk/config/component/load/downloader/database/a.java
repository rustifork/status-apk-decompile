package com.mbridge.msdk.config.component.load.downloader.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.load.downloader.database.c;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.tools.q0;
import java.net.URL;

/* JADX INFO: compiled from: DatabaseHelper.java */
/* JADX INFO: loaded from: classes13.dex */
public class a implements com.mbridge.msdk.config.component.load.downloader.database.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f7099a;
    private final Handler b;
    private final String c = com.mbridge.msdk.config.component.database.c.TABLE_FILE_DB;
    private volatile SQLiteDatabase d;

    /* JADX INFO: renamed from: com.mbridge.msdk.config.component.load.downloader.database.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DatabaseHelper.java */
    class RunnableC1387a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f7100a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        RunnableC1387a(c.a aVar, String str, String str2) {
            this.f7100a = aVar;
            this.b = str;
            this.c = str2;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00cb A[Catch: all -> 0x00db, TRY_LEAVE, TryCatch #1 {all -> 0x00db, blocks: (B:35:0x00c7, B:37:0x00cb), top: B:54:0x00c7 }] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
        /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            Cursor cursor;
            c.a aVar;
            c.a aVar2;
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.d)) {
                a aVar3 = a.this;
                aVar3.d = aVar3.f7099a.getWritableDatabase();
            }
            com.mbridge.msdk.config.component.load.downloader.database.b bVarA = null;
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.d) || !a.this.d.isOpen()) {
                if (com.mbridge.msdk.config.component.load.downloader.utils.a.a(this.f7100a)) {
                    this.f7100a.a(null);
                    return;
                }
                return;
            }
            try {
                String str = this.b;
                if (TextUtils.isEmpty(str)) {
                    try {
                        URL url = new URL(this.c);
                        str = url.getProtocol() + "://" + url.getHost() + url.getPath();
                    } catch (Throwable th) {
                        q0.b(IDatabaseHelper.TAG, th.getMessage());
                    }
                }
                Cursor cursorRawQuery = a.this.d.rawQuery("SELECT * FROM " + a.this.c + " WHERE cacheKey = ? AND status = 1 LIMIT 1", new String[]{str});
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            bVarA = com.mbridge.msdk.config.component.load.downloader.database.b.a(cursorRawQuery);
                        }
                    } catch (Exception e) {
                        cursor = cursorRawQuery;
                        e = e;
                        try {
                            if (MBridgeConstans.DEBUG) {
                            }
                            if (cursor != null) {
                            }
                            aVar2 = this.f7100a;
                            if (aVar2 == null) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            aVar = this.f7100a;
                            if (aVar != null) {
                                aVar.a(null);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        cursor = cursorRawQuery;
                        th = th3;
                        if (cursor != null) {
                        }
                        aVar = this.f7100a;
                        if (aVar != null) {
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                aVar2 = this.f7100a;
                if (aVar2 == null) {
                    return;
                }
            } catch (Exception e2) {
                e = e2;
                cursor = null;
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
                if (cursor != null) {
                    cursor.close();
                }
                aVar2 = this.f7100a;
                if (aVar2 == null) {
                    return;
                }
                aVar2.a(bVarA);
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
                if (cursor != null) {
                }
                aVar = this.f7100a;
                if (aVar != null) {
                }
                throw th;
            }
            aVar2.a(bVarA);
        }
    }

    /* JADX INFO: compiled from: DatabaseHelper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.b f7101a;

        b(com.mbridge.msdk.config.component.load.downloader.database.b bVar) {
            this.f7101a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.d)) {
                a aVar = a.this;
                aVar.d = aVar.f7099a.getWritableDatabase();
            }
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.d) || !a.this.d.isOpen()) {
                return;
            }
            try {
                try {
                    a.this.d.beginTransaction();
                    a.this.d.insertWithOnConflict(a.this.c, null, com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f7101a), 4);
                    a.this.d.setTransactionSuccessful();
                } catch (Exception e) {
                    q0.b(IDatabaseHelper.TAG, e.getMessage());
                    try {
                        if (a.this.d.inTransaction()) {
                            a.this.d.endTransaction();
                        }
                    } catch (Throwable th) {
                        q0.b(IDatabaseHelper.TAG, th.getMessage());
                    }
                }
            } finally {
                try {
                    if (a.this.d.inTransaction()) {
                        a.this.d.endTransaction();
                    }
                } catch (Throwable th2) {
                    q0.b(IDatabaseHelper.TAG, th2.getMessage());
                }
            }
        }
    }

    /* JADX INFO: compiled from: DatabaseHelper.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.b f7102a;

        c(com.mbridge.msdk.config.component.load.downloader.database.b bVar) {
            this.f7102a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.d)) {
                a aVar = a.this;
                aVar.d = aVar.f7099a.getWritableDatabase();
            }
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.this.d) || !a.this.d.isOpen()) {
                return;
            }
            try {
                if (!TextUtils.isEmpty(this.f7102a.b())) {
                    a.this.d.update(a.this.c, com.mbridge.msdk.config.component.load.downloader.database.b.b(this.f7102a), "cacheKey = ? ", new String[]{this.f7102a.b()});
                } else {
                    if (TextUtils.isEmpty(this.f7102a.f())) {
                        return;
                    }
                    a.this.d.update(a.this.c, com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f7102a), "originalURL = ? ", new String[]{this.f7102a.f()});
                }
            } catch (Exception e) {
                q0.b(IDatabaseHelper.TAG, e.getMessage());
            }
        }
    }

    public a(Handler handler, d dVar) {
        this.b = handler;
        this.f7099a = dVar;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(String str, String str2, c.a aVar) {
        this.b.post(new RunnableC1387a(aVar, str2, str));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(com.mbridge.msdk.config.component.load.downloader.database.b bVar) {
        this.b.postAtFrontOfQueue(new b(bVar));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(com.mbridge.msdk.config.component.load.downloader.database.b bVar, String str) {
        this.b.post(new c(bVar));
    }
}
