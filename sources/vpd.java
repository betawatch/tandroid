// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vpd extends fqd {
    public final transient fqd r;

    public vpd(fqd fqdVar) {
        super((byte) 3);
        this.r = fqdVar;
    }

    @Override // fqd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        fqd fqdVar = this.r;
        onf.a(i, fqdVar.size());
        return fqdVar.get((fqdVar.size() - 1) - i);
    }

    @Override // fqd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // fqd, java.util.List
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

    @Override // fqd
    public final fqd y() {
        return this.r;
    }

    @Override // fqd, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final fqd subList(int i, int i2) {
        fqd fqdVar = this.r;
        onf.b(i, i2, fqdVar.size());
        return fqdVar.subList(fqdVar.size() - i2, fqdVar.size() - i).y();
    }
}
