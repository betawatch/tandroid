// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wm1 extends rha {
    public final a41 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public wm1(long j, wm1 wm1Var, a41 a41Var, int i) {
        super(j, wm1Var, i);
        this.g = a41Var;
        this.h = new AtomicReferenceArray(c41.b << 1);
    }

    @Override // rha
    public final int g() {
        return c41.b;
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
    @Override // rha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, k23 k23Var) {
        int i2 = c41.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof zbd;
            a41 a41Var = this.g;
            if (z2 || (l instanceof acd)) {
                if (k(i, l, z ? c41.j : c41.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        a41Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == c41.j || l == c41.k) {
                    break;
                }
                if (l != c41.g && l != c41.f) {
                    if (l == c41.i || l == c41.d || l == c41.l) {
                        return;
                    }
                    ff5.j(l, "unexpected state: ");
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
            a41 a41Var = this.g;
            a41Var.getClass();
            a41Var.F((this.d * c41.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, e36 e36Var) {
        this.h.set((i << 1) + 1, e36Var);
    }
}
