package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Zh {
    public static Yh a(String content, String markupType) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(markupType, "markupType");
        int iHashCode = markupType.hashCode();
        if (iHashCode != -1084172778) {
            if (iHashCode != 3213227) {
                if (iHashCode == 1236050372 && markupType.equals("htmlUrl")) {
                    return new C5024z8(content);
                }
            } else if (markupType.equals("html")) {
                return new C4996y8(content);
            }
        } else if (markupType.equals("inmobiJson")) {
            return new X9(content);
        }
        throw new IllegalArgumentException("Unsupported markup type: " + markupType);
    }
}
