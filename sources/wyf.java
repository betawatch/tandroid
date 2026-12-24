// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wyf extends azf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // azf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) i0g.g(obj2, j);
        int size = list.size();
        List list2 = (List) i0g.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof uyf ? new syf(size) : ((list2 instanceof rzf) && (list2 instanceof fyf)) ? ((fyf) list2).zzg(size) : new ArrayList(size);
            i0g.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                i0g.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof g0g) {
                g0g g0gVar = (g0g) list2;
                syf syfVar = new syf(g0gVar.size() + size);
                syfVar.addAll(syfVar.b.size(), g0gVar);
                i0g.i(obj, j, syfVar);
                arrayList = syfVar;
            } else if ((list2 instanceof rzf) && (list2 instanceof fyf)) {
                fyf fyfVar = (fyf) list2;
                if (!((nwf) fyfVar).a) {
                    list2 = fyfVar.zzg(list2.size() + size);
                    i0g.i(obj, j, list2);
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
        i0g.i(obj, j, list);
    }
}
