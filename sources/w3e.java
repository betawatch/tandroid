// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w3e extends g0e {
    public static final w3e r = new w3e(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public w3e(int i, Object[] objArr) {
        super((byte) 0);
        this.h = objArr;
        this.n = i;
    }

    @Override // g0e, dzd
    public final int f(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // dzd
    public final int g() {
        return this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        juf.a(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // dzd
    public final int j() {
        return 0;
    }

    @Override // dzd
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
