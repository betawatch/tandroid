// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class x3f {
    public static final h4f a = new h4f();
    public static final v4f b = new v4f();

    public abstract void a(l0f l0fVar, l0f l0fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) gdf.l(obj, j);
        if (list instanceof c4f) {
            unmodifiableList = ((c4f) list).zze();
        } else {
            if (h4f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof v8f) && (list instanceof i2f)) {
                i2f i2fVar = (i2f) list;
                if (i2fVar.zza()) {
                    i2fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        gdf.d(j, obj, unmodifiableList);
    }
}
