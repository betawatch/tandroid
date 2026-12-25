// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x6g extends b7g {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b7g
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) j8g.g(obj2, j);
        int size = list.size();
        List list2 = (List) j8g.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof v6g ? new t6g(size) : ((list2 instanceof s7g) && (list2 instanceof g6g)) ? ((g6g) list2).zzg(size) : new ArrayList(size);
            j8g.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                j8g.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof h8g) {
                h8g h8gVar = (h8g) list2;
                t6g t6gVar = new t6g(h8gVar.size() + size);
                t6gVar.addAll(t6gVar.b.size(), h8gVar);
                j8g.i(obj, j, t6gVar);
                arrayList = t6gVar;
            } else if ((list2 instanceof s7g) && (list2 instanceof g6g)) {
                g6g g6gVar = (g6g) list2;
                if (!((o4g) g6gVar).a) {
                    list2 = g6gVar.zzg(list2.size() + size);
                    j8g.i(obj, j, list2);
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
        j8g.i(obj, j, list);
    }
}
