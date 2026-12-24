// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wlf {
    public static olf a(Object obj, Object obj2) {
        olf olfVar = (olf) obj;
        olf olfVar2 = (olf) obj2;
        if (!olfVar2.isEmpty()) {
            if (!olfVar.a) {
                if (olfVar.isEmpty()) {
                    olfVar = new olf();
                } else {
                    olf olfVar3 = new olf(olfVar);
                    olfVar3.a = true;
                    olfVar = olfVar3;
                }
            }
            olfVar.c();
            if (!olfVar2.isEmpty()) {
                olfVar.putAll(olfVar2);
            }
        }
        return olfVar;
    }

    public static void b(Object obj, Object obj2) {
        olf olfVar = (olf) obj;
        if (obj2 != null) {
            w5c.o();
            return;
        }
        if (olfVar.isEmpty()) {
            return;
        }
        Iterator it = olfVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
