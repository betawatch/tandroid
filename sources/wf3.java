// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wf3 {
    public final String a;
    public final a55 b;

    public wf3(Set set, a55 a55Var) {
        this.a = b(set);
        this.b = a55Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ib0 ib0Var = (ib0) it.next();
            sb.append(ib0Var.a);
            sb.append('/');
            sb.append(ib0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        a55 a55Var = this.b;
        synchronized (((HashSet) a55Var.b)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) a55Var.b);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(a55Var.N0());
    }
}
