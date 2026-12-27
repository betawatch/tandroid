// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class vrf extends lqf implements Set, j$.util.Set {
    public transient crf b;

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

    @Override // lqf
    public crf k() {
        crf crfVar = this.b;
        if (crfVar != null) {
            return crfVar;
        }
        crf n = n();
        this.b = n;
        return n;
    }

    public crf n() {
        Object[] array = toArray(lqf.a);
        qqf qqfVar = crf.b;
        return crf.o(array.length, array);
    }
}
