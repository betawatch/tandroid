// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class we9 extends vs5 {
    public final transient ns5 d;
    public final transient xe9 e;

    public we9(ns5 ns5Var, xe9 xe9Var) {
        this.d = ns5Var;
        this.e = xe9Var;
    }

    @Override // ds5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.get(obj) != null;
    }

    @Override // vs5, ds5
    public final js5 h() {
        return this.e;
    }

    @Override // ds5
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override // ds5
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
