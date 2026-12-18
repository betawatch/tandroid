// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z3e extends g0e {
    public final /* synthetic */ e4e h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3e(e4e e4eVar) {
        super((byte) 0);
        this.h = e4eVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        e4e e4eVar = this.h;
        juf.a(i, e4eVar.r ? 1 : 0);
        Object[] objArr = e4eVar.n;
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
