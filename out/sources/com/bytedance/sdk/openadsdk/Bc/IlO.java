package com.bytedance.sdk.openadsdk.Bc;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.MY.IlO.Cc;
import com.bytedance.sdk.component.MY.IlO.DmF;
import com.bytedance.sdk.component.MY.IlO.EO;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.hp;
import com.bytedance.sdk.component.MY.IlO.rp;
import com.bytedance.sdk.component.MY.IlO.vCE;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class IlO implements INetWork {
    protected EV IlO = new EV.IlO().IlO(10, TimeUnit.SECONDS).MY(10, TimeUnit.SECONDS).EO(10, TimeUnit.SECONDS).IlO();
    protected EV MY = new EV.IlO().IlO(10, TimeUnit.SECONDS).MY(30, TimeUnit.SECONDS).EO(30, TimeUnit.SECONDS).IlO();

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void syncDoGet(final String str) {
        this.IlO.IlO(new rp.IlO().IlO().MY(str).IlO("gecko").MY()).IlO(new EO() { // from class: com.bytedance.sdk.openadsdk.Bc.IlO.1
            @Override // com.bytedance.sdk.component.MY.IlO.EO
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, bWL bwl) throws IOException {
            }

            @Override // com.bytedance.sdk.component.MY.IlO.EO
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, IOException iOException) {
            }
        });
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        bWL bwlMY = this.IlO.IlO(new rp.IlO().IlO().MY(str).IlO("gecko").MY()).MY();
        return new Response(IlO(bwlMY.Bc()), bwlMY.EO() == 200 ? bwlMY.vCE().MY() : null, bwlMY.EO(), bwlMY.Cc());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        Cc.IlO ilO = new Cc.IlO();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                ilO.IlO((String) pair.first, (String) pair.second);
            }
        }
        bWL bwlMY = this.IlO.IlO(new rp.IlO().MY(str).IlO((hp) ilO.IlO()).IlO("gecko").MY()).MY();
        return new Response(IlO(bwlMY.Bc()), bwlMY.EO() == 200 ? bwlMY.vCE().MY() : null, bwlMY.EO(), bwlMY.Cc());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        bWL bwlMY = this.IlO.IlO(new rp.IlO().MY(str).IlO(hp.IlO(DmF.IlO("application/json; charset=utf-8"), str2)).IlO("gecko").MY()).MY();
        return new Response(IlO(bwlMY.Bc()), bwlMY.EO() == 200 ? bwlMY.vCE().MY() : null, bwlMY.EO(), bwlMY.Cc());
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0081: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:25:0x0081 */
    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Exception {
        Exception e;
        Closeable closeable;
        int iEO;
        BufferedInputStream bufferedInputStream;
        Closeable closeable2 = null;
        int i = 0;
        try {
            try {
                try {
                    bWL bwlMY = this.MY.IlO(new rp.IlO().IlO().IlO("gecko").MY(str).MY()).MY();
                    iEO = bwlMY.EO();
                    try {
                        bufferedInputStream = new BufferedInputStream(bwlMY.vCE().EO());
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable;
                    CloseableUtils.close(closeable2);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i2 = bufferedInputStream.read(bArr, 0, 2048);
                    if (i2 != -1) {
                        bufferOutputStream.write(bArr, 0, i2);
                    } else {
                        CloseableUtils.close(bufferedInputStream);
                        return;
                    }
                }
            } catch (Exception e4) {
                e = e4;
                i = iEO;
                throw new RuntimeException("downloadFile failed, code: " + i + ", url:" + str + ", caused by:" + e.getMessage(), e);
            }
        } catch (Throwable th2) {
            th = th2;
            CloseableUtils.close(closeable2);
            throw th;
        }
    }

    private Map<String, String> IlO(vCE vce) {
        if (vce == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < vce.IlO(); i++) {
            map.put(vce.IlO(i), vce.MY(i));
        }
        return map;
    }
}
