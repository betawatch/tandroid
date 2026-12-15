// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z6f extends p6f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p6f
    public final void a(d3f d3fVar, d3f d3fVar2, long j) {
        ArrayList arrayList;
        List list = (List) zff.l(d3fVar2, j);
        int size = list.size();
        List list2 = (List) zff.l(d3fVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof u6f ? new f6f(size) : ((list2 instanceof obf) && (list2 instanceof a5f)) ? ((a5f) list2).zza(size) : new ArrayList(size);
            zff.d(j, d3fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                zff.d(j, d3fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof kff) {
                kff kffVar = (kff) list2;
                f6f f6fVar = new f6f(kffVar.a.size() + size);
                f6fVar.addAll(kffVar);
                zff.d(j, d3fVar, f6fVar);
                arrayList = f6fVar;
            } else if ((list2 instanceof obf) && (list2 instanceof a5f)) {
                a5f a5fVar = (a5f) list2;
                if (!a5fVar.zza()) {
                    list2 = a5fVar.zza(list2.size() + size);
                    zff.d(j, d3fVar, list2);
                }
            }
            list2 = arrayList;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        zff.d(j, d3fVar, list);
    }
}
