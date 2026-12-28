// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zji extends jhi {
    public final /* synthetic */ n7g h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zji(n7g n7gVar) {
        super((byte) 3);
        this.h = n7gVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        n7g n7gVar = this.h;
        r8i.a(i, n7gVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = n7gVar.n;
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
