// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class z9f {
    public static boolean a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                return set.containsAll(set2);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static jka b(Set set, js8 js8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof jka)) {
                return new kka(set2, js8Var);
            }
            jka jkaVar = (jka) set2;
            js8 js8Var2 = jkaVar.b;
            js8Var2.getClass();
            return new kka((SortedSet) jkaVar.a, new ks8(Arrays.asList(js8Var2, js8Var)));
        }
        if (!(set instanceof jka)) {
            set.getClass();
            return new jka(set, js8Var);
        }
        jka jkaVar2 = (jka) set;
        js8 js8Var3 = jkaVar2.b;
        js8Var3.getClass();
        return new jka(jkaVar2.a, new ks8(Arrays.asList(js8Var3, js8Var)));
    }

    public static int c(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static ika d(kv5 kv5Var, kv5 kv5Var2) {
        k7f.l(kv5Var, "set1");
        k7f.l(kv5Var2, "set2");
        return new ika(kv5Var, kv5Var2);
    }
}
