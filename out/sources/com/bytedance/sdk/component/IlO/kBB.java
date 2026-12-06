package com.bytedance.sdk.component.IlO;

import io.ktor.client.utils.CacheControl;

/* JADX INFO: loaded from: classes9.dex */
public enum kBB {
    PUBLIC,
    PROTECTED,
    PRIVATE;

    @Override // java.lang.Enum
    public String toString() {
        if (this == PRIVATE) {
            return CacheControl.PRIVATE;
        }
        if (this == PROTECTED) {
            return "protected";
        }
        return CacheControl.PUBLIC;
    }
}
