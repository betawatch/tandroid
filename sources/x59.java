// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x59 extends b2 implements ci1, bna {
    public final a41 e;

    public x59(k23 k23Var, a41 a41Var) {
        super(k23Var, true);
        this.e = a41Var;
    }

    @Override // b2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        q3f.a(this.d, th);
    }

    @Override // b2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(h73 h73Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        a41 a41Var = this.e;
        a41Var.getClass();
        long j = a41.s;
        do {
            unsafe = ez.a;
            if (unsafe.compareAndSwapObject(a41Var, a41.s, (Object) null, h73Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(a41Var, j) == null);
        while (true) {
            Object objectVolatile = ez.a.getObjectVolatile(a41Var, j);
            e36 e36Var = c41.q;
            if (objectVolatile != e36Var) {
                if (objectVolatile == c41.r) {
                    w5c.h("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    ff5.j(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            e36 e36Var2 = c41.r;
            do {
                unsafe2 = ez.a;
                if (unsafe2.compareAndSwapObject(a41Var, a41.s, e36Var, e36Var2)) {
                    h73Var.invoke(a41Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(a41Var, j) == e36Var);
        }
    }

    @Override // bna
    public final Object a(x13 x13Var, Object obj) {
        return this.e.a(x13Var, obj);
    }

    @Override // v86, h86
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new i86(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // bna
    public final Object d(Object obj) {
        return this.e.d(nuc.a);
    }

    @Override // v86
    public final void j(CancellationException cancellationException) {
        CancellationException M = v86.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
