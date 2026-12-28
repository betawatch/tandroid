// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class yhi {
    public static final uhi a = new uhi();
    public static final whi b = new whi();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) gji.g(obj, j);
        if (list instanceof shi) {
            unmodifiableList = ((shi) list).zzd();
        } else {
            if (uhi.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof pii) && (list instanceof dhi)) {
                lfi lfiVar = (lfi) ((dhi) list);
                boolean z = lfiVar.a;
                if (z && z) {
                    lfiVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        gji.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
