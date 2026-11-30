// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zof extends dpf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dpf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) lqf.g(obj2, j);
        int size = list.size();
        List list2 = (List) lqf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof xof ? new vof(size) : ((list2 instanceof upf) && (list2 instanceof iof)) ? ((iof) list2).zzg(size) : new ArrayList(size);
            lqf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                lqf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof jqf) {
                jqf jqfVar = (jqf) list2;
                vof vofVar = new vof(jqfVar.size() + size);
                vofVar.addAll(vofVar.b.size(), jqfVar);
                lqf.i(obj, j, vofVar);
                arrayList = vofVar;
            } else if ((list2 instanceof upf) && (list2 instanceof iof)) {
                iof iofVar = (iof) list2;
                if (!((qmf) iofVar).a) {
                    list2 = iofVar.zzg(list2.size() + size);
                    lqf.i(obj, j, list2);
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
        lqf.i(obj, j, list);
    }
}
