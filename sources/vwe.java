// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vwe extends bve {
    public final /* synthetic */ bxe r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vwe(bxe bxeVar) {
        super((byte) 5);
        this.r = bxeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        bxe bxeVar = this.r;
        ptf.a(i, bxeVar.x);
        Object[] objArr = bxeVar.w;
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
