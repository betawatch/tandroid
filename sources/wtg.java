// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wtg extends qtg {
    public static final wtg e = new wtg(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public wtg(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override // qtg, dtg
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // dtg
    public final int g() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        u4i.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override // dtg
    public final boolean k() {
        return false;
    }

    @Override // dtg
    public final Object[] l() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
