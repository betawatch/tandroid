// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class y16 extends rk6 implements es3, tv5 {
    public i26 d;

    @Override // tv5
    public final av7 b() {
        return null;
    }

    @Override // es3
    public final void dispose() {
        y16 y16Var;
        Unsafe unsafe;
        long j;
        i26 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof y16) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = cy.a;
                    j = i26.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, iqd.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof tv5) || ((tv5) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof hj9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    rk6 rk6Var = (rk6) f;
                    Unsafe unsafe2 = cy.a;
                    long j3 = rk6.c;
                    hj9 hj9Var = (hj9) unsafe2.getObjectVolatile(rk6Var, j3);
                    if (hj9Var == null) {
                        hj9Var = new hj9(rk6Var);
                        unsafe2.putObjectVolatile(rk6Var, j3, hj9Var);
                    }
                    hj9 hj9Var2 = hj9Var;
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        long j4 = rk6.a;
                        y16Var = this;
                        if (unsafe3.compareAndSwapObject(y16Var, j4, f, hj9Var2)) {
                            rk6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(y16Var, j4) != f) {
                            break;
                        } else {
                            this = y16Var;
                        }
                    }
                    this = y16Var;
                }
            }
        }
    }

    @Override // tv5
    public final boolean isActive() {
        return true;
    }

    public final i26 j() {
        i26 i26Var = this.d;
        if (i26Var != null) {
            return i26Var;
        }
        gy5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // rk6
    public final String toString() {
        return getClass().getSimpleName() + '@' + gc3.a(this) + "[job@" + gc3.a(j()) + ']';
    }
}
