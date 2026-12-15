// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class ygf {
    public static boolean a(mka mkaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof sud) {
            collection = ((sud) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= mkaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= mkaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = mkaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
