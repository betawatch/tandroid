// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class zw5 extends qf6 implements vp3, rq5 {
    public jx5 d;

    @Override // rq5
    public final op7 b() {
        return null;
    }

    @Override // vp3
    public final void dispose() {
        zw5 zw5Var;
        Unsafe unsafe;
        long j;
        jx5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof zw5) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = iy.a;
                    j = jx5.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, yng.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof rq5) || ((rq5) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof za9) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    qf6 qf6Var = (qf6) f;
                    Unsafe unsafe2 = iy.a;
                    long j3 = qf6.c;
                    za9 za9Var = (za9) unsafe2.getObjectVolatile(qf6Var, j3);
                    if (za9Var == null) {
                        za9Var = new za9(qf6Var);
                        unsafe2.putObjectVolatile(qf6Var, j3, za9Var);
                    }
                    za9 za9Var2 = za9Var;
                    while (true) {
                        Unsafe unsafe3 = iy.a;
                        long j4 = qf6.a;
                        zw5Var = this;
                        if (unsafe3.compareAndSwapObject(zw5Var, j4, f, za9Var2)) {
                            qf6Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(zw5Var, j4) != f) {
                            break;
                        } else {
                            this = zw5Var;
                        }
                    }
                    this = zw5Var;
                }
            }
        }
    }

    @Override // rq5
    public final boolean isActive() {
        return true;
    }

    public final jx5 j() {
        jx5 jx5Var = this.d;
        if (jx5Var != null) {
            return jx5Var;
        }
        mt5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // qf6
    public final String toString() {
        return getClass().getSimpleName() + '@' + s83.a(this) + "[job@" + s83.a(j()) + ']';
    }
}
