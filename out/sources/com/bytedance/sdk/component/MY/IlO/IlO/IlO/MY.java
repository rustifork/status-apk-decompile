package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.hp;
import com.bytedance.sdk.component.MY.IlO.lEW;
import com.bytedance.sdk.component.MY.IlO.rp;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements com.bytedance.sdk.component.MY.IlO.MY {
    private static List<Object> tV;
    private AtomicBoolean EO = new AtomicBoolean(false);
    rp IlO;
    com.bytedance.sdk.component.MY.IlO.tV MY;

    static {
        try {
            tV = new ArrayList();
            Class<?> cls = Class.forName("com.android.okhttp.Protocol");
            Enum enumValueOf = Enum.valueOf(cls, "HTTP_1_1");
            if (enumValueOf != null) {
                tV.add(enumValueOf);
            }
            Enum enumValueOf2 = Enum.valueOf(cls, "HTTP_2");
            if (enumValueOf2 != null) {
                tV.add(enumValueOf2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    MY(rp rpVar, com.bytedance.sdk.component.MY.IlO.tV tVVar) {
        this.IlO = rpVar;
        this.MY = tVVar;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY
    public rp IlO() {
        return this.IlO;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY
    public bWL MY() throws IOException {
        rp rpVar = this.IlO;
        if (rpVar != null && rpVar.MY != null) {
            if (this.IlO.MY.bWL() == 0) {
                this.IlO.MY.ea();
            }
            this.IlO.MY.IlO();
        }
        this.MY.EO().remove(this);
        this.MY.tV().add(this);
        com.bytedance.sdk.component.MY.IlO.tV tVVar = this.MY;
        if ((tVVar instanceof vCE) && (tVVar.EO().size() + this.MY.tV().size() > this.MY.IlO() || this.EO.get())) {
            this.MY.tV().remove(this);
            return new lEW(lEW.IlO, "Maximum number of requests exceeded", this.IlO);
        }
        try {
            if (this.IlO.IlO != null && this.IlO.IlO.IlO != null && this.IlO.IlO.IlO.size() > 0) {
                ArrayList arrayList = new ArrayList(this.IlO.IlO.IlO);
                arrayList.add(new com.bytedance.sdk.component.MY.IlO.lEW() { // from class: com.bytedance.sdk.component.MY.IlO.IlO.IlO.MY.1
                    @Override // com.bytedance.sdk.component.MY.IlO.lEW
                    public bWL IlO(lEW.IlO ilO) throws IOException {
                        return MY.this.IlO(ilO.IlO());
                    }
                });
                return ((com.bytedance.sdk.component.MY.IlO.lEW) arrayList.get(0)).IlO(new EO(arrayList, this.IlO));
            }
            return IlO(this.IlO);
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    private boolean IlO(hp hpVar) {
        rp rpVar;
        return hpVar != null && (rpVar = this.IlO) != null && "POST".equalsIgnoreCase(rpVar.EO()) && hpVar.vCE == hp.IlO.BYTE_ARRAY_TYPE && hpVar.Cc != null && hpVar.Cc.length > 0;
    }

    private boolean MY(hp hpVar) {
        rp rpVar;
        return (hpVar == null || (rpVar = this.IlO) == null || !"POST".equalsIgnoreCase(rpVar.EO()) || hpVar.vCE != hp.IlO.STRING_TYPE || TextUtils.isEmpty(hpVar.tV)) ? false : true;
    }

    public bWL IlO(rp rpVar) throws IOException {
        return IlO(rpVar, com.bytedance.sdk.component.Bc.IlO.Cc());
    }

    public bWL IlO(rp rpVar, boolean z) throws IOException {
        HttpURLConnection httpURLConnection;
        IOException e;
        String strIlO;
        int responseCode = lEW.IlO;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(rpVar.MY().IlO().toString()).openConnection();
                if (z) {
                    try {
                        if (!"setting".equals(rpVar.vCE()) && !"gecko".equals(rpVar.vCE()) && !"load_ug_t".equals(rpVar.vCE())) {
                            IlO(httpURLConnection);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (responseCode == -1 && z) {
                            return IlO(rpVar, false);
                        }
                        strIlO = IlO(httpURLConnection, e);
                    } catch (Exception e3) {
                        e = e3;
                        httpURLConnection2 = httpURLConnection;
                        strIlO = IlO(httpURLConnection2, e);
                    }
                }
                if (rpVar.tV() != null && rpVar.tV().size() > 0) {
                    for (Map.Entry<String, List<String>> entry : rpVar.tV().entrySet()) {
                        String key = entry.getKey();
                        for (String str : entry.getValue()) {
                            if ("_disable_retry".equals(key) && "1".equals(str)) {
                                MY(httpURLConnection);
                            } else {
                                httpURLConnection.addRequestProperty(key, str);
                            }
                        }
                    }
                }
                if (rpVar.IlO != null) {
                    if (rpVar.IlO.EO != null) {
                        httpURLConnection.setConnectTimeout((int) rpVar.IlO.EO.toMillis(rpVar.IlO.MY));
                    }
                    if (rpVar.IlO.EO != null) {
                        httpURLConnection.setReadTimeout((int) rpVar.IlO.Cc.toMillis(rpVar.IlO.tV));
                    }
                }
                if (rpVar.lEW() == null) {
                    httpURLConnection.setRequestMethod("GET");
                } else {
                    if (!Cc() && rpVar.lEW().EO != null) {
                        httpURLConnection.addRequestProperty("Content-Type", rpVar.lEW().EO.IlO());
                    }
                    httpURLConnection.setRequestMethod(rpVar.EO());
                    if ("POST".equalsIgnoreCase(rpVar.EO())) {
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        if (IlO(rpVar.lEW())) {
                            outputStream.write(rpVar.lEW().Cc);
                        } else if (MY(rpVar.lEW())) {
                            outputStream.write(rpVar.lEW().tV.getBytes());
                        }
                        outputStream.flush();
                        outputStream.close();
                    }
                }
                if (rpVar != null && rpVar.MY != null) {
                    rpVar.MY.MY();
                }
                httpURLConnection.connect();
                if (rpVar != null && rpVar.MY != null) {
                    rpVar.MY.EO();
                }
                responseCode = httpURLConnection.getResponseCode();
                if (rpVar != null && rpVar.MY != null) {
                    rpVar.MY.Cc();
                }
            } finally {
                this.MY.tV().remove(this);
            }
        } catch (IOException e4) {
            httpURLConnection = null;
            e = e4;
        } catch (Exception e5) {
            e = e5;
        }
        if (!this.EO.get()) {
            return new lEW(httpURLConnection, rpVar);
        }
        httpURLConnection.disconnect();
        this.MY.tV().remove(this);
        strIlO = "internal error";
        return new lEW(responseCode, strIlO, rpVar);
    }

    private static String IlO(HttpURLConnection httpURLConnection, Exception exc) {
        try {
            return httpURLConnection.getErrorStream().toString();
        } catch (Throwable unused) {
            return exc.getMessage();
        }
    }

    private static void IlO(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (tV.size() == 2) {
                obj2.getClass().getDeclaredMethod("setProtocols", List.class).invoke(obj2, tV);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static void MY(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", Boolean.TYPE).invoke(obj2, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    private boolean Cc() {
        if (this.IlO.tV() == null) {
            return false;
        }
        return this.IlO.tV().containsKey("Content-Type");
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY
    public void IlO(final com.bytedance.sdk.component.MY.IlO.EO eo) {
        rp rpVar = this.IlO;
        if (rpVar != null && rpVar.MY != null) {
            this.IlO.MY.ea();
        }
        this.MY.MY().submit(new com.bytedance.sdk.component.lEW.EO.MY(this.IlO.Bc(), this.IlO.vCE()) { // from class: com.bytedance.sdk.component.MY.IlO.IlO.IlO.MY.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    bWL bwlMY = MY.this.MY();
                    if (bwlMY == null) {
                        eo.IlO(MY.this, new IOException("response is null"));
                    } else {
                        eo.IlO(MY.this, bwlMY);
                    }
                } catch (IOException e) {
                    eo.IlO(MY.this, e);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY
    public void EO() {
        this.EO.set(true);
    }

    /* JADX INFO: renamed from: tV, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.MY.IlO.MY clone() {
        return new MY(this.IlO, this.MY);
    }
}
