// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class y5g {
    public static final u5g a = new u5g();
    public static final w5g b = new w5g();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) g7g.g(obj, j);
        if (list instanceof s5g) {
            unmodifiableList = ((s5g) list).zzd();
        } else {
            if (u5g.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof p6g) && (list instanceof d5g)) {
                l3g l3gVar = (l3g) ((d5g) list);
                boolean z = l3gVar.a;
                if (z && z) {
                    l3gVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        g7g.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
