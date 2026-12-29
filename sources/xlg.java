// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class xlg extends mkg implements Set, j$.util.Set {
    public transient elg b;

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

    @Override // mkg
    public elg k() {
        elg elgVar = this.b;
        if (elgVar != null) {
            return elgVar;
        }
        elg n = n();
        this.b = n;
        return n;
    }

    public elg n() {
        Object[] array = toArray(mkg.a);
        rkg rkgVar = elg.b;
        return elg.o(array.length, array);
    }
}
