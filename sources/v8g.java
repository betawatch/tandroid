// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v8g extends szf {
    public final /* synthetic */ h9g h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8g(h9g h9gVar) {
        super((byte) 2);
        this.h = h9gVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        h9g h9gVar = this.h;
        yuf.a(i, h9gVar.r ? 1 : 0);
        Object[] objArr = h9gVar.n;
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
