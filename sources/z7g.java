// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z7g extends j5g {
    public final /* synthetic */ mvd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7g(mvd mvdVar) {
        super((byte) 3);
        this.h = mvdVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        mvd mvdVar = this.h;
        suf.a(i, mvdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = mvdVar.n;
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
