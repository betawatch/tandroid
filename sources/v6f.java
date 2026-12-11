// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class v6f {
    public static n6f a(Object obj, Object obj2) {
        n6f n6fVar = (n6f) obj;
        n6f n6fVar2 = (n6f) obj2;
        if (!n6fVar2.isEmpty()) {
            if (!n6fVar.a) {
                if (n6fVar.isEmpty()) {
                    n6fVar = new n6f();
                } else {
                    n6f n6fVar3 = new n6f(n6fVar);
                    n6fVar3.a = true;
                    n6fVar = n6fVar3;
                }
            }
            n6fVar.c();
            if (!n6fVar2.isEmpty()) {
                n6fVar.putAll(n6fVar2);
            }
        }
        return n6fVar;
    }

    public static void b(Object obj, Object obj2) {
        n6f n6fVar = (n6f) obj;
        if (obj2 != null) {
            odc.d();
            return;
        }
        if (n6fVar.isEmpty()) {
            return;
        }
        Iterator it = n6fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
