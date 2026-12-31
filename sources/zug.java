// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zug extends mvg {
    public final transient mvg r;

    public zug(mvg mvgVar) {
        super((byte) 4);
        this.r = mvgVar;
    }

    @Override // mvg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        mvg mvgVar = this.r;
        rgi.a(i, mvgVar.size());
        return mvgVar.get((mvgVar.size() - 1) - i);
    }

    @Override // mvg, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // mvg, java.util.List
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

    @Override // mvg
    public final mvg y() {
        return this.r;
    }

    @Override // mvg, java.util.List
    /* renamed from: z */
    public final mvg subList(int i, int i2) {
        mvg mvgVar = this.r;
        rgi.b(i, i2, mvgVar.size());
        return mvgVar.subList(mvgVar.size() - i2, mvgVar.size() - i).y();
    }
}
