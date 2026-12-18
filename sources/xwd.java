// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xwd extends hxd {
    public final transient hxd r;

    public xwd(hxd hxdVar) {
        super((byte) 3);
        this.r = hxdVar;
    }

    @Override // hxd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        hxd hxdVar = this.r;
        jwf.a(i, hxdVar.size());
        return hxdVar.get((hxdVar.size() - 1) - i);
    }

    @Override // hxd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // hxd, java.util.List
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

    @Override // hxd
    public final hxd y() {
        return this.r;
    }

    @Override // hxd, java.util.List
    /* renamed from: z */
    public final hxd subList(int i, int i2) {
        hxd hxdVar = this.r;
        jwf.b(i, i2, hxdVar.size());
        return hxdVar.subList(hxdVar.size() - i2, hxdVar.size() - i).y();
    }
}
