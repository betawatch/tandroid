// default package

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class v7f {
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

    public static wia b(Set set, gr8 gr8Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof wia)) {
                return new xia(set2, gr8Var);
            }
            wia wiaVar = (wia) set2;
            gr8 gr8Var2 = wiaVar.b;
            gr8Var2.getClass();
            return new xia((SortedSet) wiaVar.a, new hr8(Arrays.asList(gr8Var2, gr8Var)));
        }
        if (!(set instanceof wia)) {
            set.getClass();
            return new wia(set, gr8Var);
        }
        wia wiaVar2 = (wia) set;
        gr8 gr8Var3 = wiaVar2.b;
        gr8Var3.getClass();
        return new wia(wiaVar2.a, new hr8(Arrays.asList(gr8Var3, gr8Var)));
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

    public static via d(nu5 nu5Var, nu5 nu5Var2) {
        g5f.l(nu5Var, "set1");
        g5f.l(nu5Var2, "set2");
        return new via(nu5Var, nu5Var2);
    }
}
