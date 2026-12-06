// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xk1 extends k6a {
    public final d21 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public xk1(long j, xk1 xk1Var, d21 d21Var, int i) {
        super(j, xk1Var, i);
        this.g = d21Var;
        this.h = new AtomicReferenceArray(f21.b << 1);
    }

    @Override // k6a
    public final int g() {
        return f21.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0042, code lost:
    
        n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0045, code lost:
    
        if (r0 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0047, code lost:
    
        r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // k6a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, oz2 oz2Var) {
        int i2 = f21.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof nwc;
            d21 d21Var = this.g;
            if (z2 || (l instanceof owc)) {
                if (k(i, l, z ? f21.j : f21.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        d21Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == f21.j || l == f21.k) {
                    break;
                }
                if (l != f21.g && l != f21.f) {
                    if (l == f21.i || l == f21.d || l == f21.l) {
                        return;
                    }
                    ka5.i(l, "unexpected state: ");
                    return;
                }
            }
        }
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i << 1) + 1;
        do {
            atomicReferenceArray = this.h;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.h.get((i << 1) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            d21 d21Var = this.g;
            d21Var.getClass();
            d21Var.F((this.d * f21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, xu5 xu5Var) {
        this.h.set((i << 1) + 1, xu5Var);
    }
}
