// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ypf extends inf {
    public final /* synthetic */ edd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ypf(edd eddVar) {
        super((byte) 3);
        this.h = eddVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        edd eddVar = this.h;
        abf.a(i, eddVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = eddVar.n;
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
