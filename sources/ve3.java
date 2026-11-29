// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ve3 {
    public final String a;
    public final p15 b;

    public ve3(Set set, p15 p15Var) {
        this.a = b(set);
        this.b = p15Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ab0 ab0Var = (ab0) it.next();
            sb.append(ab0Var.a);
            sb.append('/');
            sb.append(ab0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        p15 p15Var = this.b;
        synchronized (((HashSet) p15Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) p15Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(p15Var.G());
    }
}
