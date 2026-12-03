// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wqd extends ynd {
    public final /* synthetic */ ard h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqd(ard ardVar) {
        super((byte) 1);
        this.h = ardVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        ard ardVar = this.h;
        zff.a(i, ardVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = ardVar.n;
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
