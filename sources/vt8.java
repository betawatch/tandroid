// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vt8 extends b2 implements ag1, j8a {
    public final h21 e;

    public vt8(ux2 ux2Var, h21 h21Var) {
        super(ux2Var, true);
        this.e = h21Var;
    }

    @Override // b2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        wqh.a(this.d, th);
    }

    @Override // b2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(o23 o23Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        h21 h21Var = this.e;
        h21Var.getClass();
        long j = h21.s;
        do {
            unsafe = jy.a;
            if (unsafe.compareAndSwapObject(h21Var, h21.s, (Object) null, o23Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(h21Var, j) == null);
        while (true) {
            Object objectVolatile = jy.a.getObjectVolatile(h21Var, j);
            xt2 xt2Var = j21.q;
            if (objectVolatile != xt2Var) {
                if (objectVolatile == j21.r) {
                    une.b("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    c85.j(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            xt2 xt2Var2 = j21.r;
            do {
                unsafe2 = jy.a;
                if (unsafe2.compareAndSwapObject(h21Var, h21.s, xt2Var, xt2Var2)) {
                    o23Var.invoke(h21Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(h21Var, j) == xt2Var);
        }
    }

    @Override // j8a
    public final Object a(hx2 hx2Var, Object obj) {
        return this.e.a(hx2Var, obj);
    }

    @Override // lz5, xy5
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new yy5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // j8a
    public final Object d(Object obj) {
        return this.e.d(fgf.a);
    }

    @Override // lz5
    public final void j(CancellationException cancellationException) {
        CancellationException M = lz5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
