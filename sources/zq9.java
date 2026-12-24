// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zq9 extends b16 {
    public static final zq9 e = new zq9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public zq9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // b16, w06
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        alf.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // w06
    public final Object[] h() {
        return this.c;
    }

    @Override // w06
    public final int k() {
        return this.d;
    }

    @Override // w06
    public final int l() {
        return 0;
    }

    @Override // w06
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
