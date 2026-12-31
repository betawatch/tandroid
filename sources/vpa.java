// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vpa extends hs5 {
    public final transient Object d;

    public vpa(Object obj) {
        obj.getClass();
        this.d = obj;
    }

    @Override // hs5, rr5
    public final vr5 c() {
        return vr5.u(this.d);
    }

    @Override // rr5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override // rr5
    public final int g(int i, Object[] objArr) {
        objArr[i] = this.d;
        return i + 1;
    }

    @Override // hs5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // rr5
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final vgf iterator() {
        return new jy5(this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.d.toString() + ']';
    }
}
