// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vpf extends bmf {
    public final /* synthetic */ aqf h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vpf(aqf aqfVar) {
        super((byte) 0);
        this.h = aqfVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        aqf aqfVar = this.h;
        lgh.a(i, aqfVar.r ? 1 : 0);
        Object[] objArr = aqfVar.n;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}
