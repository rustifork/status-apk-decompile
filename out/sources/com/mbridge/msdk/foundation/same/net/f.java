package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: compiled from: SocketManager.java */
/* JADX INFO: loaded from: classes13.dex */
public class f {
    private static volatile AtomicInteger b = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThreadPoolExecutor f7470a;

    /* JADX INFO: compiled from: SocketManager.java */
    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("SocketThreadPool");
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: SocketManager.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f7472a;

        b(c cVar) {
            this.f7472a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7472a.a();
        }
    }

    /* JADX INFO: compiled from: SocketManager.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static f f7474a = new f(null);
    }

    /* synthetic */ f(a aVar) {
        this();
    }

    public static f b() {
        return d.f7474a;
    }

    private f() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
        this.f7470a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public byte[] a(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public String a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int i = gZIPInputStream.read(bArr2, 0, 1024);
            if (i > 0) {
                byteArrayOutputStream.write(bArr2, 0, i);
            } else {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
        }
    }

    public void a(String str, int i, String str2, boolean z, com.mbridge.msdk.foundation.same.net.b bVar, boolean z2) {
        if (z2) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                jSONObject.put("data", "p=" + URLEncoder.encode(v0.b(jSONObject.optString("data"), "ebmclXzZOhtU2sRlZxGL8A"), "UTF-8"));
                str2 = jSONObject.toString();
            } catch (Exception e) {
                q0.b("SocketManager", "send error", e);
            }
        }
        this.f7470a.execute(new b(new c(str, i, str2, z, bVar)));
    }

    /* JADX INFO: compiled from: SocketManager.java */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ByteBuffer f7473a;
        private String b;
        private boolean c;
        private com.mbridge.msdk.foundation.same.net.b d;
        private OutputStream e;
        private int f;
        private Socket g;
        private String h;

        c(String str, int i, String str2, boolean z, com.mbridge.msdk.foundation.same.net.b bVar) {
            this.b = str;
            this.f = i;
            this.h = str2;
            this.c = z;
            this.d = bVar;
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* JADX WARN: Type inference failed for: r13v4 */
        /* JADX WARN: Type inference failed for: r13v5 */
        /* JADX WARN: Type inference failed for: r13v6 */
        /* JADX WARN: Type inference failed for: r13v7 */
        /* JADX WARN: Type inference failed for: r13v8 */
        public void a() {
            int i;
            int length;
            try {
                Socket socket = new Socket(this.b, this.f);
                this.g = socket;
                socket.setSoTimeout(15000);
                boolean z = this.b.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().j) || this.b.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().l);
                q0.b("SocketManager", "Socket connect : " + this.b + " : " + this.f + " isAnalytics : " + z);
                this.e = this.g.getOutputStream();
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[8]);
                this.f7473a = byteBufferWrap;
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                byteBufferWrap.order(byteOrder);
                this.f7473a.put((byte) 2);
                if (TextUtils.isEmpty(this.h)) {
                    this.f7473a.put((byte) 1);
                    i = 1;
                } else {
                    i = 1;
                    this.f7473a.put(this.c ? (byte) 3 : (byte) 2);
                }
                this.f7473a.putShort((short) f.b.getAndIncrement());
                if (TextUtils.isEmpty(this.h)) {
                    this.f7473a.putInt(0);
                    this.e.write(this.f7473a.array());
                    length = 0;
                } else {
                    byte[] bArrA = this.c ? f.this.a(this.h) : this.h.getBytes();
                    length = bArrA.length;
                    this.f7473a.putInt(length);
                    this.e.write(this.f7473a.array());
                    this.e.write(bArrA);
                }
                this.e.flush();
                q0.a("SocketManager", "Socket Request : header : " + Arrays.toString(this.f7473a.array()) + " length : " + length);
                InputStream inputStream = this.g.getInputStream();
                byte[] bArr = new byte[8];
                inputStream.read(bArr, 0, 8);
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                this.f7473a = byteBufferWrap2;
                byteBufferWrap2.order(byteOrder);
                int i2 = this.f7473a.getInt(4);
                byte b = bArr[i];
                ?? r13 = b == 3 ? i : 0;
                int i3 = b == 2 ? i : 0;
                q0.b("SocketManager", "Socket Response : header : " + Arrays.toString(bArr) + " length : " + i2 + " isGzip : " + r13);
                byte[] bArr2 = new byte[i2];
                new DataInputStream(this.g.getInputStream()).readFully(bArr2);
                ?? r132 = r13;
                if (r13 == 0) {
                    r132 = r13;
                    if (i2 > 2) {
                        r132 = r13;
                        if (((bArr2[0] << 8) | (bArr2[i] & 255)) == 8075) {
                            r132 = i;
                        }
                    }
                }
                com.mbridge.msdk.foundation.same.net.b bVar = this.d;
                if (bVar == null) {
                    Socket socket2 = this.g;
                    if (socket2 != null) {
                        try {
                            socket2.close();
                            this.f7473a = null;
                            this.e.close();
                            return;
                        } catch (IOException e) {
                            q0.b("SocketManager", e.getMessage());
                            return;
                        }
                    }
                    return;
                }
                if (i3 != 0 && i2 == 0) {
                    bVar.onSuccess(e.a(null, new com.mbridge.msdk.foundation.same.net.toolbox.a(204, null, null)));
                    Socket socket3 = this.g;
                    if (socket3 != null) {
                        try {
                            socket3.close();
                            this.f7473a = null;
                            this.e.close();
                            return;
                        } catch (IOException e2) {
                            q0.b("SocketManager", e2.getMessage());
                            return;
                        }
                    }
                    return;
                }
                if (i2 < i) {
                    a("The response data less than 1");
                    Socket socket4 = this.g;
                    if (socket4 != null) {
                        try {
                            socket4.close();
                            this.f7473a = null;
                            this.e.close();
                            return;
                        } catch (IOException e3) {
                            q0.b("SocketManager", e3.getMessage());
                            return;
                        }
                    }
                    return;
                }
                if (z) {
                    if (bArr2[0] == 1) {
                        bVar.onSuccess(e.a(null, new com.mbridge.msdk.foundation.same.net.toolbox.a(200, null, null)));
                    } else {
                        a("The server returns fail");
                    }
                    Socket socket5 = this.g;
                    if (socket5 != null) {
                        try {
                            socket5.close();
                            this.f7473a = null;
                            this.e.close();
                            return;
                        } catch (IOException e4) {
                            q0.b("SocketManager", e4.getMessage());
                            return;
                        }
                    }
                    return;
                }
                try {
                    String strA = r132 != 0 ? f.this.a(bArr2) : new String(bArr2);
                    JSONObject jSONObject = !TextUtils.isEmpty(strA) ? new JSONObject(strA) : null;
                    q0.b("SocketManager", "Socket Response length : " + i2 + ServerSentEventKt.SPACE + strA.length());
                    this.d.onSuccess(e.a(jSONObject, new com.mbridge.msdk.foundation.same.net.toolbox.a(200, null, null)));
                } catch (Throwable th) {
                    String message = th.getMessage();
                    q0.b("SocketManager", th.getMessage());
                    if (TextUtils.isEmpty(message)) {
                        message = "The JSON data is illegal";
                    }
                    a(message);
                }
                inputStream.close();
                Socket socket6 = this.g;
                if (socket6 != null) {
                    try {
                        socket6.close();
                        this.f7473a = null;
                        this.e.close();
                    } catch (IOException e5) {
                        q0.b("SocketManager", e5.getMessage());
                    }
                }
            } catch (Throwable th2) {
                try {
                    String message2 = th2.getMessage();
                    q0.a("SocketManager", "Socket exception: " + message2);
                    a(message2);
                    Socket socket7 = this.g;
                    if (socket7 != null) {
                        try {
                            socket7.close();
                            this.f7473a = null;
                            this.e.close();
                        } catch (IOException e6) {
                            q0.b("SocketManager", e6.getMessage());
                        }
                    }
                } catch (Throwable th3) {
                    Socket socket8 = this.g;
                    if (socket8 == null) {
                        throw th3;
                    }
                    try {
                        socket8.close();
                        this.f7473a = null;
                        this.e.close();
                        throw th3;
                    } catch (IOException e7) {
                        q0.b("SocketManager", e7.getMessage());
                        throw th3;
                    }
                }
            }
        }

        private void a(String str) {
            if (this.d != null) {
                if (TextUtils.isEmpty(str)) {
                    str = "Unknown exception";
                }
                this.d.onError(new com.mbridge.msdk.foundation.same.net.exception.a(13, new com.mbridge.msdk.foundation.same.net.toolbox.a(404, str.getBytes(), null)));
            }
        }
    }
}
