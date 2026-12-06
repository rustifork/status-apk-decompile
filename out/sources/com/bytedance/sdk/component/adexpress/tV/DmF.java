package com.bytedance.sdk.component.adexpress.tV;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
public class DmF {
    public static IlO IlO(String str) {
        IlO ilO = IlO.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        return IlO.CSS;
                    }
                    if (path.endsWith(".js")) {
                        return IlO.JS;
                    }
                    if (!path.endsWith(".jpg") && !path.endsWith(".gif") && !path.endsWith(".png") && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico")) {
                        if (path.endsWith(".html")) {
                            return IlO.HTML;
                        }
                    }
                    return IlO.IMAGE;
                }
            } catch (Throwable unused) {
            }
        }
        return ilO;
    }

    public static boolean MY(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return false;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }

    public enum IlO {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*");

        private String Cc;

        IlO(String str) {
            this.Cc = str;
        }

        public String IlO() {
            return this.Cc;
        }
    }
}
