// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x97 implements gy9 {
    public final mx4 a;
    public final sgf b;
    public final n94 c;

    public x97(sgf sgfVar, n94 n94Var, mx4 mx4Var) {
        this.b = sgfVar;
        n94Var.getClass();
        this.c = n94Var;
        this.a = mx4Var;
    }

    @Override // gy9
    public final mx4 a() {
        mx4 mx4Var = this.a;
        return qp8.B(mx4Var) ? mx4Var.i() : ((kx4) mx4Var.c(5)).b();
    }

    @Override // gy9
    public final void b(Object obj, Object obj2) {
        jy9.k(this.b, obj, obj2);
    }

    @Override // gy9
    public final void c(Object obj) {
        this.b.getClass();
        rgf rgfVar = ((mx4) obj).unknownFields;
        if (rgfVar.e) {
            rgfVar.e = false;
        }
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    @Override // gy9
    public final void d(Object obj, tm6 tm6Var) {
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    @Override // gy9
    public final boolean e(Object obj) {
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    @Override // gy9
    public final boolean f(mx4 mx4Var, mx4 mx4Var2) {
        this.b.getClass();
        return mx4Var.unknownFields.equals(mx4Var2.unknownFields);
    }

    @Override // gy9
    public final int g(mx4 mx4Var) {
        this.b.getClass();
        return mx4Var.unknownFields.hashCode();
    }

    @Override // gy9
    public final int h(mx4 mx4Var) {
        this.b.getClass();
        rgf rgfVar = mx4Var.unknownFields;
        int i = rgfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < rgfVar.a; i3++) {
            int i4 = rgfVar.b[i3] >>> 3;
            v61 v61Var = (v61) rgfVar.c[i3];
            int h = fl2.h(i4) + fl2.g(2) + (fl2.g(1) << 1);
            int g = fl2.g(3);
            int size = v61Var.size();
            i2 += fl2.h(size) + size + g + h;
        }
        rgfVar.d = i2;
        return i2;
    }

    @Override // gy9
    public final void i(Object obj, vg0 vg0Var, m94 m94Var) {
        this.b.getClass();
        sgf.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
