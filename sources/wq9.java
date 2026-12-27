// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wq9 extends f16 {
    public final transient x06 d;
    public final transient xq9 e;

    public wq9(x06 x06Var, xq9 xq9Var) {
        this.d = x06Var;
        this.e = xq9Var;
    }

    @Override // f16, o06
    public final t06 c() {
        return this.e;
    }

    @Override // o06, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // o06
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override // o06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final jee iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
