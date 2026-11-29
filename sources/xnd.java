// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class xnd extends nmd implements Set, j$.util.Set {
    public transient end b;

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

    @Override // nmd
    public end k() {
        end endVar = this.b;
        if (endVar != null) {
            return endVar;
        }
        end n = n();
        this.b = n;
        return n;
    }

    public end n() {
        Object[] array = toArray(nmd.a);
        smd smdVar = end.b;
        return end.o(array.length, array);
    }
}
