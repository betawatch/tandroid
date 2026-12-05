// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class zdf {
    public static boolean a(zha zhaVar, Collection collection) {
        collection.getClass();
        if (collection instanceof yrd) {
            collection = ((yrd) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= zhaVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= zhaVar.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = zhaVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
