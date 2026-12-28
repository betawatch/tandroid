// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class yog {
    public static final aqg a = new aqg();
    public static final bqg b = new bqg();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) y1h.l(j, obj);
        if (list instanceof uog) {
            unmodifiableList = ((uog) list).j();
        } else if (aqg.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        y1h.d(j, obj, unmodifiableList);
    }

    public abstract void b(blg blgVar, blg blgVar2, long j);
}
