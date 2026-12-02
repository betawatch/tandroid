// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xpd extends zmd {
    public final /* synthetic */ bqd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xpd(bqd bqdVar) {
        super((byte) 1);
        this.h = bqdVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        bqd bqdVar = this.h;
        aff.a(i, bqdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = bqdVar.n;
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
