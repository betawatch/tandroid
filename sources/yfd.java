// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yfd extends igd {
    public final transient igd r;

    public yfd(igd igdVar) {
        super((byte) 3);
        this.r = igdVar;
    }

    @Override // igd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        igd igdVar = this.r;
        mdf.a(i, igdVar.size());
        return igdVar.get((igdVar.size() - 1) - i);
    }

    @Override // igd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // igd, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.r.indexOf(obj);
        if (indexOf >= 0) {
            return (r1.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.size();
    }

    @Override // igd
    public final igd y() {
        return this.r;
    }

    @Override // igd, java.util.List
    /* renamed from: z */
    public final igd subList(int i, int i2) {
        igd igdVar = this.r;
        mdf.b(i, i2, igdVar.size());
        return igdVar.subList(igdVar.size() - i2, igdVar.size() - i).y();
    }
}
