package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
/* JADX INFO: loaded from: classes9.dex */
public final class h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.b f5205a;
    private final com.bykv.vk.openvk.preload.a.c b;
    private final com.bykv.vk.openvk.preload.a.b.c c;
    private final com.bykv.vk.openvk.preload.a.b.b.b d = com.bykv.vk.openvk.preload.a.b.b.b.a();

    public h(com.bykv.vk.openvk.preload.a.b.b bVar, com.bykv.vk.openvk.preload.a.c cVar, com.bykv.vk.openvk.preload.a.b.c cVar2) {
        this.f5205a = bVar;
        this.b = cVar;
        this.c = cVar2;
    }

    private boolean a(Field field, boolean z) {
        com.bykv.vk.openvk.preload.a.b.c cVar = this.c;
        return (cVar.a(field.getType(), z) || cVar.a(field, z)) ? false : true;
    }

    private List<String> a(Field field) {
        com.bykv.vk.openvk.preload.a.a.b bVar = (com.bykv.vk.openvk.preload.a.a.b) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
        if (bVar == null) {
            return Collections.singletonList(this.b.a(field));
        }
        String strA = bVar.a();
        String[] strArrB = bVar.b();
        if (strArrB.length == 0) {
            return Collections.singletonList(strA);
        }
        ArrayList arrayList = new ArrayList(strArrB.length + 1);
        arrayList.add(strA);
        for (String str : strArrB) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // com.bykv.vk.openvk.preload.a.s
    public final <T> r<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        Class<? super T> clsA = aVar.a();
        if (Object.class.isAssignableFrom(clsA)) {
            return new a(this.f5205a.a(aVar), a(dVar, aVar, clsA));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    private Map<String, b> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<?> aVar, Class<?> cls) {
        com.bykv.vk.openvk.preload.a.c.a<?> aVar2;
        Field[] fieldArr;
        int i;
        boolean z;
        int i2;
        int i3;
        final boolean z2;
        final com.bykv.vk.openvk.preload.a.d dVar2 = dVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            Type typeB = aVar.b();
            com.bykv.vk.openvk.preload.a.c.a<?> aVarA = aVar;
            Class<?> clsA = cls;
            while (clsA != Object.class) {
                Field[] declaredFields = clsA.getDeclaredFields();
                int length = declaredFields.length;
                boolean z3 = false;
                int i4 = 0;
                while (i4 < length) {
                    final Field field = declaredFields[i4];
                    boolean zA = a(field, true);
                    boolean zA2 = a(field, z3);
                    if (zA || zA2) {
                        this.d.a(field);
                        Type typeA = com.bykv.vk.openvk.preload.a.b.a.a(aVarA.b(), clsA, field.getGenericType());
                        List<String> listA = a(field);
                        int size = listA.size();
                        aVar2 = aVarA;
                        fieldArr = declaredFields;
                        b bVar = null;
                        for (?? r13 = z3; r13 < size; r13++) {
                            String str = listA.get(r13);
                            if (r13 != 0) {
                                zA = z3;
                            }
                            List<String> list = listA;
                            final com.bykv.vk.openvk.preload.a.c.a<?> aVarA2 = com.bykv.vk.openvk.preload.a.c.a.a(typeA);
                            Class<? super Object> clsA2 = aVarA2.a();
                            if ((clsA2 instanceof Class) && clsA2.isPrimitive()) {
                                i3 = size;
                                z2 = true;
                            } else {
                                i3 = size;
                                z2 = false;
                            }
                            com.bykv.vk.openvk.preload.a.a.a aVar3 = (com.bykv.vk.openvk.preload.a.a.a) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.a.class);
                            int i5 = length;
                            r<?> rVarA = aVar3 != null ? d.a(this.f5205a, dVar2, aVarA2, aVar3) : null;
                            int i6 = i4;
                            boolean z4 = zA;
                            final boolean z5 = rVarA != null;
                            if (rVarA == null) {
                                rVarA = dVar2.a((com.bykv.vk.openvk.preload.a.c.a) aVarA2);
                            }
                            int i7 = i3;
                            final r<?> rVar = rVarA;
                            b bVar2 = (b) linkedHashMap.put(str, new b(str, z4, zA2) { // from class: com.bykv.vk.openvk.preload.a.b.a.h.1
                                @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                                final void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IllegalAccessException, IOException {
                                    (z5 ? rVar : new l(dVar2, rVar, aVarA2.b())).a(cVar, field.get(obj));
                                }

                                @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                                final void a(com.bykv.vk.openvk.preload.a.d.a aVar4, Object obj) throws IllegalAccessException, IOException {
                                    Object objA = rVar.a(aVar4);
                                    if (objA == null && z2) {
                                        return;
                                    }
                                    field.set(obj, objA);
                                }

                                @Override // com.bykv.vk.openvk.preload.a.b.a.h.b
                                public final boolean a(Object obj) throws IllegalAccessException, IOException {
                                    return this.b && field.get(obj) != obj;
                                }
                            });
                            if (bVar == null) {
                                bVar = bVar2;
                            }
                            dVar2 = dVar;
                            zA = z4;
                            i4 = i6;
                            listA = list;
                            size = i7;
                            length = i5;
                            z3 = false;
                        }
                        i = length;
                        z = z3;
                        i2 = i4;
                        if (bVar != null) {
                            throw new IllegalArgumentException(typeB + " declares multiple JSON fields named " + bVar.f5207a);
                        }
                    } else {
                        i = length;
                        z = z3;
                        i2 = i4;
                        aVar2 = aVarA;
                        fieldArr = declaredFields;
                    }
                    i4 = i2 + 1;
                    dVar2 = dVar;
                    aVarA = aVar2;
                    declaredFields = fieldArr;
                    length = i;
                    z3 = z;
                }
                aVarA = com.bykv.vk.openvk.preload.a.c.a.a(com.bykv.vk.openvk.preload.a.b.a.a(aVarA.b(), clsA, clsA.getGenericSuperclass()));
                clsA = aVarA.a();
                dVar2 = dVar;
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
    static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f5207a;
        final boolean b;
        final boolean c;

        abstract void a(com.bykv.vk.openvk.preload.a.d.a aVar, Object obj) throws IllegalAccessException, IOException;

        abstract void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IllegalAccessException, IOException;

        abstract boolean a(Object obj) throws IllegalAccessException, IOException;

        protected b(String str, boolean z, boolean z2) {
            this.f5207a = str;
            this.b = z;
            this.c = z2;
        }
    }

    /* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
    public static final class a<T> extends r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bykv.vk.openvk.preload.a.b.h<T> f5206a;
        private final Map<String, b> b;

        a(com.bykv.vk.openvk.preload.a.b.h<T> hVar, Map<String, b> map) {
            this.f5206a = hVar;
            this.b = map;
        }

        @Override // com.bykv.vk.openvk.preload.a.r
        public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            T tA = this.f5206a.a();
            try {
                aVar.c();
                while (aVar.e()) {
                    b bVar = this.b.get(aVar.g());
                    if (bVar == null || !bVar.c) {
                        aVar.n();
                    } else {
                        bVar.a(aVar, tA);
                    }
                }
                aVar.d();
                return tA;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new p(e2);
            }
        }

        @Override // com.bykv.vk.openvk.preload.a.r
        public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.h();
                return;
            }
            cVar.f();
            try {
                for (b bVar : this.b.values()) {
                    if (bVar.a(t)) {
                        cVar.a(bVar.f5207a);
                        bVar.a(cVar, t);
                    }
                }
                cVar.g();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }
}
