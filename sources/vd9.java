// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vd9 extends nr5 {
    public static final vd9 r = new vd9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient vd9 n;

    public vd9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? hs5.o(i) : 0;
        Object k = be9.k(objArr, i, o, 0);
        if (k instanceof Object[]) {
            throw ((yr5) ((Object[]) k)[2]).a();
        }
        this.d = k;
        Object k2 = be9.k(objArr, i, o, 1);
        if (k2 instanceof Object[]) {
            throw ((yr5) ((Object[]) k2)[2]).a();
        }
        this.n = new vd9(k2, objArr, i, this);
    }

    @Override // zr5
    public final hs5 c() {
        boolean z = this.f;
        return new yd9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // zr5
    public final hs5 d() {
        boolean z = this.f;
        return new zd9(this, new ae9(z ? 1 : 0, this.h, this.e));
    }

    @Override // zr5, java.util.Map
    public final Object get(Object obj) {
        Object l = be9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public vd9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public vd9(Object obj, Object[] objArr, int i, vd9 vd9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = vd9Var;
    }
}
