// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class xnf {
    public static final tnf a = new tnf();
    public static final vnf b = new vnf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) fpf.g(obj, j);
        if (list instanceof rnf) {
            unmodifiableList = ((rnf) list).zzd();
        } else {
            if (tnf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof oof) && (list instanceof cnf)) {
                klf klfVar = (klf) ((cnf) list);
                boolean z = klfVar.a;
                if (z && z) {
                    klfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        fpf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
