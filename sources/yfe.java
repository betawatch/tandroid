// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class yfe extends eee {
    public final /* synthetic */ ege r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yfe(ege egeVar) {
        super((byte) 5);
        this.r = egeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        ege egeVar = this.r;
        dcf.a(i, egeVar.x);
        Object[] objArr = egeVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.x;
    }
}
