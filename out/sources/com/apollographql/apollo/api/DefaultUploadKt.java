package com.apollographql.apollo.api;

import kotlin.Metadata;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: DefaultUpload.concurrent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"com/apollographql/apollo/api/DefaultUploadKt__DefaultUpload_concurrentKt"}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class DefaultUploadKt {
    public static final Upload toUpload(Path path, String str, FileSystem fileSystem) {
        return DefaultUploadKt__DefaultUpload_concurrentKt.toUpload(path, str, fileSystem);
    }
}
