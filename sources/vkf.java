// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class vkf {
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

    public static jsa b(Set set, dz8 dz8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof jsa)) {
                return new ksa(set2, dz8Var);
            }
            jsa jsaVar = (jsa) set2;
            dz8 dz8Var2 = jsaVar.b;
            dz8Var2.getClass();
            return new ksa((SortedSet) jsaVar.a, new ez8(Arrays.asList(dz8Var2, dz8Var)));
        }
        if (!(set instanceof jsa)) {
            set.getClass();
            return new jsa(set, dz8Var);
        }
        jsa jsaVar2 = (jsa) set;
        dz8 dz8Var3 = jsaVar2.b;
        dz8Var3.getClass();
        return new jsa(jsaVar2.a, new ez8(Arrays.asList(dz8Var3, dz8Var)));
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

    public static isa d(g06 g06Var, g06 g06Var2) {
        nif.l(g06Var, "set1");
        nif.l(g06Var2, "set2");
        return new isa(g06Var, g06Var2, (byte) 0);
    }
}
