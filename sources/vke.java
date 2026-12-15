// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vke extends bje {
    public final /* synthetic */ ble r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vke(ble bleVar) {
        super((byte) 5);
        this.r = bleVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        ble bleVar = this.r;
        ehf.a(i, bleVar.x);
        Object[] objArr = bleVar.w;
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
