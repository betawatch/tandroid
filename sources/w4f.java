// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class w4f extends m4f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m4f
    public final void a(a1f a1fVar, a1f a1fVar2, long j) {
        ArrayList arrayList;
        List list = (List) xdf.l(a1fVar2, j);
        int size = list.size();
        List list2 = (List) xdf.l(a1fVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof r4f ? new c4f(size) : ((list2 instanceof l9f) && (list2 instanceof x2f)) ? ((x2f) list2).zza(size) : new ArrayList(size);
            xdf.d(j, a1fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                xdf.d(j, a1fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof idf) {
                idf idfVar = (idf) list2;
                c4f c4fVar = new c4f(idfVar.a.size() + size);
                c4fVar.addAll(idfVar);
                xdf.d(j, a1fVar, c4fVar);
                arrayList = c4fVar;
            } else if ((list2 instanceof l9f) && (list2 instanceof x2f)) {
                x2f x2fVar = (x2f) list2;
                if (!x2fVar.zza()) {
                    list2 = x2fVar.zza(list2.size() + size);
                    xdf.d(j, a1fVar, list2);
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
        xdf.d(j, a1fVar, list);
    }
}
