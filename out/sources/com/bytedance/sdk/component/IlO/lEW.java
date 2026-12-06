package com.bytedance.sdk.component.IlO;

import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
class lEW {
    private rp IlO;

    static lEW IlO(rp rpVar) {
        return new lEW(rpVar);
    }

    private lEW(rp rpVar) {
        this.IlO = rpVar;
    }

    <T> T IlO(String str, Type type) throws JSONException {
        IlO(str);
        if (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) {
            return (T) new JSONObject(str);
        }
        return (T) this.IlO.IlO(str, type);
    }

    <T> String IlO(T t) {
        String string;
        if (t == null) {
            return "{}";
        }
        if ((t instanceof JSONObject) || (t instanceof JSONArray)) {
            string = t.toString();
        } else {
            string = this.IlO.IlO(t);
        }
        IlO(string);
        return string;
    }

    private static void IlO(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        DmF.IlO(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(String.valueOf(str))));
    }
}
