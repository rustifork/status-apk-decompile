package com.apollographql.apollo.api;

import com.apollographql.apollo.api.DefaultUpload;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: FileUpload.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"toUpload", "Lcom/apollographql/apollo/api/DefaultUpload;", "Ljava/io/File;", "contentType", "", "apollo-api"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FileUpload {
    public static final DefaultUpload toUpload(final File file, String contentType) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        DefaultUpload.Builder builderContentType = new DefaultUpload.Builder().content(new Function1() { // from class: com.apollographql.apollo.api.FileUpload$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileUpload.toUpload$lambda$1(file, (BufferedSink) obj);
            }
        }).contentLength(file.length()).contentType(contentType);
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return builderContentType.fileName(name).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toUpload$lambda$1(File file, BufferedSink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(file));
        try {
            sink.writeAll(bufferedSourceBuffer);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedSourceBuffer, null);
            return Unit.INSTANCE;
        } finally {
        }
    }
}
