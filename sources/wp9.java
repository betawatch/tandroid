// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wp9 {
    public final HashMap a = new HashMap();

    public wp9(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            vp9 vp9Var = (vp9) it.next();
            HashMap hashMap = this.a;
            vp9Var.getClass();
            hashMap.put(l93.class, vp9Var.a);
        }
    }

    public wp9() {
    }
}
