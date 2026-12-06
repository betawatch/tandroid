// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vjd extends fkd {
    public final transient fkd r;

    public vjd(fkd fkdVar) {
        super((byte) 3);
        this.r = fkdVar;
    }

    @Override // fkd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        fkd fkdVar = this.r;
        phf.a(i, fkdVar.size());
        return fkdVar.get((fkdVar.size() - 1) - i);
    }

    @Override // fkd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // fkd, java.util.List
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

    @Override // fkd
    public final fkd y() {
        return this.r;
    }

    @Override // fkd, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final fkd subList(int i, int i2) {
        fkd fkdVar = this.r;
        phf.b(i, i2, fkdVar.size());
        return fkdVar.subList(fkdVar.size() - i2, fkdVar.size() - i).y();
    }
}
