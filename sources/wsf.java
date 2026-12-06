// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wsf extends atf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // atf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) iuf.g(obj2, j);
        int size = list.size();
        List list2 = (List) iuf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof usf ? new ssf(size) : ((list2 instanceof rtf) && (list2 instanceof fsf)) ? ((fsf) list2).zzg(size) : new ArrayList(size);
            iuf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                iuf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof guf) {
                guf gufVar = (guf) list2;
                ssf ssfVar = new ssf(gufVar.size() + size);
                ssfVar.addAll(ssfVar.b.size(), gufVar);
                iuf.i(obj, j, ssfVar);
                arrayList = ssfVar;
            } else if ((list2 instanceof rtf) && (list2 instanceof fsf)) {
                fsf fsfVar = (fsf) list2;
                if (!((nqf) fsfVar).a) {
                    list2 = fsfVar.zzg(list2.size() + size);
                    iuf.i(obj, j, list2);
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
        iuf.i(obj, j, list);
    }
}
