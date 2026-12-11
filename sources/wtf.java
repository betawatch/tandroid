// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wtf extends tkf {
    public final /* synthetic */ iuf h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wtf(iuf iufVar) {
        super((byte) 2);
        this.h = iufVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        iuf iufVar = this.h;
        mff.a(i, iufVar.r ? 1 : 0);
        Object[] objArr = iufVar.n;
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
