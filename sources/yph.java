// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yph extends cqh {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cqh
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) krh.g(obj2, j);
        int size = list.size();
        List list2 = (List) krh.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof wph ? new uph(size) : ((list2 instanceof tqh) && (list2 instanceof hph)) ? ((hph) list2).zzg(size) : new ArrayList(size);
            krh.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                krh.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof irh) {
                irh irhVar = (irh) list2;
                uph uphVar = new uph(irhVar.size() + size);
                uphVar.addAll(uphVar.b.size(), irhVar);
                krh.i(obj, j, uphVar);
                arrayList = uphVar;
            } else if ((list2 instanceof tqh) && (list2 instanceof hph)) {
                hph hphVar = (hph) list2;
                if (!((onh) hphVar).a) {
                    list2 = hphVar.zzg(list2.size() + size);
                    krh.i(obj, j, list2);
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
        krh.i(obj, j, list);
    }
}
