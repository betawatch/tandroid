// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class x06 extends qj6 implements nr3, tu5 {
    public h16 d;

    @Override // tu5
    public final yt7 b() {
        return null;
    }

    @Override // nr3
    public final void dispose() {
        x06 x06Var;
        Unsafe unsafe;
        long j;
        h16 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof x06) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = ay.a;
                    j = h16.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, cod.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof tu5) || ((tu5) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof zh9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    qj6 qj6Var = (qj6) f;
                    Unsafe unsafe2 = ay.a;
                    long j3 = qj6.c;
                    zh9 zh9Var = (zh9) unsafe2.getObjectVolatile(qj6Var, j3);
                    if (zh9Var == null) {
                        zh9Var = new zh9(qj6Var);
                        unsafe2.putObjectVolatile(qj6Var, j3, zh9Var);
                    }
                    zh9 zh9Var2 = zh9Var;
                    while (true) {
                        Unsafe unsafe3 = ay.a;
                        long j4 = qj6.a;
                        x06Var = this;
                        if (unsafe3.compareAndSwapObject(x06Var, j4, f, zh9Var2)) {
                            qj6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(x06Var, j4) != f) {
                            break;
                        } else {
                            this = x06Var;
                        }
                    }
                    this = x06Var;
                }
            }
        }
    }

    @Override // tu5
    public final boolean isActive() {
        return true;
    }

    public final h16 j() {
        h16 h16Var = this.d;
        if (h16Var != null) {
            return h16Var;
        }
        fx5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // qj6
    public final String toString() {
        return getClass().getSimpleName() + '@' + sb3.a(this) + "[job@" + sb3.a(j()) + ']';
    }
}
