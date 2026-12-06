package io.bidmachine.media3.exoplayer.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.amazon.a.a.o.b.f;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import io.bidmachine.iab.vast.tags.VastAttributes;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Metadata;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.UriUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.hls.HlsTrackMetadataEntry;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import io.bidmachine.media3.extractor.mp4.PsshAtomUtil;
import io.ktor.http.LinkHeader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes4.dex */
public final class HlsPlaylistParser implements ParsingLoadable.Parser<HlsPlaylist> {
    private static final String ATTR_CLOSED_CAPTIONS_NONE = "CLOSED-CAPTIONS=NONE";
    private static final String BOOLEAN_FALSE = "NO";
    private static final String BOOLEAN_TRUE = "YES";
    private static final String DATERANGE_CLASS_INTERSTITIALS = "com.apple.hls.interstitial";
    private static final String KEYFORMAT_IDENTITY = "identity";
    private static final String KEYFORMAT_PLAYREADY = "com.microsoft.playready";
    private static final String KEYFORMAT_WIDEVINE_PSSH_BINARY = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";
    private static final String KEYFORMAT_WIDEVINE_PSSH_JSON = "com.widevine";
    private static final String LOG_TAG = "HlsPlaylistParser";
    private static final String METHOD_AES_128 = "AES-128";
    private static final String METHOD_NONE = "NONE";
    private static final String METHOD_SAMPLE_AES = "SAMPLE-AES";
    private static final String METHOD_SAMPLE_AES_CENC = "SAMPLE-AES-CENC";
    private static final String METHOD_SAMPLE_AES_CTR = "SAMPLE-AES-CTR";
    private static final String PLAYLIST_HEADER = "#EXTM3U";
    private static final String TAG_BYTERANGE = "#EXT-X-BYTERANGE";
    private static final String TAG_DATERANGE = "#EXT-X-DATERANGE";
    private static final String TAG_DEFINE = "#EXT-X-DEFINE";
    private static final String TAG_DISCONTINUITY = "#EXT-X-DISCONTINUITY";
    private static final String TAG_DISCONTINUITY_SEQUENCE = "#EXT-X-DISCONTINUITY-SEQUENCE";
    private static final String TAG_ENDLIST = "#EXT-X-ENDLIST";
    private static final String TAG_GAP = "#EXT-X-GAP";
    private static final String TAG_IFRAME = "#EXT-X-I-FRAMES-ONLY";
    private static final String TAG_INDEPENDENT_SEGMENTS = "#EXT-X-INDEPENDENT-SEGMENTS";
    private static final String TAG_INIT_SEGMENT = "#EXT-X-MAP";
    private static final String TAG_I_FRAME_STREAM_INF = "#EXT-X-I-FRAME-STREAM-INF";
    private static final String TAG_KEY = "#EXT-X-KEY";
    private static final String TAG_MEDIA = "#EXT-X-MEDIA";
    private static final String TAG_MEDIA_DURATION = "#EXTINF";
    private static final String TAG_MEDIA_SEQUENCE = "#EXT-X-MEDIA-SEQUENCE";
    private static final String TAG_PART = "#EXT-X-PART";
    private static final String TAG_PART_INF = "#EXT-X-PART-INF";
    private static final String TAG_PLAYLIST_TYPE = "#EXT-X-PLAYLIST-TYPE";
    private static final String TAG_PREFIX = "#EXT";
    private static final String TAG_PRELOAD_HINT = "#EXT-X-PRELOAD-HINT";
    private static final String TAG_PROGRAM_DATE_TIME = "#EXT-X-PROGRAM-DATE-TIME";
    private static final String TAG_RENDITION_REPORT = "#EXT-X-RENDITION-REPORT";
    private static final String TAG_SERVER_CONTROL = "#EXT-X-SERVER-CONTROL";
    private static final String TAG_SESSION_KEY = "#EXT-X-SESSION-KEY";
    private static final String TAG_SKIP = "#EXT-X-SKIP";
    private static final String TAG_START = "#EXT-X-START";
    private static final String TAG_STREAM_INF = "#EXT-X-STREAM-INF";
    private static final String TAG_TARGET_DURATION = "#EXT-X-TARGETDURATION";
    private static final String TAG_VERSION = "#EXT-X-VERSION";
    private static final String TYPE_AUDIO = "AUDIO";
    private static final String TYPE_CLOSED_CAPTIONS = "CLOSED-CAPTIONS";
    private static final String TYPE_MAP = "MAP";
    private static final String TYPE_PART = "PART";
    private static final String TYPE_SUBTITLES = "SUBTITLES";
    private static final String TYPE_VIDEO = "VIDEO";
    private final HlsMultivariantPlaylist multivariantPlaylist;
    private final HlsMediaPlaylist previousMediaPlaylist;
    private static final Pattern REGEX_AVERAGE_BANDWIDTH = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    private static final Pattern REGEX_VIDEO = Pattern.compile("VIDEO=\"(.+?)\"");
    private static final Pattern REGEX_AUDIO = Pattern.compile("AUDIO=\"(.+?)\"");
    private static final Pattern REGEX_SUBTITLES = Pattern.compile("SUBTITLES=\"(.+?)\"");
    private static final Pattern REGEX_CLOSED_CAPTIONS = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    private static final Pattern REGEX_BANDWIDTH = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    private static final Pattern REGEX_CHANNELS = Pattern.compile("CHANNELS=\"(.+?)\"");
    private static final Pattern REGEX_VIDEO_RANGE = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    private static final Pattern REGEX_CODECS = Pattern.compile("CODECS=\"(.+?)\"");
    private static final Pattern REGEX_SUPPLEMENTAL_CODECS = Pattern.compile("SUPPLEMENTAL-CODECS=\"(.+?)\"");
    private static final Pattern REGEX_RESOLUTION = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    private static final Pattern REGEX_FRAME_RATE = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    private static final Pattern REGEX_TARGET_DURATION = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    private static final Pattern REGEX_ATTR_DURATION = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    private static final Pattern REGEX_ATTR_DURATION_PREFIXED = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");
    private static final Pattern REGEX_PART_TARGET_DURATION = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    private static final Pattern REGEX_VERSION = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    private static final Pattern REGEX_PLAYLIST_TYPE = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    private static final Pattern REGEX_CAN_SKIP_UNTIL = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    private static final Pattern REGEX_CAN_SKIP_DATE_RANGES = compileBooleanAttrPattern("CAN-SKIP-DATERANGES");
    private static final Pattern REGEX_SKIPPED_SEGMENTS = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    private static final Pattern REGEX_HOLD_BACK = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    private static final Pattern REGEX_PART_HOLD_BACK = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    private static final Pattern REGEX_CAN_BLOCK_RELOAD = compileBooleanAttrPattern("CAN-BLOCK-RELOAD");
    private static final Pattern REGEX_MEDIA_SEQUENCE = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    private static final Pattern REGEX_MEDIA_DURATION = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    private static final Pattern REGEX_MEDIA_TITLE = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    private static final Pattern REGEX_LAST_MSN = Pattern.compile("LAST-MSN=(\\d+)\\b");
    private static final Pattern REGEX_LAST_PART = Pattern.compile("LAST-PART=(\\d+)\\b");
    private static final Pattern REGEX_TIME_OFFSET = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    private static final Pattern REGEX_BYTERANGE = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    private static final Pattern REGEX_ATTR_BYTERANGE = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    private static final Pattern REGEX_BYTERANGE_START = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    private static final Pattern REGEX_BYTERANGE_LENGTH = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    private static final Pattern REGEX_METHOD = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    private static final Pattern REGEX_KEYFORMAT = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    private static final Pattern REGEX_KEYFORMATVERSIONS = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    private static final Pattern REGEX_URI = Pattern.compile("URI=\"(.+?)\"");
    private static final Pattern REGEX_IV = Pattern.compile("IV=([^,.*]+)");
    private static final Pattern REGEX_TYPE = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern REGEX_PRELOAD_HINT_TYPE = Pattern.compile("TYPE=(PART|MAP)");
    private static final Pattern REGEX_LANGUAGE = Pattern.compile("LANGUAGE=\"(.+?)\"");
    private static final Pattern REGEX_NAME = Pattern.compile("NAME=\"(.+?)\"");
    private static final Pattern REGEX_GROUP_ID = Pattern.compile("GROUP-ID=\"(.+?)\"");
    private static final Pattern REGEX_CHARACTERISTICS = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    private static final Pattern REGEX_INSTREAM_ID = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    private static final Pattern REGEX_AUTOSELECT = compileBooleanAttrPattern("AUTOSELECT");
    private static final Pattern REGEX_DEFAULT = compileBooleanAttrPattern("DEFAULT");
    private static final Pattern REGEX_FORCED = compileBooleanAttrPattern("FORCED");
    private static final Pattern REGEX_INDEPENDENT = compileBooleanAttrPattern("INDEPENDENT");
    private static final Pattern REGEX_GAP = compileBooleanAttrPattern("GAP");
    private static final Pattern REGEX_PRECISE = compileBooleanAttrPattern("PRECISE");
    private static final Pattern REGEX_VALUE = Pattern.compile("VALUE=\"(.+?)\"");
    private static final Pattern REGEX_IMPORT = Pattern.compile("IMPORT=\"(.+?)\"");
    private static final Pattern REGEX_ID = Pattern.compile("[:,]ID=\"(.+?)\"");
    private static final Pattern REGEX_CLASS = Pattern.compile("CLASS=\"(.+?)\"");
    private static final Pattern REGEX_START_DATE = Pattern.compile("START-DATE=\"(.+?)\"");
    private static final Pattern REGEX_CUE = Pattern.compile("CUE=\"(.+?)\"");
    private static final Pattern REGEX_END_DATE = Pattern.compile("END-DATE=\"(.+?)\"");
    private static final Pattern REGEX_PLANNED_DURATION = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");
    private static final Pattern REGEX_END_ON_NEXT = compileBooleanAttrPattern("END-ON-NEXT");
    private static final Pattern REGEX_ASSET_URI = Pattern.compile("X-ASSET-URI=\"(.+?)\"");
    private static final Pattern REGEX_ASSET_LIST_URI = Pattern.compile("X-ASSET-LIST=\"(.+?)\"");
    private static final Pattern REGEX_RESUME_OFFSET = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");
    private static final Pattern REGEX_PLAYOUT_LIMIT = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");
    private static final Pattern REGEX_SNAP = Pattern.compile("X-SNAP=\"(.+?)\"");
    private static final Pattern REGEX_RESTRICT = Pattern.compile("X-RESTRICT=\"(.+?)\"");
    private static final Pattern REGEX_VARIABLE_REFERENCE = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    private static final Pattern REGEX_CLIENT_DEFINED_ATTRIBUTE_PREFIX = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public static final class DeltaUpdateException extends IOException {
    }

    public HlsPlaylistParser() {
        this(HlsMultivariantPlaylist.EMPTY, null);
    }

    public HlsPlaylistParser(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        this.multivariantPlaylist = hlsMultivariantPlaylist;
        this.previousMediaPlaylist = hlsMediaPlaylist;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.bidmachine.media3.exoplayer.upstream.ParsingLoadable.Parser
    public HlsPlaylist parse(Uri uri, InputStream inputStream) throws IOException {
        String strTrim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!checkPlaylistHeader(bufferedReader)) {
                throw ParserException.createForMalformedManifest("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    strTrim = line.trim();
                    if (!strTrim.isEmpty()) {
                        if (strTrim.startsWith(TAG_STREAM_INF)) {
                            arrayDeque.add(strTrim);
                            return parseMultivariantPlaylist(new LineIterator(arrayDeque, bufferedReader), uri.toString());
                        }
                        if (strTrim.startsWith(TAG_TARGET_DURATION) || strTrim.startsWith(TAG_MEDIA_SEQUENCE) || strTrim.startsWith(TAG_MEDIA_DURATION) || strTrim.startsWith(TAG_KEY) || strTrim.startsWith(TAG_BYTERANGE) || strTrim.equals(TAG_DISCONTINUITY) || strTrim.equals(TAG_DISCONTINUITY_SEQUENCE) || strTrim.equals(TAG_ENDLIST)) {
                            break;
                        }
                        arrayDeque.add(strTrim);
                    }
                } else {
                    Util.closeQuietly(bufferedReader);
                    throw ParserException.createForMalformedManifest("Failed to parse the playlist, could not identify any tags.", null);
                }
            }
            arrayDeque.add(strTrim);
            return parseMediaPlaylist(this.multivariantPlaylist, this.previousMediaPlaylist, new LineIterator(arrayDeque, bufferedReader), uri.toString());
        } finally {
            Util.closeQuietly(bufferedReader);
        }
    }

    private static boolean checkPlaylistHeader(BufferedReader bufferedReader) throws IOException {
        int i = bufferedReader.read();
        if (i == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i = bufferedReader.read();
        }
        int iSkipIgnorableWhitespace = skipIgnorableWhitespace(bufferedReader, true, i);
        int length = PLAYLIST_HEADER.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (iSkipIgnorableWhitespace != PLAYLIST_HEADER.charAt(i2)) {
                return false;
            }
            iSkipIgnorableWhitespace = bufferedReader.read();
        }
        return Util.isLinebreak(skipIgnorableWhitespace(bufferedReader, false, iSkipIgnorableWhitespace));
    }

    private static int skipIgnorableWhitespace(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !Util.isLinebreak(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    private static boolean isDolbyVisionFormat(String str, String str2, String str3, String str4) {
        if (!MimeTypes.isDolbyVisionCodec(str2, str3)) {
            return false;
        }
        if (str3 == null) {
            return true;
        }
        if (str == null || str4 == null) {
            return false;
        }
        return (!str.equals("PQ") || str4.equals("db1p")) && (!str.equals("SDR") || str4.equals("db2g")) && (!str.equals("HLG") || str4.startsWith("db4"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x036c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static HlsMultivariantPlaylist parseMultivariantPlaylist(LineIterator lineIterator, String str) throws IOException {
        String str2;
        String stringAttr;
        String stringAttr2;
        ArrayList arrayList;
        Format.Builder language;
        Uri uriResolveToUri;
        Metadata metadata;
        ArrayList arrayList2;
        String mediaMimeType;
        ArrayList arrayList3;
        int i;
        String str3;
        ArrayList arrayList4;
        HlsMultivariantPlaylist.Variant variant;
        String mediaMimeType2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i2;
        String str4;
        String str5;
        String codecsOfType;
        String optionalStringAttr;
        int i3;
        int i4;
        Uri uriResolveToUri2;
        ArrayList arrayList11;
        int i5;
        String str6 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            ArrayList arrayList20 = arrayList16;
            if (lineIterator.hasNext()) {
                String next = lineIterator.next();
                if (next.startsWith(TAG_PREFIX)) {
                    arrayList19.add(next);
                }
                boolean zStartsWith = next.startsWith(TAG_I_FRAME_STREAM_INF);
                if (next.startsWith(TAG_DEFINE)) {
                    map2.put(parseStringAttr(next, REGEX_NAME, map2), parseStringAttr(next, REGEX_VALUE, map2));
                } else {
                    if (next.equals(TAG_INDEPENDENT_SEGMENTS)) {
                        arrayList9 = arrayList17;
                        arrayList10 = arrayList13;
                        arrayList8 = arrayList14;
                        arrayList7 = arrayList15;
                        arrayList5 = arrayList19;
                        arrayList6 = arrayList18;
                        z2 = true;
                    } else if (next.startsWith(TAG_MEDIA)) {
                        arrayList17.add(next);
                    } else if (next.startsWith(TAG_SESSION_KEY)) {
                        DrmInitData.SchemeData drmSchemeData = parseDrmSchemeData(next, parseOptionalStringAttr(next, REGEX_KEYFORMAT, "identity", map2), map2);
                        if (drmSchemeData != null) {
                            arrayList18.add(new DrmInitData(parseEncryptionScheme(parseStringAttr(next, REGEX_METHOD, map2)), drmSchemeData));
                        }
                    } else if (next.startsWith(TAG_STREAM_INF) || zStartsWith) {
                        boolean zContains = z | next.contains(ATTR_CLOSED_CAPTIONS_NONE);
                        int i6 = zStartsWith ? 16384 : 0;
                        arrayList5 = arrayList19;
                        int intAttr = parseIntAttr(next, REGEX_BANDWIDTH);
                        arrayList6 = arrayList18;
                        int optionalIntAttr = parseOptionalIntAttr(next, REGEX_AVERAGE_BANDWIDTH, -1);
                        String optionalStringAttr2 = parseOptionalStringAttr(next, REGEX_VIDEO_RANGE, map2);
                        boolean z3 = z2;
                        String optionalStringAttr3 = parseOptionalStringAttr(next, REGEX_CODECS, map2);
                        arrayList7 = arrayList15;
                        String optionalStringAttr4 = parseOptionalStringAttr(next, REGEX_SUPPLEMENTAL_CODECS, map2);
                        arrayList8 = arrayList14;
                        if (optionalStringAttr4 != null) {
                            String[] strArrSplit = Util.split(Util.splitAtFirst(optionalStringAttr4, f.f4369a)[0], DomExceptionUtils.SEPARATOR);
                            String str7 = strArrSplit[0];
                            if (strArrSplit.length > 1) {
                                str5 = strArrSplit[1];
                                arrayList9 = arrayList17;
                                arrayList10 = arrayList13;
                                str4 = str7;
                                i2 = 2;
                                codecsOfType = Util.getCodecsOfType(optionalStringAttr3, i2);
                                if (isDolbyVisionFormat(optionalStringAttr2, codecsOfType, str4, str5)) {
                                    if (str4 == null) {
                                        str4 = codecsOfType;
                                    }
                                    String codecsWithoutType = Util.getCodecsWithoutType(optionalStringAttr3, i2);
                                    optionalStringAttr3 = codecsWithoutType != null ? str4 + f.f4369a + codecsWithoutType : str4;
                                }
                                optionalStringAttr = parseOptionalStringAttr(next, REGEX_RESOLUTION, map2);
                                if (optionalStringAttr == null) {
                                    String[] strArrSplit2 = Util.split(optionalStringAttr, VastAttributes.HORIZONTAL_POSITION);
                                    int i7 = Integer.parseInt(strArrSplit2[0]);
                                    int i8 = Integer.parseInt(strArrSplit2[1]);
                                    if (i7 <= 0 || i8 <= 0) {
                                        i8 = -1;
                                        i5 = -1;
                                    } else {
                                        i5 = i7;
                                    }
                                    i4 = i8;
                                    i3 = i5;
                                } else {
                                    i3 = -1;
                                    i4 = -1;
                                }
                                String optionalStringAttr5 = parseOptionalStringAttr(next, REGEX_FRAME_RATE, map2);
                                float f = optionalStringAttr5 == null ? Float.parseFloat(optionalStringAttr5) : -1.0f;
                                String optionalStringAttr6 = parseOptionalStringAttr(next, REGEX_VIDEO, map2);
                                String optionalStringAttr7 = parseOptionalStringAttr(next, REGEX_AUDIO, map2);
                                String optionalStringAttr8 = parseOptionalStringAttr(next, REGEX_SUBTITLES, map2);
                                String optionalStringAttr9 = parseOptionalStringAttr(next, REGEX_CLOSED_CAPTIONS, map2);
                                if (!zStartsWith) {
                                    uriResolveToUri2 = UriUtil.resolveToUri(str6, parseStringAttr(next, REGEX_URI, map2));
                                } else {
                                    if (!lineIterator.hasNext()) {
                                        throw ParserException.createForMalformedManifest("#EXT-X-STREAM-INF must be followed by another line", null);
                                    }
                                    uriResolveToUri2 = UriUtil.resolveToUri(str6, replaceVariableReferences(lineIterator.next(), map2));
                                }
                                Uri uri = uriResolveToUri2;
                                arrayList12.add(new HlsMultivariantPlaylist.Variant(uri, new Format.Builder().setId(arrayList12.size()).setContainerMimeType("application/x-mpegURL").setCodecs(optionalStringAttr3).setAverageBitrate(optionalIntAttr).setPeakBitrate(intAttr).setWidth(i3).setHeight(i4).setFrameRate(f).setRoleFlags(i6).build(), optionalStringAttr6, optionalStringAttr7, optionalStringAttr8, optionalStringAttr9));
                                arrayList11 = (ArrayList) map.get(uri);
                                if (arrayList11 == null) {
                                    arrayList11 = new ArrayList();
                                    map.put(uri, arrayList11);
                                }
                                arrayList11.add(new HlsTrackMetadataEntry.VariantInfo(optionalIntAttr, intAttr, optionalStringAttr6, optionalStringAttr7, optionalStringAttr8, optionalStringAttr9));
                                z = zContains;
                                z2 = z3;
                            } else {
                                arrayList9 = arrayList17;
                                arrayList10 = arrayList13;
                                str4 = str7;
                                i2 = 2;
                            }
                        } else {
                            arrayList9 = arrayList17;
                            arrayList10 = arrayList13;
                            i2 = 2;
                            str4 = null;
                        }
                        str5 = null;
                        codecsOfType = Util.getCodecsOfType(optionalStringAttr3, i2);
                        if (isDolbyVisionFormat(optionalStringAttr2, codecsOfType, str4, str5)) {
                        }
                        optionalStringAttr = parseOptionalStringAttr(next, REGEX_RESOLUTION, map2);
                        if (optionalStringAttr == null) {
                        }
                        String optionalStringAttr52 = parseOptionalStringAttr(next, REGEX_FRAME_RATE, map2);
                        if (optionalStringAttr52 == null) {
                        }
                        String optionalStringAttr62 = parseOptionalStringAttr(next, REGEX_VIDEO, map2);
                        String optionalStringAttr72 = parseOptionalStringAttr(next, REGEX_AUDIO, map2);
                        String optionalStringAttr82 = parseOptionalStringAttr(next, REGEX_SUBTITLES, map2);
                        String optionalStringAttr92 = parseOptionalStringAttr(next, REGEX_CLOSED_CAPTIONS, map2);
                        if (!zStartsWith) {
                        }
                        Uri uri2 = uriResolveToUri2;
                        arrayList12.add(new HlsMultivariantPlaylist.Variant(uri2, new Format.Builder().setId(arrayList12.size()).setContainerMimeType("application/x-mpegURL").setCodecs(optionalStringAttr3).setAverageBitrate(optionalIntAttr).setPeakBitrate(intAttr).setWidth(i3).setHeight(i4).setFrameRate(f).setRoleFlags(i6).build(), optionalStringAttr62, optionalStringAttr72, optionalStringAttr82, optionalStringAttr92));
                        arrayList11 = (ArrayList) map.get(uri2);
                        if (arrayList11 == null) {
                        }
                        arrayList11.add(new HlsTrackMetadataEntry.VariantInfo(optionalIntAttr, intAttr, optionalStringAttr62, optionalStringAttr72, optionalStringAttr82, optionalStringAttr92));
                        z = zContains;
                        z2 = z3;
                    }
                    arrayList16 = arrayList20;
                    arrayList19 = arrayList5;
                    arrayList18 = arrayList6;
                    arrayList15 = arrayList7;
                    arrayList14 = arrayList8;
                    arrayList13 = arrayList10;
                    arrayList17 = arrayList9;
                }
                arrayList9 = arrayList17;
                arrayList10 = arrayList13;
                arrayList8 = arrayList14;
                arrayList7 = arrayList15;
                arrayList5 = arrayList19;
                arrayList6 = arrayList18;
                arrayList16 = arrayList20;
                arrayList19 = arrayList5;
                arrayList18 = arrayList6;
                arrayList15 = arrayList7;
                arrayList14 = arrayList8;
                arrayList13 = arrayList10;
                arrayList17 = arrayList9;
            } else {
                ArrayList arrayList21 = arrayList17;
                ArrayList arrayList22 = arrayList13;
                ArrayList arrayList23 = arrayList14;
                ArrayList arrayList24 = arrayList15;
                ArrayList arrayList25 = arrayList19;
                ArrayList arrayList26 = arrayList18;
                boolean z4 = z2;
                ArrayList arrayList27 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i9 = 0; i9 < arrayList12.size(); i9++) {
                    HlsMultivariantPlaylist.Variant variant2 = (HlsMultivariantPlaylist.Variant) arrayList12.get(i9);
                    if (hashSet.add(variant2.url)) {
                        Assertions.checkState(variant2.format.metadata == null);
                        arrayList27.add(variant2.copyWithFormat(variant2.format.buildUpon().setMetadata(new Metadata(new HlsTrackMetadataEntry(null, null, (List) Assertions.checkNotNull((ArrayList) map.get(variant2.url))))).build()));
                    }
                }
                ArrayList arrayList28 = null;
                Format formatBuild = null;
                int i10 = 0;
                while (i10 < arrayList21.size()) {
                    ArrayList arrayList29 = arrayList21;
                    str2 = (String) arrayList29.get(i10);
                    stringAttr = parseStringAttr(str2, REGEX_GROUP_ID, map2);
                    stringAttr2 = parseStringAttr(str2, REGEX_NAME, map2);
                    arrayList = arrayList28;
                    language = new Format.Builder().setId(stringAttr + ":" + stringAttr2).setLabel(stringAttr2).setContainerMimeType("application/x-mpegURL").setSelectionFlags(parseSelectionFlags(str2)).setRoleFlags(parseRoleFlags(str2, map2)).setLanguage(parseOptionalStringAttr(str2, REGEX_LANGUAGE, map2));
                    String optionalStringAttr10 = parseOptionalStringAttr(str2, REGEX_URI, map2);
                    uriResolveToUri = optionalStringAttr10 == null ? null : UriUtil.resolveToUri(str6, optionalStringAttr10);
                    ArrayList arrayList30 = arrayList27;
                    int i11 = i10;
                    metadata = new Metadata(new HlsTrackMetadataEntry(stringAttr, stringAttr2, Collections.emptyList()));
                    String stringAttr3 = parseStringAttr(str2, REGEX_TYPE, map2);
                    stringAttr3.hashCode();
                    switch (stringAttr3) {
                        case "SUBTITLES":
                            arrayList2 = arrayList22;
                            HlsMultivariantPlaylist.Variant variantWithSubtitleGroup = getVariantWithSubtitleGroup(arrayList12, stringAttr);
                            if (variantWithSubtitleGroup != null) {
                                String codecsOfType2 = Util.getCodecsOfType(variantWithSubtitleGroup.format.codecs, 3);
                                language.setCodecs(codecsOfType2);
                                mediaMimeType = MimeTypes.getMediaMimeType(codecsOfType2);
                            } else {
                                mediaMimeType = null;
                            }
                            if (mediaMimeType == null) {
                                mediaMimeType = "text/vtt";
                            }
                            language.setSampleMimeType(mediaMimeType).setMetadata(metadata);
                            if (uriResolveToUri != null) {
                                HlsMultivariantPlaylist.Rendition rendition = new HlsMultivariantPlaylist.Rendition(uriResolveToUri, language.build(), stringAttr, stringAttr2);
                                arrayList3 = arrayList24;
                                arrayList3.add(rendition);
                            } else {
                                arrayList3 = arrayList24;
                                Log.w(LOG_TAG, "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            arrayList4 = arrayList;
                            break;
                        case "CLOSED-CAPTIONS":
                            ArrayList arrayList31 = arrayList23;
                            arrayList2 = arrayList22;
                            String stringAttr4 = parseStringAttr(str2, REGEX_INSTREAM_ID, map2);
                            if (stringAttr4.startsWith("CC")) {
                                i = Integer.parseInt(stringAttr4.substring(2));
                                str3 = "application/cea-608";
                            } else {
                                i = Integer.parseInt(stringAttr4.substring(7));
                                str3 = "application/cea-708";
                            }
                            arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                            language.setSampleMimeType(str3).setAccessibilityChannel(i);
                            arrayList4.add(language.build());
                            arrayList23 = arrayList31;
                            arrayList3 = arrayList24;
                            break;
                        case "AUDIO":
                            arrayList2 = arrayList22;
                            HlsMultivariantPlaylist.Variant variantWithAudioGroup = getVariantWithAudioGroup(arrayList12, stringAttr);
                            if (variantWithAudioGroup != null) {
                                variant = variantWithAudioGroup;
                                String codecsOfType3 = Util.getCodecsOfType(variantWithAudioGroup.format.codecs, 1);
                                language.setCodecs(codecsOfType3);
                                mediaMimeType2 = MimeTypes.getMediaMimeType(codecsOfType3);
                            } else {
                                variant = variantWithAudioGroup;
                                mediaMimeType2 = null;
                            }
                            String optionalStringAttr11 = parseOptionalStringAttr(str2, REGEX_CHANNELS, map2);
                            if (optionalStringAttr11 != null) {
                                language.setChannelCount(Integer.parseInt(Util.splitAtFirst(optionalStringAttr11, DomExceptionUtils.SEPARATOR)[0]));
                                if ("audio/eac3".equals(mediaMimeType2) && optionalStringAttr11.endsWith("/JOC")) {
                                    language.setCodecs("ec+3");
                                    mediaMimeType2 = "audio/eac3-joc";
                                }
                            }
                            language.setSampleMimeType(mediaMimeType2);
                            if (uriResolveToUri == null) {
                                ArrayList arrayList32 = arrayList23;
                                if (variant != null) {
                                    arrayList4 = arrayList;
                                    formatBuild = language.build();
                                    arrayList23 = arrayList32;
                                    arrayList3 = arrayList24;
                                } else {
                                    arrayList23 = arrayList32;
                                }
                                break;
                            } else {
                                language.setMetadata(metadata);
                                arrayList23.add(new HlsMultivariantPlaylist.Rendition(uriResolveToUri, language.build(), stringAttr, stringAttr2));
                            }
                            arrayList3 = arrayList24;
                            arrayList4 = arrayList;
                            break;
                        case "VIDEO":
                            HlsMultivariantPlaylist.Variant variantWithVideoGroup = getVariantWithVideoGroup(arrayList12, stringAttr);
                            if (variantWithVideoGroup != null) {
                                Format format = variantWithVideoGroup.format;
                                String codecsOfType4 = Util.getCodecsOfType(format.codecs, 2);
                                language.setCodecs(codecsOfType4).setSampleMimeType(MimeTypes.getMediaMimeType(codecsOfType4)).setWidth(format.width).setHeight(format.height).setFrameRate(format.frameRate);
                            }
                            if (uriResolveToUri != null) {
                                language.setMetadata(metadata);
                                arrayList2 = arrayList22;
                                arrayList2.add(new HlsMultivariantPlaylist.Rendition(uriResolveToUri, language.build(), stringAttr, stringAttr2));
                                arrayList3 = arrayList24;
                                arrayList4 = arrayList;
                                break;
                            }
                        default:
                            arrayList3 = arrayList24;
                            arrayList2 = arrayList22;
                            arrayList4 = arrayList;
                            break;
                    }
                    i10 = i11 + 1;
                    str6 = str;
                    arrayList24 = arrayList3;
                    arrayList22 = arrayList2;
                    arrayList21 = arrayList29;
                    arrayList28 = arrayList4;
                    arrayList27 = arrayList30;
                }
                return new HlsMultivariantPlaylist(str, arrayList25, arrayList27, arrayList22, arrayList23, arrayList24, arrayList20, formatBuild, z ? Collections.emptyList() : arrayList28, z4, map2, arrayList26);
            }
        }
    }

    private static HlsMultivariantPlaylist.Variant getVariantWithAudioGroup(ArrayList<HlsMultivariantPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMultivariantPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.audioGroupId)) {
                return variant;
            }
        }
        return null;
    }

    private static HlsMultivariantPlaylist.Variant getVariantWithVideoGroup(ArrayList<HlsMultivariantPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMultivariantPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.videoGroupId)) {
                return variant;
            }
        }
        return null;
    }

    private static HlsMultivariantPlaylist.Variant getVariantWithSubtitleGroup(ArrayList<HlsMultivariantPlaylist.Variant> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMultivariantPlaylist.Variant variant = arrayList.get(i);
            if (str.equals(variant.subtitleGroupId)) {
                return variant;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0680, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0684, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0692, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x069f, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x032f A[PHI: r14
      0x032f: PHI (r14v14 java.lang.String) = (r14v12 java.lang.String), (r14v2 java.lang.String) binds: [B:119:0x033e, B:113:0x0322] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0682 A[PHI: r33
      0x0682: PHI (r33v10 int) = (r33v6 int), (r33v7 int), (r33v8 int), (r33v11 int) binds: [B:245:0x06a7, B:241:0x069a, B:237:0x068c, B:234:0x0680] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x07ba  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r34v10 */
    /* JADX WARN: Type inference failed for: r34v11 */
    /* JADX WARN: Type inference failed for: r34v12 */
    /* JADX WARN: Type inference failed for: r34v13 */
    /* JADX WARN: Type inference failed for: r34v14 */
    /* JADX WARN: Type inference failed for: r34v15 */
    /* JADX WARN: Type inference failed for: r34v16 */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r34v22 */
    /* JADX WARN: Type inference failed for: r34v23 */
    /* JADX WARN: Type inference failed for: r34v24 */
    /* JADX WARN: Type inference failed for: r34v25 */
    /* JADX WARN: Type inference failed for: r34v26 */
    /* JADX WARN: Type inference failed for: r34v27 */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r34v30 */
    /* JADX WARN: Type inference failed for: r34v35 */
    /* JADX WARN: Type inference failed for: r34v38 */
    /* JADX WARN: Type inference failed for: r34v39 */
    /* JADX WARN: Type inference failed for: r34v4 */
    /* JADX WARN: Type inference failed for: r34v40 */
    /* JADX WARN: Type inference failed for: r34v41 */
    /* JADX WARN: Type inference failed for: r34v42 */
    /* JADX WARN: Type inference failed for: r34v44 */
    /* JADX WARN: Type inference failed for: r34v5 */
    /* JADX WARN: Type inference failed for: r34v6 */
    /* JADX WARN: Type inference failed for: r34v8 */
    /* JADX WARN: Type inference failed for: r61v0 */
    /* JADX WARN: Type inference failed for: r61v1 */
    /* JADX WARN: Type inference failed for: r61v10 */
    /* JADX WARN: Type inference failed for: r61v11 */
    /* JADX WARN: Type inference failed for: r61v12 */
    /* JADX WARN: Type inference failed for: r61v13 */
    /* JADX WARN: Type inference failed for: r61v14 */
    /* JADX WARN: Type inference failed for: r61v2 */
    /* JADX WARN: Type inference failed for: r61v20 */
    /* JADX WARN: Type inference failed for: r61v21 */
    /* JADX WARN: Type inference failed for: r61v22 */
    /* JADX WARN: Type inference failed for: r61v23 */
    /* JADX WARN: Type inference failed for: r61v24 */
    /* JADX WARN: Type inference failed for: r61v25 */
    /* JADX WARN: Type inference failed for: r61v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r61v27 */
    /* JADX WARN: Type inference failed for: r61v28 */
    /* JADX WARN: Type inference failed for: r61v29 */
    /* JADX WARN: Type inference failed for: r61v3 */
    /* JADX WARN: Type inference failed for: r61v31 */
    /* JADX WARN: Type inference failed for: r61v32 */
    /* JADX WARN: Type inference failed for: r61v33 */
    /* JADX WARN: Type inference failed for: r61v34 */
    /* JADX WARN: Type inference failed for: r61v35 */
    /* JADX WARN: Type inference failed for: r61v36 */
    /* JADX WARN: Type inference failed for: r61v37 */
    /* JADX WARN: Type inference failed for: r61v38 */
    /* JADX WARN: Type inference failed for: r61v39 */
    /* JADX WARN: Type inference failed for: r61v4 */
    /* JADX WARN: Type inference failed for: r61v40 */
    /* JADX WARN: Type inference failed for: r61v41 */
    /* JADX WARN: Type inference failed for: r61v42 */
    /* JADX WARN: Type inference failed for: r61v43 */
    /* JADX WARN: Type inference failed for: r61v5 */
    /* JADX WARN: Type inference failed for: r61v6 */
    /* JADX WARN: Type inference failed for: r61v7 */
    /* JADX WARN: Type inference failed for: r61v8 */
    /* JADX WARN: Type inference failed for: r61v9 */
    /* JADX WARN: Type inference failed for: r8v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r92v0 */
    /* JADX WARN: Type inference failed for: r92v1, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r92v2 */
    /* JADX WARN: Type inference failed for: r93v0 */
    /* JADX WARN: Type inference failed for: r93v1, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r93v2 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static HlsMediaPlaylist parseMediaPlaylist(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist, LineIterator lineIterator, String str) throws IOException {
        ArrayList arrayList;
        ?? r61;
        ?? r34;
        ?? r612;
        TreeMap treeMap;
        String str2;
        DrmInitData drmInitData;
        String str3;
        long j;
        String str4;
        HlsMediaPlaylist.Part part;
        HlsMediaPlaylist.Segment segment;
        int i;
        long j2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long j3;
        long j4;
        int i2;
        ?? r613;
        ?? r342;
        ?? r614;
        ?? r343;
        Object obj;
        Object stringAttr;
        ?? r615;
        long j5;
        ArrayList arrayList4;
        int i3;
        String str5;
        HlsMediaPlaylist.Segment segment2;
        String str6;
        boolean z;
        DrmInitData drmInitData2;
        int i4;
        DrmInitData drmInitData3;
        ArrayList arrayList5;
        String strGroup;
        String strTrim;
        int i5;
        ?? r616;
        HlsMultivariantPlaylist hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
        HlsMediaPlaylist hlsMediaPlaylist2 = hlsMediaPlaylist;
        boolean z2 = hlsMultivariantPlaylist2.hasIndependentSegments;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        HlsMediaPlaylist.ServerControl serverControl = new HlsMediaPlaylist.ServerControl(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap2 = new TreeMap();
        String str7 = "";
        boolean z3 = z2;
        long j6 = -9223372036854775807L;
        long doubleAttr = -9223372036854775807L;
        long j7 = 0;
        long j8 = 0;
        long jMsToUs = 0;
        long j9 = 0;
        long longAttr = 0;
        long timeSecondsToUs = 0;
        long j10 = 0;
        String optionalStringAttr = str7;
        boolean optionalBooleanAttribute = false;
        String encryptionScheme = null;
        DrmInitData drmInitData4 = null;
        int i6 = 0;
        DrmInitData playlistProtectionSchemes = null;
        DrmInitData drmInitData5 = null;
        ?? r344 = 0;
        long j11 = -1;
        boolean z4 = false;
        boolean z5 = false;
        HlsMediaPlaylist.Part part2 = null;
        boolean z6 = false;
        int i7 = 0;
        HlsMediaPlaylist.Segment segment3 = null;
        int i8 = 0;
        ?? r617 = 0;
        long j12 = -1;
        boolean z7 = false;
        long intAttr = -9223372036854775807L;
        long j13 = 0;
        int intAttr2 = 1;
        while (lineIterator.hasNext()) {
            String next = lineIterator.next();
            if (next.startsWith(TAG_PREFIX)) {
                arrayList9.add(next);
            }
            if (next.startsWith(TAG_PLAYLIST_TYPE)) {
                String stringAttr2 = parseStringAttr(next, REGEX_PLAYLIST_TYPE, map);
                if ("VOD".equals(stringAttr2)) {
                    i6 = 1;
                } else if ("EVENT".equals(stringAttr2)) {
                    i6 = 2;
                }
            } else if (next.equals(TAG_IFRAME)) {
                z7 = true;
            } else {
                if (next.startsWith(TAG_START)) {
                    ArrayList arrayList11 = arrayList9;
                    arrayList = arrayList10;
                    long doubleAttr2 = (long) (parseDoubleAttr(next, REGEX_TIME_OFFSET) * 1000000.0d);
                    optionalBooleanAttribute = parseOptionalBooleanAttribute(next, REGEX_PRECISE, false);
                    arrayList9 = arrayList11;
                    j6 = doubleAttr2;
                } else {
                    ArrayList arrayList12 = arrayList9;
                    arrayList = arrayList10;
                    if (next.startsWith(TAG_SERVER_CONTROL)) {
                        serverControl = parseServerControl(next);
                    } else if (next.startsWith(TAG_PART_INF)) {
                        doubleAttr = (long) (parseDoubleAttr(next, REGEX_PART_TARGET_DURATION) * 1000000.0d);
                    } else if (next.startsWith(TAG_INIT_SEGMENT)) {
                        String stringAttr3 = parseStringAttr(next, REGEX_URI, map);
                        String optionalStringAttr2 = parseOptionalStringAttr(next, REGEX_ATTR_BYTERANGE, map);
                        if (optionalStringAttr2 != null) {
                            String[] strArrSplit = Util.split(optionalStringAttr2, "@");
                            j11 = Long.parseLong(strArrSplit[0]);
                            if (strArrSplit.length > 1) {
                                j7 = Long.parseLong(strArrSplit[1]);
                            }
                        }
                        long j14 = j11;
                        long j15 = j14 == j12 ? 0L : j7;
                        if (r617 != 0 && r344 == 0) {
                            throw ParserException.createForMalformedManifest("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", drmInitData5);
                        }
                        DrmInitData drmInitData6 = drmInitData5;
                        HlsMediaPlaylist.Segment segment4 = new HlsMediaPlaylist.Segment(stringAttr3, j15, j14, r617, r344);
                        if (j14 != j12) {
                            j15 += j14;
                        }
                        j7 = j15;
                        arrayList9 = arrayList12;
                        segment3 = segment4;
                        j11 = j12;
                        drmInitData5 = drmInitData6;
                    } else {
                        boolean z8 = optionalBooleanAttribute;
                        HlsMediaPlaylist.ServerControl serverControl2 = serverControl;
                        DrmInitData drmInitData7 = drmInitData5;
                        ?? r8 = r344;
                        ?? r2 = r617;
                        if (next.startsWith(TAG_TARGET_DURATION)) {
                            intAttr = 1000000 * ((long) parseIntAttr(next, REGEX_TARGET_DURATION));
                        } else if (next.startsWith(TAG_MEDIA_SEQUENCE)) {
                            longAttr = parseLongAttr(next, REGEX_MEDIA_SEQUENCE);
                            r61 = r2;
                            r34 = r8;
                            arrayList9 = arrayList12;
                            j13 = longAttr;
                            arrayList10 = arrayList;
                            optionalBooleanAttribute = z8;
                            drmInitData5 = drmInitData7;
                            r344 = r34;
                            r617 = r61;
                            serverControl = serverControl2;
                        } else if (next.startsWith(TAG_VERSION)) {
                            intAttr2 = parseIntAttr(next, REGEX_VERSION);
                        } else {
                            if (next.startsWith(TAG_DEFINE)) {
                                String optionalStringAttr3 = parseOptionalStringAttr(next, REGEX_IMPORT, map);
                                if (optionalStringAttr3 != null) {
                                    String str8 = hlsMultivariantPlaylist2.variableDefinitions.get(optionalStringAttr3);
                                    if (str8 != null) {
                                        map.put(optionalStringAttr3, str8);
                                    }
                                } else {
                                    map.put(parseStringAttr(next, REGEX_NAME, map), parseStringAttr(next, REGEX_VALUE, map));
                                }
                                r612 = r2;
                                treeMap = treeMap2;
                                str2 = encryptionScheme;
                                drmInitData = drmInitData4;
                                str3 = str7;
                                j = j8;
                                str4 = optionalStringAttr;
                                part = part2;
                                segment = segment3;
                                i = i8;
                                j2 = timeSecondsToUs;
                                arrayList2 = arrayList;
                                arrayList3 = arrayList12;
                                j3 = j7;
                                j4 = longAttr;
                            } else if (next.startsWith(TAG_MEDIA_DURATION)) {
                                timeSecondsToUs = parseTimeSecondsToUs(next, REGEX_MEDIA_DURATION);
                                optionalStringAttr = parseOptionalStringAttr(next, REGEX_MEDIA_TITLE, str7, map);
                            } else {
                                String str9 = str7;
                                if (next.startsWith(TAG_SKIP)) {
                                    int intAttr3 = parseIntAttr(next, REGEX_SKIPPED_SEGMENTS);
                                    Assertions.checkState(hlsMediaPlaylist2 != null && arrayList6.isEmpty());
                                    arrayList3 = arrayList12;
                                    int i9 = (int) (j13 - ((HlsMediaPlaylist) Util.castNonNull(hlsMediaPlaylist2)).mediaSequence);
                                    int i10 = intAttr3 + i9;
                                    if (i9 < 0 || i10 > hlsMediaPlaylist2.segments.size()) {
                                        throw new DeltaUpdateException();
                                    }
                                    ?? r618 = r2;
                                    ?? r345 = r8;
                                    long j16 = j8;
                                    while (i9 < i10) {
                                        HlsMediaPlaylist.Segment segmentCopyWith = hlsMediaPlaylist2.segments.get(i9);
                                        int i11 = i9;
                                        if (j13 != hlsMediaPlaylist2.mediaSequence) {
                                            segmentCopyWith = segmentCopyWith.copyWith(j16, (hlsMediaPlaylist2.discontinuitySequence - i7) + segmentCopyWith.relativeDiscontinuitySequence);
                                        }
                                        arrayList6.add(segmentCopyWith);
                                        j9 = j16 + segmentCopyWith.durationUs;
                                        if (segmentCopyWith.byteRangeLength != j12) {
                                            j7 = segmentCopyWith.byteRangeOffset + segmentCopyWith.byteRangeLength;
                                        }
                                        int i12 = segmentCopyWith.relativeDiscontinuitySequence;
                                        HlsMediaPlaylist.Segment segment5 = segmentCopyWith.initializationSegment;
                                        drmInitData4 = segmentCopyWith.drmInitData;
                                        String str10 = segmentCopyWith.fullSegmentEncryptionKeyUri;
                                        if (segmentCopyWith.encryptionIV != null) {
                                            i2 = i10;
                                            if (!segmentCopyWith.encryptionIV.equals(Long.toHexString(longAttr))) {
                                            }
                                            longAttr++;
                                            i8 = i12;
                                            segment3 = segment5;
                                            r618 = str10;
                                            j16 = j9;
                                            i9 = i11 + 1;
                                            i10 = i2;
                                            r345 = r345;
                                        } else {
                                            i2 = i10;
                                        }
                                        r345 = segmentCopyWith.encryptionIV;
                                        longAttr++;
                                        i8 = i12;
                                        segment3 = segment5;
                                        r618 = str10;
                                        j16 = j9;
                                        i9 = i11 + 1;
                                        i10 = i2;
                                        r345 = r345;
                                    }
                                    hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                    j8 = j16;
                                    r343 = r345;
                                    r614 = r618;
                                } else {
                                    arrayList3 = arrayList12;
                                    if (next.startsWith(TAG_KEY)) {
                                        String stringAttr4 = parseStringAttr(next, REGEX_METHOD, map);
                                        String optionalStringAttr4 = parseOptionalStringAttr(next, REGEX_KEYFORMAT, "identity", map);
                                        if (METHOD_NONE.equals(stringAttr4)) {
                                            treeMap2.clear();
                                            drmInitData4 = drmInitData7;
                                            DrmInitData drmInitData8 = drmInitData4;
                                            stringAttr = drmInitData8;
                                            obj = drmInitData8;
                                        } else {
                                            String optionalStringAttr5 = parseOptionalStringAttr(next, REGEX_IV, map);
                                            if ("identity".equals(optionalStringAttr4)) {
                                                if (METHOD_AES_128.equals(stringAttr4)) {
                                                    stringAttr = parseStringAttr(next, REGEX_URI, map);
                                                    obj = optionalStringAttr5;
                                                } else {
                                                    obj = optionalStringAttr5;
                                                    stringAttr = drmInitData7;
                                                }
                                            } else {
                                                if (encryptionScheme == null) {
                                                    encryptionScheme = parseEncryptionScheme(stringAttr4);
                                                }
                                                DrmInitData.SchemeData drmSchemeData = parseDrmSchemeData(next, optionalStringAttr4, map);
                                                if (drmSchemeData != null) {
                                                    treeMap2.put(optionalStringAttr4, drmSchemeData);
                                                    obj = optionalStringAttr5;
                                                    drmInitData4 = drmInitData7;
                                                    stringAttr = drmInitData4;
                                                }
                                            }
                                        }
                                        hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                        r343 = obj;
                                        r614 = stringAttr;
                                    } else {
                                        if (next.startsWith(TAG_BYTERANGE)) {
                                            String[] strArrSplit2 = Util.split(parseStringAttr(next, REGEX_BYTERANGE, map), "@");
                                            j11 = Long.parseLong(strArrSplit2[0]);
                                            if (strArrSplit2.length > 1) {
                                                j7 = Long.parseLong(strArrSplit2[1]);
                                            }
                                        } else {
                                            if (next.startsWith(TAG_DISCONTINUITY_SEQUENCE)) {
                                                i7 = Integer.parseInt(next.substring(next.indexOf(58) + 1));
                                                hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                                r613 = r2;
                                                r342 = r8;
                                                arrayList9 = arrayList3;
                                                arrayList10 = arrayList;
                                                optionalBooleanAttribute = z8;
                                                drmInitData5 = drmInitData7;
                                                z6 = true;
                                            } else if (next.equals(TAG_DISCONTINUITY)) {
                                                i8++;
                                            } else {
                                                if (next.startsWith(TAG_PROGRAM_DATE_TIME)) {
                                                    if (jMsToUs == 0) {
                                                        jMsToUs = Util.msToUs(Util.parseXsDateTime(next.substring(next.indexOf(58) + 1))) - j8;
                                                    } else {
                                                        r615 = r2;
                                                        str3 = str9;
                                                        treeMap = treeMap2;
                                                    }
                                                } else if (next.equals(TAG_GAP)) {
                                                    hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                                    r613 = r2;
                                                    r342 = r8;
                                                    arrayList9 = arrayList3;
                                                    arrayList10 = arrayList;
                                                    optionalBooleanAttribute = z8;
                                                    drmInitData5 = drmInitData7;
                                                    z4 = true;
                                                } else if (next.equals(TAG_INDEPENDENT_SEGMENTS)) {
                                                    hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                                    r613 = r2;
                                                    r342 = r8;
                                                    arrayList9 = arrayList3;
                                                    arrayList10 = arrayList;
                                                    optionalBooleanAttribute = z8;
                                                    drmInitData5 = drmInitData7;
                                                    z3 = true;
                                                } else if (next.equals(TAG_ENDLIST)) {
                                                    hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                                    r613 = r2;
                                                    r342 = r8;
                                                    arrayList9 = arrayList3;
                                                    arrayList10 = arrayList;
                                                    optionalBooleanAttribute = z8;
                                                    drmInitData5 = drmInitData7;
                                                    z5 = true;
                                                } else if (next.startsWith(TAG_RENDITION_REPORT)) {
                                                    treeMap = treeMap2;
                                                    arrayList8.add(new HlsMediaPlaylist.RenditionReport(Uri.parse(UriUtil.resolve(str, parseStringAttr(next, REGEX_URI, map))), parseOptionalLongAttr(next, REGEX_LAST_MSN, j12), parseOptionalIntAttr(next, REGEX_LAST_PART, -1)));
                                                    r615 = r2;
                                                    str3 = str9;
                                                } else {
                                                    treeMap = treeMap2;
                                                    if (next.startsWith(TAG_PRELOAD_HINT)) {
                                                        part = part2;
                                                        if (part == null && TYPE_PART.equals(parseStringAttr(next, REGEX_PRELOAD_HINT_TYPE, map))) {
                                                            String stringAttr5 = parseStringAttr(next, REGEX_URI, map);
                                                            long optionalLongAttr = parseOptionalLongAttr(next, REGEX_BYTERANGE_START, -1L);
                                                            long optionalLongAttr2 = parseOptionalLongAttr(next, REGEX_BYTERANGE_LENGTH, -1L);
                                                            long j17 = longAttr;
                                                            String segmentEncryptionIV = getSegmentEncryptionIV(j17, r2, r8);
                                                            if (drmInitData4 == null && !treeMap.isEmpty()) {
                                                                DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                                drmInitData4 = new DrmInitData(encryptionScheme, schemeDataArr);
                                                                if (playlistProtectionSchemes == null) {
                                                                    playlistProtectionSchemes = getPlaylistProtectionSchemes(encryptionScheme, schemeDataArr);
                                                                }
                                                            }
                                                            DrmInitData drmInitData9 = drmInitData4;
                                                            if (optionalLongAttr == -1 || optionalLongAttr2 != -1) {
                                                                part2 = new HlsMediaPlaylist.Part(stringAttr5, segment3, 0L, i8, j9, drmInitData9, r2, segmentEncryptionIV, optionalLongAttr != -1 ? optionalLongAttr : 0L, optionalLongAttr2, false, false, true);
                                                            } else {
                                                                part2 = part;
                                                            }
                                                            hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                                            hlsMediaPlaylist2 = hlsMediaPlaylist;
                                                            r613 = r2;
                                                            r342 = r8;
                                                            longAttr = j17;
                                                            arrayList9 = arrayList3;
                                                            drmInitData4 = drmInitData9;
                                                            arrayList10 = arrayList;
                                                            optionalBooleanAttribute = z8;
                                                            drmInitData5 = drmInitData7;
                                                            treeMap2 = treeMap;
                                                            j12 = -1;
                                                        } else {
                                                            r616 = r2;
                                                            str3 = str9;
                                                            str2 = encryptionScheme;
                                                            drmInitData = drmInitData4;
                                                            j = j8;
                                                            str4 = optionalStringAttr;
                                                            segment = segment3;
                                                            i = i8;
                                                            j4 = longAttr;
                                                            j2 = timeSecondsToUs;
                                                            arrayList2 = arrayList;
                                                            j3 = j7;
                                                            r612 = r616;
                                                        }
                                                    } else {
                                                        part = part2;
                                                        j4 = longAttr;
                                                        if (next.startsWith(TAG_PART)) {
                                                            String segmentEncryptionIV2 = getSegmentEncryptionIV(j4, r2, r8);
                                                            String stringAttr6 = parseStringAttr(next, REGEX_URI, map);
                                                            ?? r619 = r2;
                                                            long doubleAttr3 = (long) (parseDoubleAttr(next, REGEX_ATTR_DURATION) * 1000000.0d);
                                                            boolean optionalBooleanAttribute2 = parseOptionalBooleanAttribute(next, REGEX_INDEPENDENT, false) | (z3 && arrayList7.isEmpty());
                                                            boolean optionalBooleanAttribute3 = parseOptionalBooleanAttribute(next, REGEX_GAP, false);
                                                            String optionalStringAttr6 = parseOptionalStringAttr(next, REGEX_ATTR_BYTERANGE, map);
                                                            if (optionalStringAttr6 != null) {
                                                                String[] strArrSplit3 = Util.split(optionalStringAttr6, "@");
                                                                long j18 = Long.parseLong(strArrSplit3[0]);
                                                                if (strArrSplit3.length > 1) {
                                                                    j10 = Long.parseLong(strArrSplit3[1]);
                                                                }
                                                                j5 = j18;
                                                            } else {
                                                                j5 = -1;
                                                            }
                                                            long j19 = j5 == -1 ? 0L : j10;
                                                            if (drmInitData4 == null && !treeMap.isEmpty()) {
                                                                DrmInitData.SchemeData[] schemeDataArr2 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                                drmInitData4 = new DrmInitData(encryptionScheme, schemeDataArr2);
                                                                if (playlistProtectionSchemes == null) {
                                                                    playlistProtectionSchemes = getPlaylistProtectionSchemes(encryptionScheme, schemeDataArr2);
                                                                }
                                                            }
                                                            DrmInitData drmInitData10 = drmInitData4;
                                                            HlsMediaPlaylist.Segment segment6 = segment3;
                                                            int i13 = i8;
                                                            arrayList7.add(new HlsMediaPlaylist.Part(stringAttr6, segment3, doubleAttr3, i8, j9, drmInitData10, r619, segmentEncryptionIV2, j19, j5, optionalBooleanAttribute3, optionalBooleanAttribute2, false));
                                                            j9 += doubleAttr3;
                                                            if (j5 != -1) {
                                                                j19 += j5;
                                                            }
                                                            j10 = j19;
                                                            hlsMediaPlaylist2 = hlsMediaPlaylist;
                                                            part2 = part;
                                                            segment3 = segment6;
                                                            r342 = r8;
                                                            i8 = i13;
                                                            longAttr = j4;
                                                            arrayList9 = arrayList3;
                                                            drmInitData4 = drmInitData10;
                                                            arrayList10 = arrayList;
                                                            optionalBooleanAttribute = z8;
                                                            drmInitData5 = drmInitData7;
                                                            treeMap2 = treeMap;
                                                            j12 = -1;
                                                            hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                                            r613 = r619;
                                                        } else {
                                                            segment = segment3;
                                                            int i14 = i8;
                                                            if (next.startsWith(TAG_DATERANGE)) {
                                                                arrayList4 = arrayList7;
                                                                if (parseOptionalStringAttr(next, REGEX_CLASS, str9, map).equals(DATERANGE_CLASS_INTERSTITIALS)) {
                                                                    String stringAttr7 = parseStringAttr(next, REGEX_ID, map);
                                                                    String optionalStringAttr7 = parseOptionalStringAttr(next, REGEX_ASSET_URI, map);
                                                                    ?? r92 = optionalStringAttr7 != null ? Uri.parse(optionalStringAttr7) : drmInitData7;
                                                                    String optionalStringAttr8 = parseOptionalStringAttr(next, REGEX_ASSET_LIST_URI, map);
                                                                    ?? r93 = optionalStringAttr8 != null ? Uri.parse(optionalStringAttr8) : drmInitData7;
                                                                    long jMsToUs2 = Util.msToUs(Util.parseXsDateTime(parseStringAttr(next, REGEX_START_DATE, map)));
                                                                    String optionalStringAttr9 = parseOptionalStringAttr(next, REGEX_END_DATE, map);
                                                                    long jMsToUs3 = optionalStringAttr9 != null ? Util.msToUs(Util.parseXsDateTime(optionalStringAttr9)) : -9223372036854775807L;
                                                                    ArrayList arrayList13 = new ArrayList();
                                                                    String optionalStringAttr10 = parseOptionalStringAttr(next, REGEX_CUE, map);
                                                                    i3 = i14;
                                                                    if (optionalStringAttr10 != null) {
                                                                        String[] strArrSplit4 = Util.split(optionalStringAttr10, f.f4369a);
                                                                        str3 = str9;
                                                                        int length = strArrSplit4.length;
                                                                        int i15 = 0;
                                                                        while (i15 < length) {
                                                                            int i16 = i15;
                                                                            strTrim = strArrSplit4[i15].trim();
                                                                            strTrim.hashCode();
                                                                            switch (strTrim) {
                                                                                case "PRE":
                                                                                case "ONCE":
                                                                                case "POST":
                                                                                    arrayList13.add(strTrim);
                                                                                    break;
                                                                            }
                                                                            i15 = i16 + 1;
                                                                            length = i5;
                                                                        }
                                                                    } else {
                                                                        str3 = str9;
                                                                    }
                                                                    String str11 = encryptionScheme;
                                                                    drmInitData = drmInitData4;
                                                                    double optionalDoubleAttr = parseOptionalDoubleAttr(next, REGEX_ATTR_DURATION_PREFIXED, -1.0d);
                                                                    long j20 = optionalDoubleAttr >= 0.0d ? (long) (optionalDoubleAttr * 1000000.0d) : -9223372036854775807L;
                                                                    double optionalDoubleAttr2 = parseOptionalDoubleAttr(next, REGEX_PLANNED_DURATION, -1.0d);
                                                                    long j21 = optionalDoubleAttr2 >= 0.0d ? (long) (optionalDoubleAttr2 * 1000000.0d) : -9223372036854775807L;
                                                                    boolean optionalBooleanAttribute4 = parseOptionalBooleanAttribute(next, REGEX_END_ON_NEXT, false);
                                                                    double optionalDoubleAttr3 = parseOptionalDoubleAttr(next, REGEX_RESUME_OFFSET, Double.MIN_VALUE);
                                                                    long j22 = optionalDoubleAttr3 != Double.MIN_VALUE ? (long) (optionalDoubleAttr3 * 1000000.0d) : -9223372036854775807L;
                                                                    double optionalDoubleAttr4 = parseOptionalDoubleAttr(next, REGEX_PLAYOUT_LIMIT, -1.0d);
                                                                    long j23 = optionalDoubleAttr4 >= 0.0d ? (long) (optionalDoubleAttr4 * 1000000.0d) : -9223372036854775807L;
                                                                    ArrayList arrayList14 = new ArrayList();
                                                                    String optionalStringAttr11 = parseOptionalStringAttr(next, REGEX_SNAP, map);
                                                                    if (optionalStringAttr11 != null) {
                                                                        String[] strArrSplit5 = Util.split(optionalStringAttr11, f.f4369a);
                                                                        int length2 = strArrSplit5.length;
                                                                        arrayList5 = arrayList13;
                                                                        int i17 = 0;
                                                                        while (i17 < length2) {
                                                                            int i18 = i17;
                                                                            String strTrim2 = strArrSplit5[i17].trim();
                                                                            strTrim2.hashCode();
                                                                            String str12 = str11;
                                                                            if (strTrim2.equals("IN") || strTrim2.equals("OUT")) {
                                                                                arrayList14.add(strTrim2);
                                                                            }
                                                                            i17 = i18 + 1;
                                                                            str11 = str12;
                                                                        }
                                                                    } else {
                                                                        arrayList5 = arrayList13;
                                                                    }
                                                                    str5 = str11;
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    String optionalStringAttr12 = parseOptionalStringAttr(next, REGEX_RESTRICT, map);
                                                                    if (optionalStringAttr12 != null) {
                                                                        String[] strArrSplit6 = Util.split(optionalStringAttr12, f.f4369a);
                                                                        int length3 = strArrSplit6.length;
                                                                        int i19 = 0;
                                                                        while (i19 < length3) {
                                                                            String strTrim3 = strArrSplit6[i19].trim();
                                                                            strTrim3.hashCode();
                                                                            ArrayList arrayList16 = arrayList14;
                                                                            if (strTrim3.equals("JUMP") || strTrim3.equals("SKIP")) {
                                                                                arrayList15.add(strTrim3);
                                                                            }
                                                                            i19++;
                                                                            arrayList14 = arrayList16;
                                                                        }
                                                                    }
                                                                    ArrayList arrayList17 = arrayList14;
                                                                    ImmutableList.Builder builder = new ImmutableList.Builder();
                                                                    String strSubstring = next.substring("#EXT-X-DATERANGE:".length());
                                                                    Matcher matcher = REGEX_CLIENT_DEFINED_ATTRIBUTE_PREFIX.matcher(strSubstring);
                                                                    while (matcher.find()) {
                                                                        strGroup = matcher.group();
                                                                        strGroup.hashCode();
                                                                        switch (strGroup) {
                                                                            case "X-SNAP=":
                                                                            case "X-PLAYOUT-LIMIT=":
                                                                            case "X-ASSET-LIST=":
                                                                            case "X-RESTRICT=":
                                                                            case "X-RESUME-OFFSET=":
                                                                            case "X-ASSET-URI=":
                                                                                break;
                                                                            default:
                                                                                builder.add(parseClientDefinedAttribute(strSubstring, strGroup.substring(0, strGroup.length() - 1), map));
                                                                                break;
                                                                        }
                                                                    }
                                                                    if ((r93 != 0 || r92 == 0) && (r93 == 0 || r92 != 0)) {
                                                                        arrayList2 = arrayList;
                                                                    } else {
                                                                        HlsMediaPlaylist.Interstitial interstitial = new HlsMediaPlaylist.Interstitial(stringAttr7, r92, r93, jMsToUs2, jMsToUs3, j20, j21, arrayList5, optionalBooleanAttribute4, j22, j23, arrayList17, arrayList15, builder.build());
                                                                        arrayList2 = arrayList;
                                                                        arrayList2.add(interstitial);
                                                                    }
                                                                }
                                                                r612 = r2;
                                                                j3 = j7;
                                                                str2 = str5;
                                                                j = j8;
                                                                arrayList7 = arrayList4;
                                                                j2 = timeSecondsToUs;
                                                                i = i3;
                                                                str4 = optionalStringAttr;
                                                            } else {
                                                                arrayList4 = arrayList7;
                                                            }
                                                            i3 = i14;
                                                            str3 = str9;
                                                            str5 = encryptionScheme;
                                                            drmInitData = drmInitData4;
                                                            arrayList2 = arrayList;
                                                            if (!next.startsWith("#")) {
                                                                long j24 = j8;
                                                                String segmentEncryptionIV3 = getSegmentEncryptionIV(j4, r2, r8);
                                                                longAttr = j4 + 1;
                                                                String strReplaceVariableReferences = replaceVariableReferences(next, map);
                                                                HlsMediaPlaylist.Segment segment7 = (HlsMediaPlaylist.Segment) map2.get(strReplaceVariableReferences);
                                                                if (j11 == -1) {
                                                                    segment2 = segment7;
                                                                    j7 = 0;
                                                                } else if (z7 && segment == null && segment7 == null) {
                                                                    HlsMediaPlaylist.Segment segment8 = new HlsMediaPlaylist.Segment(strReplaceVariableReferences, 0L, j7, null, null);
                                                                    map2.put(strReplaceVariableReferences, segment8);
                                                                    segment2 = segment8;
                                                                } else {
                                                                    segment2 = segment7;
                                                                    j7 = j7;
                                                                }
                                                                if (drmInitData != null || treeMap.isEmpty()) {
                                                                    str6 = str5;
                                                                    z = false;
                                                                    drmInitData2 = playlistProtectionSchemes;
                                                                    i4 = i3;
                                                                    drmInitData3 = drmInitData;
                                                                } else {
                                                                    z = false;
                                                                    DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                                    str6 = str5;
                                                                    DrmInitData drmInitData11 = new DrmInitData(str6, schemeDataArr3);
                                                                    if (playlistProtectionSchemes == null) {
                                                                        playlistProtectionSchemes = getPlaylistProtectionSchemes(str6, schemeDataArr3);
                                                                    }
                                                                    drmInitData3 = drmInitData11;
                                                                    drmInitData2 = playlistProtectionSchemes;
                                                                    i4 = i3;
                                                                }
                                                                long j25 = j7;
                                                                int i20 = i4;
                                                                long j26 = timeSecondsToUs;
                                                                r617 = r2;
                                                                arrayList6.add(new HlsMediaPlaylist.Segment(strReplaceVariableReferences, segment != null ? segment : segment2, optionalStringAttr, j26, i20, j24, drmInitData3, r2, segmentEncryptionIV3, j25, j11, z4, arrayList4));
                                                                j9 = j24 + j26;
                                                                arrayList7 = new ArrayList();
                                                                j7 = j11 != -1 ? j25 + j11 : j25;
                                                                hlsMediaPlaylist2 = hlsMediaPlaylist;
                                                                r344 = r8;
                                                                playlistProtectionSchemes = drmInitData2;
                                                                z4 = z;
                                                                arrayList9 = arrayList3;
                                                                i8 = i20;
                                                                drmInitData4 = drmInitData3;
                                                                segment3 = segment;
                                                                j8 = j9;
                                                                str7 = str3;
                                                                optionalStringAttr = str7;
                                                                timeSecondsToUs = 0;
                                                                drmInitData5 = drmInitData7;
                                                                serverControl = serverControl2;
                                                                treeMap2 = treeMap;
                                                                j11 = -1;
                                                                j12 = -1;
                                                                part2 = part;
                                                                arrayList10 = arrayList2;
                                                                encryptionScheme = str6;
                                                                optionalBooleanAttribute = z8;
                                                                hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                                            }
                                                            r612 = r2;
                                                            j3 = j7;
                                                            str2 = str5;
                                                            j = j8;
                                                            arrayList7 = arrayList4;
                                                            j2 = timeSecondsToUs;
                                                            i = i3;
                                                            str4 = optionalStringAttr;
                                                        }
                                                    }
                                                }
                                                str2 = encryptionScheme;
                                                drmInitData = drmInitData4;
                                                j = j8;
                                                str4 = optionalStringAttr;
                                                part = part2;
                                                r616 = r615;
                                                segment = segment3;
                                                i = i8;
                                                j4 = longAttr;
                                                j2 = timeSecondsToUs;
                                                arrayList2 = arrayList;
                                                j3 = j7;
                                                r612 = r616;
                                            }
                                            str7 = str9;
                                            r344 = r342;
                                            r617 = r613;
                                            serverControl = serverControl2;
                                        }
                                        hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                                        r614 = r2;
                                        r343 = r8;
                                    }
                                }
                                arrayList9 = arrayList3;
                                arrayList10 = arrayList;
                                optionalBooleanAttribute = z8;
                                drmInitData5 = drmInitData7;
                                r342 = r343;
                                r613 = r614;
                                str7 = str9;
                                r344 = r342;
                                r617 = r613;
                                serverControl = serverControl2;
                            }
                            hlsMediaPlaylist2 = hlsMediaPlaylist;
                            arrayList10 = arrayList2;
                            longAttr = j4;
                            encryptionScheme = str2;
                            optionalStringAttr = str4;
                            timeSecondsToUs = j2;
                            j8 = j;
                            drmInitData4 = drmInitData;
                            segment3 = segment;
                            j7 = j3;
                            optionalBooleanAttribute = z8;
                            drmInitData5 = drmInitData7;
                            serverControl = serverControl2;
                            treeMap2 = treeMap;
                            j12 = -1;
                            part2 = part;
                            r344 = r8;
                            arrayList9 = arrayList3;
                            i8 = i;
                            str7 = str3;
                            r617 = r612;
                            hlsMultivariantPlaylist2 = hlsMultivariantPlaylist;
                        }
                        r61 = r2;
                        r34 = r8;
                        arrayList9 = arrayList12;
                        arrayList10 = arrayList;
                        optionalBooleanAttribute = z8;
                        drmInitData5 = drmInitData7;
                        r344 = r34;
                        r617 = r61;
                        serverControl = serverControl2;
                    }
                    arrayList9 = arrayList12;
                }
                arrayList10 = arrayList;
            }
        }
        boolean z9 = optionalBooleanAttribute;
        ArrayList arrayList18 = arrayList9;
        ArrayList arrayList19 = arrayList10;
        HlsMediaPlaylist.ServerControl serverControl3 = serverControl;
        HlsMediaPlaylist.Part part3 = part2;
        HashMap map3 = new HashMap();
        for (int i21 = 0; i21 < arrayList8.size(); i21++) {
            HlsMediaPlaylist.RenditionReport renditionReport = (HlsMediaPlaylist.RenditionReport) arrayList8.get(i21);
            long size = renditionReport.lastMediaSequence;
            if (size == -1) {
                size = (j13 + ((long) arrayList6.size())) - (arrayList7.isEmpty() ? 1L : 0L);
            }
            int size2 = renditionReport.lastPartIndex;
            if (size2 == -1 && doubleAttr != -9223372036854775807L) {
                size2 = (arrayList7.isEmpty() ? ((HlsMediaPlaylist.Segment) Iterables.getLast(arrayList6)).parts : arrayList7).size() - 1;
            }
            map3.put(renditionReport.playlistUri, new HlsMediaPlaylist.RenditionReport(renditionReport.playlistUri, size, size2));
        }
        if (part3 != null) {
            arrayList7.add(part3);
        }
        return new HlsMediaPlaylist(i6, str, arrayList18, j6, z9, jMsToUs, z6, i7, j13, intAttr2, intAttr, doubleAttr, z3, z5, jMsToUs != 0, playlistProtectionSchemes, arrayList6, arrayList7, serverControl3, map3, arrayList19);
    }

    private static DrmInitData getPlaylistProtectionSchemes(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i = 0; i < schemeDataArr.length; i++) {
            schemeDataArr2[i] = schemeDataArr[i].copyWithData(null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    private static String getSegmentEncryptionIV(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int parseSelectionFlags(String str) {
        boolean optionalBooleanAttribute = parseOptionalBooleanAttribute(str, REGEX_DEFAULT, false);
        ?? r0 = optionalBooleanAttribute;
        if (parseOptionalBooleanAttribute(str, REGEX_FORCED, false)) {
            r0 = (optionalBooleanAttribute ? 1 : 0) | 2;
        }
        return parseOptionalBooleanAttribute(str, REGEX_AUTOSELECT, false) ? r0 | 4 : r0;
    }

    private static int parseRoleFlags(String str, Map<String, String> map) {
        String optionalStringAttr = parseOptionalStringAttr(str, REGEX_CHARACTERISTICS, map);
        if (TextUtils.isEmpty(optionalStringAttr)) {
            return 0;
        }
        String[] strArrSplit = Util.split(optionalStringAttr, f.f4369a);
        int i = Util.contains(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
        if (Util.contains(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
            i |= 4096;
        }
        if (Util.contains(strArrSplit, "public.accessibility.describes-music-and-sound")) {
            i |= 1024;
        }
        return Util.contains(strArrSplit, "public.easy-to-read") ? i | 8192 : i;
    }

    private static DrmInitData.SchemeData parseDrmSchemeData(String str, String str2, Map<String, String> map) throws ParserException {
        String optionalStringAttr = parseOptionalStringAttr(str, REGEX_KEYFORMATVERSIONS, "1", map);
        if (KEYFORMAT_WIDEVINE_PSSH_BINARY.equals(str2)) {
            String stringAttr = parseStringAttr(str, REGEX_URI, map);
            return new DrmInitData.SchemeData(C.WIDEVINE_UUID, "video/mp4", Base64.decode(stringAttr.substring(stringAttr.indexOf(44)), 0));
        }
        if (KEYFORMAT_WIDEVINE_PSSH_JSON.equals(str2)) {
            return new DrmInitData.SchemeData(C.WIDEVINE_UUID, "hls", Util.getUtf8Bytes(str));
        }
        if (!KEYFORMAT_PLAYREADY.equals(str2) || !"1".equals(optionalStringAttr)) {
            return null;
        }
        String stringAttr2 = parseStringAttr(str, REGEX_URI, map);
        return new DrmInitData.SchemeData(C.PLAYREADY_UUID, "video/mp4", PsshAtomUtil.buildPsshAtom(C.PLAYREADY_UUID, Base64.decode(stringAttr2.substring(stringAttr2.indexOf(44)), 0)));
    }

    private static HlsMediaPlaylist.ServerControl parseServerControl(String str) {
        double optionalDoubleAttr = parseOptionalDoubleAttr(str, REGEX_CAN_SKIP_UNTIL, -9.223372036854776E18d);
        long j = optionalDoubleAttr == -9.223372036854776E18d ? -9223372036854775807L : (long) (optionalDoubleAttr * 1000000.0d);
        boolean optionalBooleanAttribute = parseOptionalBooleanAttribute(str, REGEX_CAN_SKIP_DATE_RANGES, false);
        double optionalDoubleAttr2 = parseOptionalDoubleAttr(str, REGEX_HOLD_BACK, -9.223372036854776E18d);
        long j2 = optionalDoubleAttr2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (optionalDoubleAttr2 * 1000000.0d);
        double optionalDoubleAttr3 = parseOptionalDoubleAttr(str, REGEX_PART_HOLD_BACK, -9.223372036854776E18d);
        return new HlsMediaPlaylist.ServerControl(j, optionalBooleanAttribute, j2, optionalDoubleAttr3 != -9.223372036854776E18d ? (long) (optionalDoubleAttr3 * 1000000.0d) : -9223372036854775807L, parseOptionalBooleanAttribute(str, REGEX_CAN_BLOCK_RELOAD, false));
    }

    private static String parseEncryptionScheme(String str) {
        if (METHOD_SAMPLE_AES_CENC.equals(str) || METHOD_SAMPLE_AES_CTR.equals(str)) {
            return "cenc";
        }
        return "cbcs";
    }

    private static int parseIntAttr(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(parseStringAttr(str, pattern, Collections.emptyMap()));
    }

    private static int parseOptionalIntAttr(String str, Pattern pattern, int i) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1))) : i;
    }

    private static long parseLongAttr(String str, Pattern pattern) throws ParserException {
        return Long.parseLong(parseStringAttr(str, pattern, Collections.emptyMap()));
    }

    private static long parseOptionalLongAttr(String str, Pattern pattern, long j) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) Assertions.checkNotNull(matcher.group(1))) : j;
    }

    private static long parseTimeSecondsToUs(String str, Pattern pattern) throws ParserException {
        return new BigDecimal(parseStringAttr(str, pattern, Collections.emptyMap())).multiply(new BigDecimal(1000000L)).longValue();
    }

    private static double parseDoubleAttr(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(parseStringAttr(str, pattern, Collections.emptyMap()));
    }

    private static String parseStringAttr(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String optionalStringAttr = parseOptionalStringAttr(str, pattern, map);
        if (optionalStringAttr != null) {
            return optionalStringAttr;
        }
        throw ParserException.createForMalformedManifest("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    private static String parseOptionalStringAttr(String str, Pattern pattern, Map<String, String> map) {
        return parseOptionalStringAttr(str, pattern, null, map);
    }

    private static String parseOptionalStringAttr(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) Assertions.checkNotNull(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : replaceVariableReferences(str2, map);
    }

    private static double parseOptionalDoubleAttr(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) Assertions.checkNotNull(matcher.group(1))) : d;
    }

    private static HlsMediaPlaylist.ClientDefinedAttribute parseClientDefinedAttribute(String str, String str2, Map<String, String> map) throws ParserException {
        String str3 = str2 + f.b;
        int iIndexOf = str.indexOf(str3) + str3.length();
        String strSubstring = str.substring(iIndexOf, (str.length() == iIndexOf + 1 ? 1 : 2) + iIndexOf);
        if (strSubstring.startsWith("\"")) {
            return new HlsMediaPlaylist.ClientDefinedAttribute(str2, parseStringAttr(str, Pattern.compile(str2 + "=\"(.+?)\""), map), 0);
        }
        if (strSubstring.equals("0x") || strSubstring.equals("0X")) {
            return new HlsMediaPlaylist.ClientDefinedAttribute(str2, parseStringAttr(str, Pattern.compile(str2 + "=(0[xX][A-F0-9]+)"), map), 1);
        }
        return new HlsMediaPlaylist.ClientDefinedAttribute(str2, parseDoubleAttr(str, Pattern.compile(str2 + "=([\\d\\.]+)\\b")));
    }

    private static String replaceVariableReferences(String str, Map<String, String> map) {
        Matcher matcher = REGEX_VARIABLE_REFERENCE.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static boolean parseOptionalBooleanAttribute(String str, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? BOOLEAN_TRUE.equals(matcher.group(1)) : z;
    }

    private static Pattern compileBooleanAttrPattern(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    private static class LineIterator {
        private final Queue<String> extraLines;
        private String next;
        private final BufferedReader reader;

        public LineIterator(Queue<String> queue, BufferedReader bufferedReader) {
            this.extraLines = queue;
            this.reader = bufferedReader;
        }

        @EnsuresNonNullIf(expression = {LinkHeader.Rel.Next}, result = true)
        public boolean hasNext() throws IOException {
            String strTrim;
            if (this.next != null) {
                return true;
            }
            if (!this.extraLines.isEmpty()) {
                this.next = (String) Assertions.checkNotNull(this.extraLines.poll());
                return true;
            }
            do {
                String line = this.reader.readLine();
                this.next = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.next = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        public String next() throws IOException {
            if (hasNext()) {
                String str = this.next;
                this.next = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }
}
