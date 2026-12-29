// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zog extends xng {
    public final /* synthetic */ fpg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zog(fpg fpgVar) {
        super((byte) 4);
        this.r = fpgVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        npg npgVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(npgVar.c.x.get(i), npgVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
