// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zd9 extends hs5 {
    public final transient zr5 d;
    public final transient ae9 e;

    public zd9(zr5 zr5Var, ae9 ae9Var) {
        this.d = zr5Var;
        this.e = ae9Var;
    }

    @Override // hs5, rr5
    public final vr5 c() {
        return this.e;
    }

    @Override // rr5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // rr5
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override // rr5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final vgf iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
