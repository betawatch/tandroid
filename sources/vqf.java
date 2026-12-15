// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vqf extends LruCache {
    public final /* synthetic */ h07 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vqf(h07 h07Var) {
        super(20);
        this.a = h07Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            l7f.h(arrayList);
            arrayList.add(num);
        }
    }
}
