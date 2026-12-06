package com.mbridge.msdk.foundation.download;

/* JADX INFO: loaded from: classes13.dex */
public interface OnDownloadStateListener<T> {
    void onCancelDownload(DownloadMessage<T> downloadMessage);

    void onDownloadComplete(DownloadMessage<T> downloadMessage);

    void onDownloadError(DownloadMessage<T> downloadMessage, DownloadError downloadError);

    void onDownloadStart(DownloadMessage<T> downloadMessage);

    void onResponseStart(DownloadMessage<T> downloadMessage);
}
