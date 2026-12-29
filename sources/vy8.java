// default package

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vy8 extends b2 implements pg1, lea {
    public final t21 e;

    public vy8(jz2 jz2Var, t21 t21Var) {
        super(jz2Var, true);
        this.e = t21Var;
    }

    @Override // b2
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        iih.a(this.d, th);
    }

    @Override // b2
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    public final void S(c43 c43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        t21 t21Var = this.e;
        t21Var.getClass();
        long j = t21.s;
        do {
            unsafe = ny.a;
            if (unsafe.compareAndSwapObject(t21Var, t21.s, (Object) null, c43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(t21Var, j) == null);
        while (true) {
            Object objectVolatile = ny.a.getObjectVolatile(t21Var, j);
            mv2 mv2Var = v21.q;
            if (objectVolatile != mv2Var) {
                if (objectVolatile == v21.r) {
                    rfe.b("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    wa5.j(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
            mv2 mv2Var2 = v21.r;
            do {
                unsafe2 = ny.a;
                if (unsafe2.compareAndSwapObject(t21Var, t21.s, mv2Var, mv2Var2)) {
                    c43Var.invoke(t21Var.k());
                    return;
                }
            } while (unsafe2.getObjectVolatile(t21Var, j) == mv2Var);
        }
    }

    @Override // lea
    public final Object a(wy2 wy2Var, Object obj) {
        return this.e.a(wy2Var, obj);
    }

    @Override // w26, i26
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new j26(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // lea
    public final Object d(Object obj) {
        return this.e.d(a8f.a);
    }

    @Override // w26
    public final void j(CancellationException cancellationException) {
        CancellationException M = w26.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
