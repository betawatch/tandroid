// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yfg extends jcg {
    public static final yfg r = new yfg(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public yfg(int i, Object[] objArr) {
        super((byte) 0);
        this.h = objArr;
        this.n = i;
    }

    @Override // jcg, gbg
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // gbg
    public final int g() {
        return this.n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        l8i.a(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // gbg
    public final int h() {
        return 0;
    }

    @Override // gbg
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
