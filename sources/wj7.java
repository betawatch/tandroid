// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wj7 implements bca {
    public final c45 a;
    public final fee b;
    public final cf4 c;

    public wj7(fee feeVar, cf4 cf4Var, c45 c45Var) {
        this.b = feeVar;
        cf4Var.getClass();
        this.c = cf4Var;
        this.a = c45Var;
    }

    @Override // bca
    public final c45 a() {
        c45 c45Var = this.a;
        return g19.B(c45Var) ? c45Var.i() : ((a45) c45Var.c(5)).b();
    }

    @Override // bca
    public final void b(Object obj, Object obj2) {
        eca.k(this.b, obj, obj2);
    }

    @Override // bca
    public final void c(Object obj) {
        this.b.getClass();
        eee eeeVar = ((c45) obj).unknownFields;
        if (eeeVar.e) {
            eeeVar.e = false;
        }
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    @Override // bca
    public final boolean d(Object obj) {
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    @Override // bca
    public final boolean e(c45 c45Var, c45 c45Var2) {
        this.b.getClass();
        return c45Var.unknownFields.equals(c45Var2.unknownFields);
    }

    @Override // bca
    public final int f(c45 c45Var) {
        this.b.getClass();
        return c45Var.unknownFields.hashCode();
    }

    @Override // bca
    public final void g(Object obj, g4a g4aVar) {
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    @Override // bca
    public final int h(c45 c45Var) {
        this.b.getClass();
        eee eeeVar = c45Var.unknownFields;
        int i = eeeVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < eeeVar.a; i3++) {
            int i4 = eeeVar.b[i3] >>> 3;
            k81 k81Var = (k81) eeeVar.c[i3];
            int h = gp2.h(i4) + gp2.g(2) + (gp2.g(1) << 1);
            int g = gp2.g(3);
            int size = k81Var.size();
            i2 += gp2.h(size) + size + g + h;
        }
        eeeVar.d = i2;
        return i2;
    }

    @Override // bca
    public final void i(Object obj, uh0 uh0Var, bf4 bf4Var) {
        this.b.getClass();
        fee.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
