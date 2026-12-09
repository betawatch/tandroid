// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wwd extends tvd {
    public final /* synthetic */ cxd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwd(cxd cxdVar) {
        super((byte) 4);
        this.r = cxdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        kxd kxdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(kxdVar.c.x.get(i), kxdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
