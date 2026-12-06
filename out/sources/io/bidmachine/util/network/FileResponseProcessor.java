package io.bidmachine.util.network;

import android.content.Context;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.io.InputStream;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileResponseProcessor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0002\u0010\u0006B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\bJ\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lio/bidmachine/util/network/FileResponseProcessor;", "Lio/bidmachine/util/network/ResponseProcessor;", "Ljava/io/File;", "context", "Landroid/content/Context;", "file", "(Landroid/content/Context;Ljava/io/File;)V", "tempDir", "(Landroid/content/Context;Ljava/io/File;Ljava/io/File;)V", "applicationContext", "process", "urlConnection", "Ljava/net/URLConnection;", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FileResponseProcessor implements ResponseProcessor<File> {
    private final Context applicationContext;
    private final File file;
    private final File tempDir;

    public FileResponseProcessor(Context context, File file, File file2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.tempDir = file2;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
    }

    public /* synthetic */ FileResponseProcessor(Context context, File file, File file2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, file, (i & 4) != 0 ? null : file2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FileResponseProcessor(Context context, File file) {
        this(context, file, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.bidmachine.util.network.ResponseProcessor
    public File process(URLConnection urlConnection) throws Throwable {
        Intrinsics.checkNotNullParameter(urlConnection, "urlConnection");
        File cacheDir = this.tempDir;
        if (cacheDir == null) {
            cacheDir = this.applicationContext.getCacheDir();
        }
        if (cacheDir == null) {
            throw new IllegalStateException("Can't create temp file, temp dir is null".toString());
        }
        cacheDir.mkdirs();
        if (!cacheDir.exists()) {
            throw new IllegalStateException(("Can't create temp dir " + cacheDir.getPath()).toString());
        }
        File fileCreateTempFile$default = FileUtilsKt.createTempFile$default(cacheDir, null, 1, null);
        long contentLength = urlConnection.getContentLength();
        try {
            InputStream inputStream = urlConnection.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "urlConnection.getInputStream()");
            if (UtilsKt.readIntoFile(inputStream, fileCreateTempFile$default) != contentLength) {
                throw new IllegalStateException("The downloaded file size does not match the stated size".toString());
            }
            File parentFile = this.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File parentFile2 = this.file.getParentFile();
            if (parentFile2 == null || !parentFile2.exists()) {
                StringBuilder sb = new StringBuilder("Can't create target file dir ");
                File parentFile3 = this.file.getParentFile();
                throw new IllegalStateException(sb.append(parentFile3 != null ? parentFile3.getPath() : null).toString().toString());
            }
            if (!fileCreateTempFile$default.renameTo(this.file) && !FileUtilsKt.hasContent(this.file)) {
                throw new IllegalStateException("Can't rename temp file".toString());
            }
            return this.file;
        } catch (Throwable th) {
            FileUtilsKt.deleteFile(fileCreateTempFile$default);
            throw th;
        }
    }
}
