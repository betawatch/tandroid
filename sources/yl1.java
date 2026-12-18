// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yl1 extends bga {
    public final a31 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public yl1(long j, yl1 yl1Var, a31 a31Var, int i) {
        super(j, yl1Var, i);
        this.g = a31Var;
        this.h = new AtomicReferenceArray(c31.b << 1);
    }

    @Override // bga
    public final int g() {
        return c31.b;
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
    @Override // bga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, i13 i13Var) {
        int i2 = c31.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof n9d;
            a31 a31Var = this.g;
            if (z2 || (l instanceof o9d)) {
                if (k(i, l, z ? c31.j : c31.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        a31Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == c31.j || l == c31.k) {
                    break;
                }
                if (l != c31.g && l != c31.f) {
                    if (l == c31.i || l == c31.d || l == c31.l) {
                        return;
                    }
                    wd5.j(l, "unexpected state: ");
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
            a31 a31Var = this.g;
            a31Var.getClass();
            a31Var.F((this.d * c31.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, cv3 cv3Var) {
        this.h.set((i << 1) + 1, cv3Var);
    }
}
