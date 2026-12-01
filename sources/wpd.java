// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wpd extends ymd {
    public final /* synthetic */ aqd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wpd(aqd aqdVar) {
        super((byte) 1);
        this.h = aqdVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        aqd aqdVar = this.h;
        zef.a(i, aqdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = aqdVar.n;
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
