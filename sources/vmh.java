// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vmh extends LruCache {
    public final /* synthetic */ y57 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vmh(y57 y57Var) {
        super(20);
        this.a = y57Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            g4h.h(arrayList);
            arrayList.add(num);
        }
    }
}
