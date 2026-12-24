// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yq9 extends s06 {
    public static final yq9 r = new yq9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient yq9 n;

    public yq9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? n16.o(i) : 0;
        Object k = er9.k(objArr, i, o, 0);
        if (k instanceof Object[]) {
            throw ((e16) ((Object[]) k)[2]).a();
        }
        this.d = k;
        Object k2 = er9.k(objArr, i, o, 1);
        if (k2 instanceof Object[]) {
            throw ((e16) ((Object[]) k2)[2]).a();
        }
        this.n = new yq9(k2, objArr, i, this);
    }

    @Override // f16
    public final n16 c() {
        boolean z = this.f;
        return new br9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // f16
    public final n16 d() {
        boolean z = this.f;
        return new cr9(this, new dr9(z ? 1 : 0, this.h, this.e));
    }

    @Override // f16, java.util.Map
    public final Object get(Object obj) {
        Object l = er9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public yq9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public yq9(Object obj, Object[] objArr, int i, yq9 yq9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = yq9Var;
    }
}
