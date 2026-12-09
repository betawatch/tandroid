// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class v4f {
    public static final f5f a = new f5f();
    public static final t5f b = new t5f();

    public abstract void a(j1f j1fVar, j1f j1fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) fef.l(obj, j);
        if (list instanceof a5f) {
            unmodifiableList = ((a5f) list).zze();
        } else {
            if (f5f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof u9f) && (list instanceof g3f)) {
                g3f g3fVar = (g3f) list;
                if (g3fVar.zza()) {
                    g3fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        fef.d(j, obj, unmodifiableList);
    }
}
