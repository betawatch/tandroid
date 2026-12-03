// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class va7 implements pz9 {
    public final tx4 a;
    public final tfc b;
    public final y94 c;

    public va7(tfc tfcVar, y94 y94Var, tx4 tx4Var) {
        this.b = tfcVar;
        y94Var.getClass();
        this.c = y94Var;
        this.a = tx4Var;
    }

    @Override // pz9
    public final tx4 a() {
        tx4 tx4Var = this.a;
        return op8.A(tx4Var) ? tx4Var.i() : ((rx4) tx4Var.c(5)).b();
    }

    @Override // pz9
    public final void b(Object obj, Object obj2) {
        sz9.k(this.b, obj, obj2);
    }

    @Override // pz9
    public final void c(Object obj) {
        this.b.getClass();
        sfc sfcVar = ((tx4) obj).unknownFields;
        if (sfcVar.e) {
            sfcVar.e = false;
        }
        this.c.getClass();
        zt2.u(obj);
        throw null;
    }

    @Override // pz9
    public final boolean d(Object obj) {
        this.c.getClass();
        zt2.u(obj);
        throw null;
    }

    @Override // pz9
    public final boolean e(tx4 tx4Var, tx4 tx4Var2) {
        this.b.getClass();
        return tx4Var.unknownFields.equals(tx4Var2.unknownFields);
    }

    @Override // pz9
    public final int f(tx4 tx4Var) {
        this.b.getClass();
        return tx4Var.unknownFields.hashCode();
    }

    @Override // pz9
    public final int g(tx4 tx4Var) {
        this.b.getClass();
        sfc sfcVar = tx4Var.unknownFields;
        int i = sfcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < sfcVar.a; i3++) {
            int i4 = sfcVar.b[i3] >>> 3;
            m61 m61Var = (m61) sfcVar.c[i3];
            int h = pm2.h(i4) + pm2.g(2) + (pm2.g(1) << 1);
            int g = pm2.g(3);
            int size = m61Var.size();
            i2 += pm2.h(size) + size + g + h;
        }
        sfcVar.d = i2;
        return i2;
    }

    @Override // pz9
    public final void h(Object obj, ag0 ag0Var, x94 x94Var) {
        this.b.getClass();
        tfc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // pz9
    public final void i(Object obj, vu2 vu2Var) {
        this.c.getClass();
        zt2.u(obj);
        throw null;
    }
}
