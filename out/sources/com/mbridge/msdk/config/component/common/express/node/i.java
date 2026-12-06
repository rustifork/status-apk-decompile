package com.mbridge.msdk.config.component.common.express.node;

/* JADX INFO: compiled from: ValueNode.java */
/* JADX INFO: loaded from: classes13.dex */
public class i extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f7006a;

    public i(String str) {
        this.f7006a = str;
    }

    @Override // com.mbridge.msdk.config.component.common.express.node.d
    public Object a(com.mbridge.msdk.config.component.common.express.d dVar, com.mbridge.msdk.config.component.common.express.e eVar, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        Object objSubstring;
        if (this.f7006a.startsWith("$")) {
            objSubstring = com.mbridge.msdk.config.component.common.express.c.a(this.f7006a, aVar);
        } else if (this.f7006a.startsWith("\\") && this.f7006a.endsWith("\\\"")) {
            objSubstring = new StringBuilder().append(this.f7006a.substring(1, r2.length() - 2)).append("\"").toString();
        } else if (this.f7006a.startsWith("\"") && this.f7006a.endsWith("\"")) {
            String str = this.f7006a;
            objSubstring = str.substring(1, str.length() - 1);
        } else {
            objSubstring = this.f7006a;
        }
        if (eVar != com.mbridge.msdk.config.component.common.express.e.ASSIGNMENT) {
            return objSubstring;
        }
        com.mbridge.msdk.config.component.common.express.entities.a aVar2 = new com.mbridge.msdk.config.component.common.express.entities.a();
        aVar2.a(aVar);
        aVar2.a(this.f7006a.substring(1));
        return aVar2;
    }
}
