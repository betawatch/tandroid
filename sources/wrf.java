// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wrf extends npf {
    public static final wrf e = new wrf(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public wrf(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // npf, wof
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // wof
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nbh.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // wof
    public final int h() {
        return 0;
    }

    @Override // wof
    public final boolean l() {
        return false;
    }

    @Override // wof
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
