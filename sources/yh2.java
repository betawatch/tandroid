// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class yh2 extends ky5 {
    public final jb1 e;

    public yh2(jb1 jb1Var) {
        this.e = jb1Var;
    }

    @Override // ky5
    public final boolean k() {
        return true;
    }

    @Override // ky5
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        uy5 j = j();
        jb1 jb1Var = this.e;
        Throwable p = jb1Var.p(j);
        if (jb1Var.w()) {
            eq3 eq3Var = (eq3) jb1Var.d;
            long j2 = eq3.n;
            loop0: while (true) {
                Object objectVolatile = dx.a.getObjectVolatile(eq3Var, j2);
                yd3 yd3Var = wcc.b;
                if (uu5.a(objectVolatile, yd3Var)) {
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(eq3Var, eq3.n, yd3Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(eq3Var, j2) == yd3Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = dx.a;
                        if (unsafe2.compareAndSwapObject(eq3Var, eq3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(eq3Var, j2) == objectVolatile);
                }
            }
        }
        jb1Var.m(p);
        if (jb1Var.w()) {
            return;
        }
        jb1Var.n();
    }
}
