// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class znf extends LruCache {
    public final /* synthetic */ ky6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public znf(ky6 ky6Var) {
        super(20);
        this.a = ky6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            n4f.h(arrayList);
            arrayList.add(num);
        }
    }
}
