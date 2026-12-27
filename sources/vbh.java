// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class vbh {
    public static boolean a(vsa vsaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof wnf) {
            collection = ((wnf) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= vsaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= vsaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = vsaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
