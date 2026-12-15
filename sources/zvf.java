// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zvf extends vmf {
    public final /* synthetic */ lwf h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zvf(lwf lwfVar) {
        super((byte) 2);
        this.h = lwfVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        lwf lwfVar = this.h;
        phf.a(i, lwfVar.r ? 1 : 0);
        Object[] objArr = lwfVar.n;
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
