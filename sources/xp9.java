// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xp9 extends d16 {
    public final transient v06 d;
    public final transient yp9 e;

    public xp9(v06 v06Var, yp9 yp9Var) {
        this.d = v06Var;
        this.e = yp9Var;
    }

    @Override // d16, m06
    public final r06 c() {
        return this.e;
    }

    @Override // m06, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // m06
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override // m06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final xce iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
