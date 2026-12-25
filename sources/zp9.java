// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zp9 extends x06 {
    public static final zp9 e = new zp9(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public zp9(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // x06, s06
    public final int g(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tjf.j(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // s06
    public final Object[] h() {
        return this.c;
    }

    @Override // s06
    public final int k() {
        return this.d;
    }

    @Override // s06
    public final int l() {
        return 0;
    }

    @Override // s06
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
