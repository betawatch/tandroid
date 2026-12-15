// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xqf extends LruCache {
    public final /* synthetic */ j07 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xqf(j07 j07Var) {
        super(20);
        this.a = j07Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            n7f.h(arrayList);
            arrayList.add(num);
        }
    }
}
