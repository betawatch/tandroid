// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class vz5 extends mi6 implements lr3, qt5 {
    public f06 d;

    @Override // qt5
    public final ft7 b() {
        return null;
    }

    @Override // lr3
    public final void dispose() {
        vz5 vz5Var;
        Unsafe unsafe;
        long j;
        f06 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof vz5) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = wx.a;
                    j = f06.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, qnd.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof qt5) || ((qt5) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof fh9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    mi6 mi6Var = (mi6) f;
                    Unsafe unsafe2 = wx.a;
                    long j3 = mi6.c;
                    fh9 fh9Var = (fh9) unsafe2.getObjectVolatile(mi6Var, j3);
                    if (fh9Var == null) {
                        fh9Var = new fh9(mi6Var);
                        unsafe2.putObjectVolatile(mi6Var, j3, fh9Var);
                    }
                    fh9 fh9Var2 = fh9Var;
                    while (true) {
                        Unsafe unsafe3 = wx.a;
                        long j4 = mi6.a;
                        vz5Var = this;
                        if (unsafe3.compareAndSwapObject(vz5Var, j4, f, fh9Var2)) {
                            mi6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(vz5Var, j4) != f) {
                            break;
                        } else {
                            this = vz5Var;
                        }
                    }
                    this = vz5Var;
                }
            }
        }
    }

    @Override // qt5
    public final boolean isActive() {
        return true;
    }

    public final f06 j() {
        f06 f06Var = this.d;
        if (f06Var != null) {
            return f06Var;
        }
        dw5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // mi6
    public final String toString() {
        return getClass().getSimpleName() + '@' + pb3.a(this) + "[job@" + pb3.a(j()) + ']';
    }
}
