// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wge extends cfe {
    public final /* synthetic */ che r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wge(che cheVar) {
        super((byte) 5);
        this.r = cheVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        che cheVar = this.r;
        cdf.a(i, cheVar.x);
        Object[] objArr = cheVar.w;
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
