// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ztf {
    public static boolean a(cua cuaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof e6e) {
            collection = ((e6e) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= cuaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= cuaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = cuaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
