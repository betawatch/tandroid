// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class y57 extends l2c {
    public final l2c e;
    public final ru5 f;
    public final ru5 g;

    public y57(l2c l2cVar, ru5 ru5Var, ru5 ru5Var2) {
        this.e = l2cVar;
        this.f = ru5Var;
        this.g = ru5Var2;
    }

    @Override // l2c
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // l2c
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        l2c l2cVar = this.e;
        return (!z || (obj2 = ((ki9) this.g).n.get(obj)) == null) ? l2cVar.b(obj) : l2cVar.b(obj2);
    }

    @Override // l2c
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // l2c
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // l2c
    public final i2c f(int i, i2c i2cVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, i2cVar, z);
        if (z) {
            Object obj = i2cVar.a;
            ru5 ru5Var = this.g;
            if (obj != null && (str2 = (String) ru5Var.get(obj)) != null) {
                i2cVar.a = str2;
            }
            Object obj2 = i2cVar.b;
            if (obj2 != null && (str = (String) ru5Var.get(obj2)) != null) {
                i2cVar.b = str;
            }
        }
        return i2cVar;
    }

    @Override // l2c
    public final int h() {
        return this.e.h();
    }

    @Override // l2c
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // l2c
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // l2c
    public final k2c m(int i, k2c k2cVar, long j) {
        String str;
        this.e.m(i, k2cVar, j);
        Object obj = k2cVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            k2cVar.a = str;
        }
        return k2cVar;
    }

    @Override // l2c
    public final int o() {
        return this.e.o();
    }
}
