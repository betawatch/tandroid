// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wae extends qae {
    public static final wae e = new wae(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public wae(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // qae, dae
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        skf.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // dae
    public final int i() {
        return this.d;
    }

    @Override // dae
    public final boolean k() {
        return false;
    }

    @Override // dae
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
