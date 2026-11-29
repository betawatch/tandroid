// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class zye {
    public static final jze a = new jze();
    public static final xze b = new xze();

    public abstract void a(nve nveVar, nve nveVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) j8f.l(obj, j);
        if (list instanceof eze) {
            unmodifiableList = ((eze) list).zze();
        } else {
            if (jze.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof y3f) && (list instanceof kxe)) {
                kxe kxeVar = (kxe) list;
                if (kxeVar.zza()) {
                    kxeVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        j8f.d(j, obj, unmodifiableList);
    }
}
