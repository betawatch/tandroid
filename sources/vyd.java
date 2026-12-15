// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vyd extends sxd {
    public final /* synthetic */ bzd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vyd(bzd bzdVar) {
        super((byte) 4);
        this.r = bzdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        jzd jzdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(jzdVar.c.x.get(i), jzdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
