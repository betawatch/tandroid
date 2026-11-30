// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w0f {
    public static o0f a(Object obj, Object obj2) {
        o0f o0fVar = (o0f) obj;
        o0f o0fVar2 = (o0f) obj2;
        if (!o0fVar2.isEmpty()) {
            if (!o0fVar.a) {
                if (o0fVar.isEmpty()) {
                    o0fVar = new o0f();
                } else {
                    o0f o0fVar3 = new o0f(o0fVar);
                    o0fVar3.a = true;
                    o0fVar = o0fVar3;
                }
            }
            o0fVar.c();
            if (!o0fVar2.isEmpty()) {
                o0fVar.putAll(o0fVar2);
            }
        }
        return o0fVar;
    }

    public static void b(Object obj, Object obj2) {
        o0f o0fVar = (o0f) obj;
        if (obj2 != null) {
            wtb.o();
            return;
        }
        if (o0fVar.isEmpty()) {
            return;
        }
        Iterator it = o0fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
