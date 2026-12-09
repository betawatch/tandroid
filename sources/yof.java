// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yof extends LruCache {
    public final /* synthetic */ uz6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yof(uz6 uz6Var) {
        super(20);
        this.a = uz6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            o5f.h(arrayList);
            arrayList.add(num);
        }
    }
}
