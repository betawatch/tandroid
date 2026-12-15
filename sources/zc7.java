// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zc7 implements z2a {
    public final xy4 a;
    public final sjc b;
    public final sa4 c;

    public zc7(sjc sjcVar, sa4 sa4Var, xy4 xy4Var) {
        this.b = sjcVar;
        sa4Var.getClass();
        this.c = sa4Var;
        this.a = xy4Var;
    }

    @Override // z2a
    public final xy4 a() {
        xy4 xy4Var = this.a;
        return zs8.B(xy4Var) ? xy4Var.i() : ((vy4) xy4Var.c(5)).b();
    }

    @Override // z2a
    public final void b(Object obj, Object obj2) {
        c3a.k(this.b, obj, obj2);
    }

    @Override // z2a
    public final void c(Object obj) {
        this.b.getClass();
        rjc rjcVar = ((xy4) obj).unknownFields;
        if (rjcVar.e) {
            rjcVar.e = false;
        }
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // z2a
    public final boolean d(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // z2a
    public final boolean e(xy4 xy4Var, xy4 xy4Var2) {
        this.b.getClass();
        return xy4Var.unknownFields.equals(xy4Var2.unknownFields);
    }

    @Override // z2a
    public final int f(xy4 xy4Var) {
        this.b.getClass();
        return xy4Var.unknownFields.hashCode();
    }

    @Override // z2a
    public final int g(xy4 xy4Var) {
        this.b.getClass();
        rjc rjcVar = xy4Var.unknownFields;
        int i = rjcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < rjcVar.a; i3++) {
            int i4 = rjcVar.b[i3] >>> 3;
            z61 z61Var = (z61) rjcVar.c[i3];
            int h = jn2.h(i4) + jn2.g(2) + (jn2.g(1) << 1);
            int g = jn2.g(3);
            int size = z61Var.size();
            i2 += jn2.h(size) + size + g + h;
        }
        rjcVar.d = i2;
        return i2;
    }

    @Override // z2a
    public final void h(Object obj, lg0 lg0Var, ra4 ra4Var) {
        this.b.getClass();
        sjc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // z2a
    public final void i(Object obj, ui9 ui9Var) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
