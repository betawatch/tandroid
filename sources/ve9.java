// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ve9 extends us5 {
    public final transient ms5 d;
    public final transient we9 e;

    public ve9(ms5 ms5Var, we9 we9Var) {
        this.d = ms5Var;
        this.e = we9Var;
    }

    @Override // cs5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // us5, cs5
    public final is5 h() {
        return this.e;
    }

    @Override // cs5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // cs5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final ufc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
