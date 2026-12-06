package com.posthog;

import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogEncryption.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/posthog/PostHogEncryption;", "", "decrypt", "Ljava/io/InputStream;", "inputStream", "encrypt", "Ljava/io/OutputStream;", "outputStream", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogEncryption {
    InputStream decrypt(InputStream inputStream);

    OutputStream encrypt(OutputStream outputStream);
}
