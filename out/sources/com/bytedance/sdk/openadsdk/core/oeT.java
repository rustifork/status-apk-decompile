package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class oeT implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene IlO;

    public oeT(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        this.IlO = cryptDataScene;
    }

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject jSONObject, int i) {
        vAh.IlO(1, this.IlO, i);
        return com.bytedance.sdk.component.utils.IlO.IlO(jSONObject);
    }
}
