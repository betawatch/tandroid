// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xgi extends LruCache {
    public final /* synthetic */ h07 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgi(h07 h07Var) {
        super(20);
        this.a = h07Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            ryh.h(arrayList);
            arrayList.add(num);
        }
    }
}
