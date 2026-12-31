// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zsi extends dti {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dti
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) lui.g(obj2, j);
        int size = list.size();
        List list2 = (List) lui.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof xsi ? new vsi(size) : ((list2 instanceof uti) && (list2 instanceof isi)) ? ((isi) list2).zzg(size) : new ArrayList(size);
            lui.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                lui.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof jui) {
                jui juiVar = (jui) list2;
                vsi vsiVar = new vsi(juiVar.size() + size);
                vsiVar.addAll(vsiVar.b.size(), juiVar);
                lui.i(obj, j, vsiVar);
                arrayList = vsiVar;
            } else if ((list2 instanceof uti) && (list2 instanceof isi)) {
                isi isiVar = (isi) list2;
                if (!((qqi) isiVar).a) {
                    list2 = isiVar.zzg(list2.size() + size);
                    lui.i(obj, j, list2);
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
        lui.i(obj, j, list);
    }
}
