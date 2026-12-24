// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class y5e {
    public static final a7e a = new a7e();
    public static final b7e b = new b7e();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) yie.l(j, obj);
        if (list instanceof t5e) {
            unmodifiableList = ((t5e) list).h();
        } else if (a7e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        yie.d(j, obj, unmodifiableList);
    }

    public abstract void b(b2e b2eVar, b2e b2eVar2, long j);
}
