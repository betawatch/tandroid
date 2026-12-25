// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v8e extends m6e {
    public static final v8e e = new v8e(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public v8e(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // m6e, v5e
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // v5e
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hsf.a(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // v5e
    public final int h() {
        return 0;
    }

    @Override // v5e
    public final boolean l() {
        return false;
    }

    @Override // v5e
    public final Object[] m() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
