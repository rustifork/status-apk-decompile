package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import com.bytedance.sdk.component.MY.IlO.ea;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes9.dex */
public class DmF extends ea {
    HttpURLConnection IlO;
    InputStream MY;

    DmF(HttpURLConnection httpURLConnection) throws IOException {
        this.IlO = httpURLConnection;
        this.MY = new Bc(httpURLConnection.getInputStream(), httpURLConnection);
    }

    DmF(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.IlO = httpURLConnection;
        this.MY = new Bc(inputStream, httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.MY.IlO.ea
    public long IlO() {
        try {
            return this.IlO.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.MY.IlO.ea
    public String MY() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.MY));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    stringBuffer.append(line + "\n");
                } else {
                    String string = stringBuffer.toString();
                    close();
                    return string;
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.MY.IlO.ea, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.MY.close();
            this.IlO.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.MY.IlO.ea
    public InputStream EO() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.ea
    public byte[] tV() {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i = this.MY.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.MY.IlO.ea
    public com.bytedance.sdk.component.MY.IlO.DmF Cc() {
        if (this.IlO.getContentType() != null) {
            return com.bytedance.sdk.component.MY.IlO.DmF.IlO(this.IlO.getContentType());
        }
        return null;
    }
}
