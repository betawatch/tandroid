// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class we9 extends ws5 {
    public final transient os5 d;
    public final transient xe9 e;

    public we9(os5 os5Var, xe9 xe9Var) {
        this.d = os5Var;
        this.e = xe9Var;
    }

    @Override // es5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // ws5, es5
    public final ks5 h() {
        return this.e;
    }

    @Override // es5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // es5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final vfc iterator() {
        return this.e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }
}
