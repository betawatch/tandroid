// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yp9 extends o06 {
    public static final yp9 r = new yp9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient yp9 n;

    public yp9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? j16.o(i) : 0;
        Object k = eq9.k(objArr, i, o, 0);
        if (k instanceof Object[]) {
            throw ((a16) ((Object[]) k)[2]).a();
        }
        this.d = k;
        Object k2 = eq9.k(objArr, i, o, 1);
        if (k2 instanceof Object[]) {
            throw ((a16) ((Object[]) k2)[2]).a();
        }
        this.n = new yp9(k2, objArr, i, this);
    }

    @Override // b16
    public final j16 c() {
        boolean z = this.f;
        return new bq9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // b16
    public final j16 d() {
        boolean z = this.f;
        return new cq9(this, new dq9(z ? 1 : 0, this.h, this.e));
    }

    @Override // b16, java.util.Map
    public final Object get(Object obj) {
        Object l = eq9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public yp9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public yp9(Object obj, Object[] objArr, int i, yp9 yp9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = yp9Var;
    }
}
