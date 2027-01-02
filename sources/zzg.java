// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzg {
    public static final c1h a = new c1h();
    public static final d1h b = new d1h();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) zch.l(j, obj);
        if (list instanceof vzg) {
            unmodifiableList = ((vzg) list).j();
        } else if (c1h.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        zch.d(j, obj, unmodifiableList);
    }

    public abstract void b(dwg dwgVar, dwg dwgVar2, long j);
}
