// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class z5e extends p4e implements Set, j$.util.Set {
    public transient g5e b;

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

    @Override // p4e
    public g5e k() {
        g5e g5eVar = this.b;
        if (g5eVar != null) {
            return g5eVar;
        }
        g5e n = n();
        this.b = n;
        return n;
    }

    public g5e n() {
        Object[] array = toArray(p4e.a);
        u4e u4eVar = g5e.b;
        return g5e.o(array.length, array);
    }
}
