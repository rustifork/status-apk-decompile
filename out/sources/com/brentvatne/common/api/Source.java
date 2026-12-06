package com.brentvatne.common.api;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.brentvatne.common.toolbox.DebugLog;
import com.brentvatne.common.toolbox.ReactBridgeUtils;
import com.facebook.common.util.UriUtil;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.share.internal.ShareConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Source.kt */
/* JADX INFO: loaded from: classes9.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 [2\u00020\u0001:\u0002Z[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010U\u001a\u00020\u0014H\u0016J\u0013\u0010V\u001a\u00020\r2\b\u0010W\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u000e\u0010X\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0016\"\u0004\b/\u0010\u0018R\u001d\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000501¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u000e\"\u0004\b<\u0010\u0010R\u001c\u0010=\u001a\u0004\u0018\u00010>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010C\u001a\u0004\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001c\u0010O\u001a\u0004\u0018\u00010PX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T¨\u0006\\"}, d2 = {"Lcom/brentvatne/common/api/Source;", "", "<init>", "()V", "uriString", "", "uri", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", Source.PROP_SRC_IS_LOCAL_ASSET_FILE, "", "()Z", "setLocalAssetFile", "(Z)V", Source.PROP_SRC_IS_ASSET, "setAsset", "startPositionMs", "", "getStartPositionMs", "()I", "setStartPositionMs", "(I)V", "cropStartMs", "getCropStartMs", "setCropStartMs", "cropEndMs", "getCropEndMs", "setCropEndMs", Source.PROP_SRC_CONTENT_START_TIME, "getContentStartTime", "setContentStartTime", ShareConstants.MEDIA_EXTENSION, "getExtension", "()Ljava/lang/String;", "setExtension", "(Ljava/lang/String;)V", "metadata", "Lcom/brentvatne/common/api/Source$Metadata;", "getMetadata", "()Lcom/brentvatne/common/api/Source$Metadata;", "setMetadata", "(Lcom/brentvatne/common/api/Source$Metadata;)V", Source.PROP_SRC_MIN_LOAD_RETRY_COUNT, "getMinLoadRetryCount", "setMinLoadRetryCount", "headers", "", "getHeaders", "()Ljava/util/Map;", "drmProps", "Lcom/brentvatne/common/api/DRMProps;", "getDrmProps", "()Lcom/brentvatne/common/api/DRMProps;", "setDrmProps", "(Lcom/brentvatne/common/api/DRMProps;)V", Source.PROP_SRC_TEXT_TRACKS_ALLOW_CHUNKLESS_PREPARATION, "getTextTracksAllowChunklessPreparation", "setTextTracksAllowChunklessPreparation", "cmcdProps", "Lcom/brentvatne/common/api/CMCDProps;", "getCmcdProps", "()Lcom/brentvatne/common/api/CMCDProps;", "setCmcdProps", "(Lcom/brentvatne/common/api/CMCDProps;)V", "adsProps", "Lcom/brentvatne/common/api/AdsProps;", "getAdsProps", "()Lcom/brentvatne/common/api/AdsProps;", "setAdsProps", "(Lcom/brentvatne/common/api/AdsProps;)V", Source.PROP_SRC_BUFFER_CONFIG, "Lcom/brentvatne/common/api/BufferConfig;", "getBufferConfig", "()Lcom/brentvatne/common/api/BufferConfig;", "setBufferConfig", "(Lcom/brentvatne/common/api/BufferConfig;)V", "sideLoadedTextTracks", "Lcom/brentvatne/common/api/SideLoadedTextTrackList;", "getSideLoadedTextTracks", "()Lcom/brentvatne/common/api/SideLoadedTextTrackList;", "setSideLoadedTextTracks", "(Lcom/brentvatne/common/api/SideLoadedTextTrackList;)V", "hashCode", "equals", "other", "isEquals", "source", "Metadata", "Companion", "react-native-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Source {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String PROP_SRC_ADS = "ad";
    private static final String PROP_SRC_BUFFER_CONFIG = "bufferConfig";
    private static final String PROP_SRC_CMCD = "cmcd";
    private static final String PROP_SRC_CONTENT_START_TIME = "contentStartTime";
    private static final String PROP_SRC_CROP_END = "cropEnd";
    private static final String PROP_SRC_CROP_START = "cropStart";
    private static final String PROP_SRC_DRM = "drm";
    private static final String PROP_SRC_HEADERS = "requestHeaders";
    private static final String PROP_SRC_IS_ASSET = "isAsset";
    private static final String PROP_SRC_IS_LOCAL_ASSET_FILE = "isLocalAssetFile";
    private static final String PROP_SRC_METADATA = "metadata";
    private static final String PROP_SRC_MIN_LOAD_RETRY_COUNT = "minLoadRetryCount";
    private static final String PROP_SRC_START_POSITION = "startPosition";
    private static final String PROP_SRC_TEXT_TRACKS = "textTracks";
    private static final String PROP_SRC_TEXT_TRACKS_ALLOW_CHUNKLESS_PREPARATION = "textTracksAllowChunklessPreparation";
    private static final String PROP_SRC_TYPE = "type";
    private static final String PROP_SRC_URI = "uri";
    private static final String TAG = "Source";
    private AdsProps adsProps;
    private CMCDProps cmcdProps;
    private DRMProps drmProps;
    private String extension;
    private boolean isAsset;
    private boolean isLocalAssetFile;
    private Metadata metadata;
    private SideLoadedTextTrackList sideLoadedTextTracks;
    private boolean textTracksAllowChunklessPreparation;
    private Uri uri;
    private String uriString;
    private int startPositionMs = -1;
    private int cropStartMs = -1;
    private int cropEndMs = -1;
    private int contentStartTime = -1;
    private int minLoadRetryCount = 3;
    private final Map<String, String> headers = new HashMap();
    private BufferConfig bufferConfig = new BufferConfig();

    @JvmStatic
    public static final Source parse(ReadableMap readableMap, Context context) {
        return INSTANCE.parse(readableMap, context);
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final void setUri(Uri uri) {
        this.uri = uri;
    }

    /* JADX INFO: renamed from: isLocalAssetFile, reason: from getter */
    public final boolean getIsLocalAssetFile() {
        return this.isLocalAssetFile;
    }

    public final void setLocalAssetFile(boolean z) {
        this.isLocalAssetFile = z;
    }

    /* JADX INFO: renamed from: isAsset, reason: from getter */
    public final boolean getIsAsset() {
        return this.isAsset;
    }

    public final void setAsset(boolean z) {
        this.isAsset = z;
    }

    public final int getStartPositionMs() {
        return this.startPositionMs;
    }

    public final void setStartPositionMs(int i) {
        this.startPositionMs = i;
    }

    public final int getCropStartMs() {
        return this.cropStartMs;
    }

    public final void setCropStartMs(int i) {
        this.cropStartMs = i;
    }

    public final int getCropEndMs() {
        return this.cropEndMs;
    }

    public final void setCropEndMs(int i) {
        this.cropEndMs = i;
    }

    public final int getContentStartTime() {
        return this.contentStartTime;
    }

    public final void setContentStartTime(int i) {
        this.contentStartTime = i;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final void setExtension(String str) {
        this.extension = str;
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final void setMetadata(Metadata metadata) {
        this.metadata = metadata;
    }

    public final int getMinLoadRetryCount() {
        return this.minLoadRetryCount;
    }

    public final void setMinLoadRetryCount(int i) {
        this.minLoadRetryCount = i;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final DRMProps getDrmProps() {
        return this.drmProps;
    }

    public final void setDrmProps(DRMProps dRMProps) {
        this.drmProps = dRMProps;
    }

    public final boolean getTextTracksAllowChunklessPreparation() {
        return this.textTracksAllowChunklessPreparation;
    }

    public final void setTextTracksAllowChunklessPreparation(boolean z) {
        this.textTracksAllowChunklessPreparation = z;
    }

    public final CMCDProps getCmcdProps() {
        return this.cmcdProps;
    }

    public final void setCmcdProps(CMCDProps cMCDProps) {
        this.cmcdProps = cMCDProps;
    }

    public final AdsProps getAdsProps() {
        return this.adsProps;
    }

    public final void setAdsProps(AdsProps adsProps) {
        this.adsProps = adsProps;
    }

    public final BufferConfig getBufferConfig() {
        return this.bufferConfig;
    }

    public final void setBufferConfig(BufferConfig bufferConfig) {
        Intrinsics.checkNotNullParameter(bufferConfig, "<set-?>");
        this.bufferConfig = bufferConfig;
    }

    public final SideLoadedTextTrackList getSideLoadedTextTracks() {
        return this.sideLoadedTextTracks;
    }

    public final void setSideLoadedTextTracks(SideLoadedTextTrackList sideLoadedTextTrackList) {
        this.sideLoadedTextTracks = sideLoadedTextTrackList;
    }

    public int hashCode() {
        return Objects.hash(this.uriString, this.uri, Integer.valueOf(this.startPositionMs), Integer.valueOf(this.cropStartMs), Integer.valueOf(this.cropEndMs), this.extension, this.metadata, this.headers, this.adsProps);
    }

    public boolean equals(Object other) {
        if (other != null && (other instanceof Source)) {
            Source source = (Source) other;
            if (Intrinsics.areEqual(this.uri, source.uri) && this.cropStartMs == source.cropStartMs && this.cropEndMs == source.cropEndMs && this.startPositionMs == source.startPositionMs && Intrinsics.areEqual(this.extension, source.extension) && Intrinsics.areEqual(this.drmProps, source.drmProps) && this.contentStartTime == source.contentStartTime && Intrinsics.areEqual(this.cmcdProps, source.cmcdProps) && Intrinsics.areEqual(this.sideLoadedTextTracks, source.sideLoadedTextTracks) && Intrinsics.areEqual(this.adsProps, source.adsProps) && this.minLoadRetryCount == source.minLoadRetryCount && this.isLocalAssetFile == source.isLocalAssetFile && this.isAsset == source.isAsset && Intrinsics.areEqual(this.bufferConfig, source.bufferConfig)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isEquals(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return Intrinsics.areEqual(this, source);
    }

    /* JADX INFO: compiled from: Source.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/brentvatne/common/api/Source$Metadata;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", Metadata.PROP_SRC_METADATA_SUBTITLE, "getSubtitle", "setSubtitle", "description", "getDescription", "setDescription", Metadata.PROP_SRC_METADATA_ARTIST, "getArtist", "setArtist", Metadata.PROP_SRC_METADATA_IMAGE_URI, "Landroid/net/Uri;", "getImageUri", "()Landroid/net/Uri;", "setImageUri", "(Landroid/net/Uri;)V", "Companion", "react-native-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Metadata {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final String PROP_SRC_METADATA_ARTIST = "artist";
        private static final String PROP_SRC_METADATA_DESCRIPTION = "description";
        private static final String PROP_SRC_METADATA_IMAGE_URI = "imageUri";
        private static final String PROP_SRC_METADATA_SUBTITLE = "subtitle";
        private static final String PROP_SRC_METADATA_TITLE = "title";
        private String artist;
        private String description;
        private Uri imageUri;
        private String subtitle;
        private String title;

        @JvmStatic
        public static final Metadata parse(ReadableMap readableMap) {
            return INSTANCE.parse(readableMap);
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final void setSubtitle(String str) {
            this.subtitle = str;
        }

        public final String getDescription() {
            return this.description;
        }

        public final void setDescription(String str) {
            this.description = str;
        }

        public final String getArtist() {
            return this.artist;
        }

        public final void setArtist(String str) {
            this.artist = str;
        }

        public final Uri getImageUri() {
            return this.imageUri;
        }

        public final void setImageUri(Uri uri) {
            this.imageUri = uri;
        }

        /* JADX INFO: compiled from: Source.kt */
        @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/brentvatne/common/api/Source$Metadata$Companion;", "", "<init>", "()V", "PROP_SRC_METADATA_TITLE", "", "PROP_SRC_METADATA_SUBTITLE", "PROP_SRC_METADATA_DESCRIPTION", "PROP_SRC_METADATA_ARTIST", "PROP_SRC_METADATA_IMAGE_URI", "parse", "Lcom/brentvatne/common/api/Source$Metadata;", "src", "Lcom/facebook/react/bridge/ReadableMap;", "react-native-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final Metadata parse(ReadableMap src) {
                if (src == null) {
                    return null;
                }
                Metadata metadata = new Metadata();
                metadata.setTitle(ReactBridgeUtils.safeGetString(src, "title"));
                metadata.setSubtitle(ReactBridgeUtils.safeGetString(src, Metadata.PROP_SRC_METADATA_SUBTITLE));
                metadata.setDescription(ReactBridgeUtils.safeGetString(src, "description"));
                metadata.setArtist(ReactBridgeUtils.safeGetString(src, Metadata.PROP_SRC_METADATA_ARTIST));
                try {
                    metadata.setImageUri(Uri.parse(ReactBridgeUtils.safeGetString(src, Metadata.PROP_SRC_METADATA_IMAGE_URI)));
                    return metadata;
                } catch (Exception unused) {
                    DebugLog.e(Source.TAG, "Could not parse imageUri in metadata");
                    return metadata;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Source.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0003J\u001a\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/brentvatne/common/api/Source$Companion;", "", "<init>", "()V", "TAG", "", "PROP_SRC_URI", "PROP_SRC_IS_LOCAL_ASSET_FILE", "PROP_SRC_IS_ASSET", "PROP_SRC_START_POSITION", "PROP_SRC_CROP_START", "PROP_SRC_CROP_END", "PROP_SRC_CONTENT_START_TIME", "PROP_SRC_TYPE", "PROP_SRC_METADATA", "PROP_SRC_HEADERS", "PROP_SRC_DRM", "PROP_SRC_CMCD", "PROP_SRC_ADS", "PROP_SRC_TEXT_TRACKS_ALLOW_CHUNKLESS_PREPARATION", "PROP_SRC_TEXT_TRACKS", "PROP_SRC_MIN_LOAD_RETRY_COUNT", "PROP_SRC_BUFFER_CONFIG", "getUriFromAssetId", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "uriString", "parse", "Lcom/brentvatne/common/api/Source;", "src", "Lcom/facebook/react/bridge/ReadableMap;", "isValidScheme", "", "scheme", "react-native-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final Uri getUriFromAssetId(Context context, String uriString) {
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            int identifier = resources.getIdentifier(uriString, "drawable", packageName);
            if (identifier == 0) {
                identifier = resources.getIdentifier(uriString, "raw", packageName);
            }
            if (identifier <= 0) {
                DebugLog.d(Source.TAG, "cannot find identifier");
                return null;
            }
            return new Uri.Builder().scheme(UriUtil.QUALIFIED_RESOURCE_SCHEME).path(String.valueOf(identifier)).build();
        }

        @JvmStatic
        public final Source parse(ReadableMap src, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Source source = new Source();
            if (src != null) {
                String strSafeGetString = ReactBridgeUtils.safeGetString(src, "uri", null);
                if (strSafeGetString != null) {
                    if (StringsKt.isBlank(strSafeGetString)) {
                        strSafeGetString = null;
                    }
                    if (strSafeGetString != null) {
                        Uri uriFromAssetId = Uri.parse(strSafeGetString);
                        if (Source.INSTANCE.isValidScheme(uriFromAssetId.getScheme()) || (uriFromAssetId = Source.INSTANCE.getUriFromAssetId(context, strSafeGetString)) != null) {
                            source.uriString = strSafeGetString;
                            source.setUri(uriFromAssetId);
                        }
                    }
                }
                source.setLocalAssetFile(ReactBridgeUtils.safeGetBool(src, Source.PROP_SRC_IS_LOCAL_ASSET_FILE, false));
                source.setAsset(ReactBridgeUtils.safeGetBool(src, Source.PROP_SRC_IS_ASSET, false));
                source.setStartPositionMs(ReactBridgeUtils.safeGetInt(src, Source.PROP_SRC_START_POSITION, -1));
                source.setCropStartMs(ReactBridgeUtils.safeGetInt(src, Source.PROP_SRC_CROP_START, -1));
                source.setCropEndMs(ReactBridgeUtils.safeGetInt(src, Source.PROP_SRC_CROP_END, -1));
                source.setContentStartTime(ReactBridgeUtils.safeGetInt(src, Source.PROP_SRC_CONTENT_START_TIME, -1));
                source.setExtension(ReactBridgeUtils.safeGetString(src, "type", null));
                source.setDrmProps(DRMProps.INSTANCE.parse(ReactBridgeUtils.safeGetMap(src, Source.PROP_SRC_DRM)));
                source.setCmcdProps(CMCDProps.INSTANCE.parse(ReactBridgeUtils.safeGetMap(src, Source.PROP_SRC_CMCD)));
                source.setTextTracksAllowChunklessPreparation(ReactBridgeUtils.safeGetBool(src, Source.PROP_SRC_TEXT_TRACKS_ALLOW_CHUNKLESS_PREPARATION, true));
                source.setSideLoadedTextTracks(SideLoadedTextTrackList.INSTANCE.parse(ReactBridgeUtils.safeGetArray(src, Source.PROP_SRC_TEXT_TRACKS)));
                source.setMinLoadRetryCount(ReactBridgeUtils.safeGetInt(src, Source.PROP_SRC_MIN_LOAD_RETRY_COUNT, 3));
                source.setBufferConfig(BufferConfig.INSTANCE.parse(ReactBridgeUtils.safeGetMap(src, Source.PROP_SRC_BUFFER_CONFIG)));
                ReadableArray readableArraySafeGetArray = ReactBridgeUtils.safeGetArray(src, "requestHeaders");
                if (readableArraySafeGetArray != null && readableArraySafeGetArray.size() > 0) {
                    int size = readableArraySafeGetArray.size();
                    for (int i = 0; i < size; i++) {
                        ReadableMap map = readableArraySafeGetArray.getMap(i);
                        String string = map != null ? map.getString("key") : null;
                        String string2 = map != null ? map.getString("value") : null;
                        if (string != null && string2 != null) {
                            source.getHeaders().put(string, string2);
                        }
                    }
                }
                source.setMetadata(Metadata.INSTANCE.parse(ReactBridgeUtils.safeGetMap(src, "metadata")));
                return source;
            }
            return source;
        }

        private final boolean isValidScheme(String scheme) {
            if (scheme == null) {
                return false;
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = scheme.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return Intrinsics.areEqual(lowerCase, "http") || Intrinsics.areEqual(lowerCase, "https") || Intrinsics.areEqual(lowerCase, "content") || Intrinsics.areEqual(lowerCase, "file") || Intrinsics.areEqual(lowerCase, "rtsp") || Intrinsics.areEqual(lowerCase, UriUtil.LOCAL_ASSET_SCHEME);
        }
    }
}
