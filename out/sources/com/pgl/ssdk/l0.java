package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.google.common.net.HttpHeaders;
import io.bidmachine.util.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f9877a;
    private Context c;
    private int d;
    private int e;
    private byte[] f;
    private HttpURLConnection b = null;
    private int g = -1;
    private byte[] h = null;
    private int i = 10000;
    private int j = 0;
    private int k = 2;
    private boolean l = true;
    private Runnable m = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l0.this.c() || l0.this.j >= l0.this.k) {
                return;
            }
            l0.c(l0.this);
            q0.a(this);
        }
    }

    public l0(Context context) {
        this.c = context;
    }

    static /* synthetic */ int c(l0 l0Var) {
        int i = l0Var.j;
        l0Var.j = i + 1;
        return i;
    }

    abstract String a();

    abstract void a(int i, byte[] bArr);

    public static synchronized void a(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(f9877a)) {
            f9877a = str;
        }
    }

    private void b() {
        Object obj;
        if (this.b == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(f9877a)) {
                jSONObject.put("ipv6", f9877a);
            }
            if (!TextUtils.isEmpty(com.pgl.ssdk.ces.b.f())) {
                jSONObject.put("gaid", com.pgl.ssdk.ces.b.f());
            }
            jSONObject.put("region", m0.a());
            Pair<Integer, String> pairA = p0.a(jSONObject.toString());
            if (pairA == null || (obj = pairA.first) == null || pairA.second == null) {
                return;
            }
            this.b.addRequestProperty("cypher", String.valueOf(obj));
            this.b.addRequestProperty("transfer-param", (String) pairA.second);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bc A[Catch: all -> 0x00d0, PHI: r0
      0x00bc: PHI (r0v14 java.io.InputStream) = (r0v13 java.io.InputStream), (r0v20 java.io.InputStream) binds: [B:30:0x00b9, B:27:0x00b5] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x00d0, blocks: (B:3:0x0004, B:5:0x0010, B:10:0x001f, B:12:0x003a, B:14:0x0042, B:15:0x004a, B:17:0x0053, B:19:0x0066, B:21:0x0083, B:23:0x0086, B:24:0x009c, B:33:0x00bf, B:32:0x00bc, B:18:0x005e), top: B:44:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean c() {
        InputStream inputStream;
        try {
            String strA = m0.a(this.c);
            if (TextUtils.isEmpty(strA)) {
                m0.b(this.c);
                HttpURLConnection httpURLConnection = this.b;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    this.b = null;
                }
                return false;
            }
            String strConcat = strA + a();
            if (!strConcat.startsWith("https://") && !strConcat.startsWith("http://")) {
                strConcat = "https://".concat(String.valueOf(strConcat));
            }
            URL url = new URL(strConcat);
            if (this.l) {
                this.b = (HttpURLConnection) url.openConnection(Proxy.NO_PROXY);
            } else {
                this.b = (HttpURLConnection) url.openConnection();
            }
            this.b.setConnectTimeout(this.i);
            this.b.setReadTimeout(this.i);
            a(this.d);
            b(this.e);
            byte[] bArr = this.f;
            if (bArr != null && bArr.length > 0) {
                this.b.setDoOutput(true);
                OutputStream outputStream = this.b.getOutputStream();
                outputStream.write(this.f);
                outputStream.flush();
                outputStream.close();
            }
            this.b.connect();
            try {
                this.g = this.b.getResponseCode();
                inputStream = this.b.getInputStream();
            } catch (Throwable unused) {
                inputStream = null;
            }
            try {
                this.h = a(inputStream);
            } catch (Throwable unused2) {
                if (inputStream != null) {
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            a(this.g, this.h);
            HttpURLConnection httpURLConnection2 = this.b;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
                this.b = null;
            }
            return true;
        } catch (Throwable unused3) {
            HttpURLConnection httpURLConnection3 = this.b;
            if (httpURLConnection3 != null) {
                httpURLConnection3.disconnect();
                this.b = null;
            }
            m0.b(this.c);
            return false;
        }
    }

    private void a(int i) throws ProtocolException {
        this.b.setRequestMethod(i != 1 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? "GET" : "TRACE" : "HEAD" : "DELETE" : "PUT" : "POST");
    }

    private byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr, 0, 1024);
            if (i > 0) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public void a(int i, int i2, byte[] bArr) {
        b(i, i2, bArr);
        q0.a(this.m);
    }

    private void b(int i) {
        String str = i != 1 ? i != 2 ? "" : MimeTypes.APPLICATION_OCTET_STREAM : "application/json; charset=utf-8";
        if (!str.isEmpty()) {
            this.b.addRequestProperty("Content-Type", str);
        }
        String strB = m0.b();
        if (strB != null) {
            this.b.addRequestProperty("x-pangle-target-idc", strB);
        }
        b();
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                this.b.addRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, Locale.getDefault().toString() + com.amazon.a.a.o.b.f.f4369a + language + ";q=0.9");
            } else {
                this.b.addRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, Locale.getDefault().toString() + com.amazon.a.a.o.b.f.f4369a + language + ";q=0.9,en-US;q=0.6,en;q=0.4");
            }
        } catch (Throwable unused) {
        }
    }

    private void b(int i, int i2, byte[] bArr) {
        this.d = i;
        this.e = i2;
        this.f = bArr;
    }
}
