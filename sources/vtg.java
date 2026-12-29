// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class vtg extends ssg {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ssg
    public final void b(vog vogVar, vog vogVar2, long j) {
        ArrayList arrayList;
        List list = (List) s5h.l(j, vogVar2);
        int size = list.size();
        List list2 = (List) s5h.l(j, vogVar);
        if (list2.isEmpty()) {
            list2 = list2 instanceof osg ? new dsg(size) : new ArrayList(size);
            s5h.d(j, vogVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof c5h) {
                c5h c5hVar = (c5h) list2;
                dsg dsgVar = new dsg(c5hVar.a.size() + size);
                dsgVar.addAll(c5hVar);
                arrayList = dsgVar;
            }
            s5h.d(j, vogVar, arrayList);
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
        s5h.d(j, vogVar, list);
    }
}
