package com.posthog.internal;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import io.ktor.http.ContentDisposition;
import io.ktor.http.LinkHeader;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PostHogFeatureFlagCalledCache.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tH\u0002J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\u0006\u0010\u001b\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/posthog/internal/PostHogFeatureFlagCalledCache;", "", SDKConstants.PARAM_CONTEXT_MAX_SIZE, "", "<init>", "(I)V", "cache", "Ljava/util/HashMap;", "Lcom/posthog/internal/FeatureFlagCalledKey;", "Lcom/posthog/internal/PostHogFeatureFlagCalledCache$Node;", "Lkotlin/collections/HashMap;", "head", "tail", "add", "", "distinctId", "", "flagKey", "value", "groups", "", "addToHead", "", "node", "removeNode", "moveToHead", "removeTail", "clear", ContentDisposition.Parameters.Size, "Node", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogFeatureFlagCalledCache {

    @Deprecated
    public static final double BATCH_EVICTION_FACTOR = 0.2d;
    private static final Companion Companion = new Companion(null);
    private final HashMap<FeatureFlagCalledKey, Node> cache = new HashMap<>();
    private Node head;
    private final int maxSize;
    private Node tail;

    public PostHogFeatureFlagCalledCache(int i) {
        this.maxSize = i;
    }

    /* JADX INFO: compiled from: PostHogFeatureFlagCalledCache.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/posthog/internal/PostHogFeatureFlagCalledCache$Node;", "", "key", "Lcom/posthog/internal/FeatureFlagCalledKey;", "prev", LinkHeader.Rel.Next, "<init>", "(Lcom/posthog/internal/FeatureFlagCalledKey;Lcom/posthog/internal/PostHogFeatureFlagCalledCache$Node;Lcom/posthog/internal/PostHogFeatureFlagCalledCache$Node;)V", "getKey", "()Lcom/posthog/internal/FeatureFlagCalledKey;", "getPrev", "()Lcom/posthog/internal/PostHogFeatureFlagCalledCache$Node;", "setPrev", "(Lcom/posthog/internal/PostHogFeatureFlagCalledCache$Node;)V", "getNext", "setNext", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Node {
        private final FeatureFlagCalledKey key;
        private Node next;
        private Node prev;

        public Node(FeatureFlagCalledKey key, Node node, Node node2) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.prev = node;
            this.next = node2;
        }

        public /* synthetic */ Node(FeatureFlagCalledKey featureFlagCalledKey, Node node, Node node2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(featureFlagCalledKey, (i & 2) != 0 ? null : node, (i & 4) != 0 ? null : node2);
        }

        public final FeatureFlagCalledKey getKey() {
            return this.key;
        }

        public final Node getPrev() {
            return this.prev;
        }

        public final void setPrev(Node node) {
            this.prev = node;
        }

        public final Node getNext() {
            return this.next;
        }

        public final void setNext(Node node) {
            this.next = node;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean add$default(PostHogFeatureFlagCalledCache postHogFeatureFlagCalledCache, String str, String str2, Object obj, Map map, int i, Object obj2) {
        if ((i & 8) != 0) {
            map = null;
        }
        return postHogFeatureFlagCalledCache.add(str, str2, obj, map);
    }

    public final synchronized boolean add(String distinctId, String flagKey, Object value, Map<String, String> groups) {
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(flagKey, "flagKey");
        FeatureFlagCalledKey featureFlagCalledKey = new FeatureFlagCalledKey(distinctId, flagKey, value, PostHogFeatureFlagCalledCacheKt.canonicalGroupsRepr(groups));
        Node node = this.cache.get(featureFlagCalledKey);
        if (node != null) {
            moveToHead(node);
            return false;
        }
        Node node2 = new Node(featureFlagCalledKey, null, null, 6, null);
        this.cache.put(featureFlagCalledKey, node2);
        addToHead(node2);
        int size = this.cache.size();
        int i = this.maxSize;
        if (size > i) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (((double) i) * 0.2d), 1);
            for (int i2 = 0; i2 < iCoerceAtLeast; i2++) {
                removeTail();
            }
        }
        return true;
    }

    private final void addToHead(Node node) {
        node.setNext(this.head);
        node.setPrev(null);
        Node node2 = this.head;
        if (node2 != null) {
            node2.setPrev(node);
        }
        this.head = node;
        if (this.tail == null) {
            this.tail = node;
        }
    }

    private final void removeNode(Node node) {
        Node prev = node.getPrev();
        Node next = node.getNext();
        if (prev != null) {
            prev.setNext(next);
        } else {
            this.head = next;
        }
        if (next != null) {
            next.setPrev(prev);
        } else {
            this.tail = prev;
        }
    }

    private final void moveToHead(Node node) {
        if (Intrinsics.areEqual(node, this.head)) {
            return;
        }
        removeNode(node);
        addToHead(node);
    }

    private final void removeTail() {
        Node node = this.tail;
        if (node == null) {
            return;
        }
        this.cache.remove(node.getKey());
        Node prev = node.getPrev();
        if (prev != null) {
            prev.setNext(null);
            this.tail = prev;
        } else {
            this.head = null;
            this.tail = null;
        }
    }

    public final synchronized void clear() {
        this.cache.clear();
        this.head = null;
        this.tail = null;
    }

    public final synchronized int size() {
        return this.cache.size();
    }

    /* JADX INFO: compiled from: PostHogFeatureFlagCalledCache.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/posthog/internal/PostHogFeatureFlagCalledCache$Companion;", "", "<init>", "()V", "BATCH_EVICTION_FACTOR", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
