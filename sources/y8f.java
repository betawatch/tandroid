// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class y8f {
    public static q8f a(Object obj, Object obj2) {
        q8f q8fVar = (q8f) obj;
        q8f q8fVar2 = (q8f) obj2;
        if (!q8fVar2.isEmpty()) {
            if (!q8fVar.a) {
                if (q8fVar.isEmpty()) {
                    q8fVar = new q8f();
                } else {
                    q8f q8fVar3 = new q8f(q8fVar);
                    q8fVar3.a = true;
                    q8fVar = q8fVar3;
                }
            }
            q8fVar.c();
            if (!q8fVar2.isEmpty()) {
                q8fVar.putAll(q8fVar2);
            }
        }
        return q8fVar;
    }

    public static void b(Object obj, Object obj2) {
        q8f q8fVar = (q8f) obj;
        if (obj2 != null) {
            nfc.e();
            return;
        }
        if (q8fVar.isEmpty()) {
            return;
        }
        Iterator it = q8fVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
