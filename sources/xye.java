// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xye extends nye {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nye
    public final void a(bve bveVar, bve bveVar2, long j) {
        ArrayList arrayList;
        List list = (List) x7f.l(bveVar2, j);
        int size = list.size();
        List list2 = (List) x7f.l(bveVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof sye ? new dye(size) : ((list2 instanceof m3f) && (list2 instanceof ywe)) ? ((ywe) list2).zza(size) : new ArrayList(size);
            x7f.d(j, bveVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                x7f.d(j, bveVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof i7f) {
                i7f i7fVar = (i7f) list2;
                dye dyeVar = new dye(i7fVar.a.size() + size);
                dyeVar.addAll(i7fVar);
                x7f.d(j, bveVar, dyeVar);
                arrayList = dyeVar;
            } else if ((list2 instanceof m3f) && (list2 instanceof ywe)) {
                ywe yweVar = (ywe) list2;
                if (!yweVar.zza()) {
                    list2 = yweVar.zza(list2.size() + size);
                    x7f.d(j, bveVar, list2);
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
        x7f.d(j, bveVar, list);
    }
}
