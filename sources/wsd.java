// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class wsd extends nrd implements Set, j$.util.Set {
    public transient esd b;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    @Override // nrd
    public esd k() {
        esd esdVar = this.b;
        if (esdVar != null) {
            return esdVar;
        }
        esd n = n();
        this.b = n;
        return n;
    }

    public esd n() {
        Object[] array = toArray(nrd.a);
        srd srdVar = esd.b;
        return esd.o(array.length, array);
    }
}
