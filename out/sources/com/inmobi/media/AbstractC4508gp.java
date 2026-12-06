package com.inmobi.media;

import java.lang.reflect.Field;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.gp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4508gp {
    public static final void a(String str) {
        try {
            Class.forName("androidx.media3.exoplayer.ExoPlayerImpl");
            if (str == null || str.length() == 0) {
                return;
            }
            String str2 = null;
            try {
                Field declaredField = Class.forName("androidx.media3.common.MediaLibraryInfo").getDeclaredField("VERSION");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                String str3 = obj instanceof String ? (String) obj : null;
                if (str3 != null) {
                    if (!StringsKt.isBlank(str3)) {
                        str2 = str3;
                    }
                }
            } catch (Throwable unused) {
            }
            if (str2 == null) {
                throw new Jh(8800);
            }
            C4927vk c4927vkB = b(str2);
            if (c4927vkB == null) {
                throw new Jh(8802);
            }
            C4927vk c4927vkB2 = b(str);
            if (c4927vkB2 == null) {
                throw new Jh(8803);
            }
            int i = c4927vkB.f6779a;
            int i2 = c4927vkB2.f6779a;
            if (i >= i2) {
                if (i != i2 || c4927vkB.b > c4927vkB2.b) {
                    throw new Jh(8804);
                }
            }
        } catch (ClassNotFoundException unused2) {
            throw new Jh(8800);
        }
    }

    public static final C4927vk b(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 3, 2, (Object) null);
        if (listSplit$default.size() < 2) {
            return null;
        }
        int iC = c((String) listSplit$default.get(0));
        int iC2 = c((String) listSplit$default.get(1));
        int iC3 = listSplit$default.size() >= 3 ? c((String) listSplit$default.get(2)) : 0;
        if (iC < 0 || iC2 < 0) {
            return null;
        }
        return new C4927vk(iC, iC2, iC3);
    }

    public static final int c(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (!Character.isDigit(str.charAt(i))) {
                str = str.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                break;
            }
            i++;
        }
        Integer intOrNull = StringsKt.toIntOrNull(str);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }
}
