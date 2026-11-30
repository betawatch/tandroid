// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yod extends lpd {
    public final transient lpd r;

    public yod(lpd lpdVar) {
        super((byte) 4);
        this.r = lpdVar;
    }

    @Override // lpd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        lpd lpdVar = this.r;
        a8f.a(i, lpdVar.size());
        return lpdVar.get((lpdVar.size() - 1) - i);
    }

    @Override // lpd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // lpd, java.util.List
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

    @Override // lpd
    public final lpd y() {
        return this.r;
    }

    @Override // lpd, java.util.List
    /* renamed from: z */
    public final lpd subList(int i, int i2) {
        lpd lpdVar = this.r;
        a8f.b(i, i2, lpdVar.size());
        return lpdVar.subList(lpdVar.size() - i2, lpdVar.size() - i).y();
    }
}
