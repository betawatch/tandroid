// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wd9 extends vr5 {
    public static final wd9 e = new wd9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public wd9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // vr5, rr5
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a7i.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // rr5
    public final Object[] h() {
        return this.c;
    }

    @Override // rr5
    public final int k() {
        return this.d;
    }

    @Override // rr5
    public final int l() {
        return 0;
    }

    @Override // rr5
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
