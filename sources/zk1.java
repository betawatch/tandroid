// default package

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zk1 extends daa {
    public final f21 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public zk1(long j, zk1 zk1Var, f21 f21Var, int i) {
        super(j, zk1Var, i);
        this.g = f21Var;
        this.h = new AtomicReferenceArray(h21.b << 1);
    }

    @Override // daa
    public final int g() {
        return h21.b;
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
    @Override // daa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, a03 a03Var) {
        int i2 = h21.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof l2d;
            f21 f21Var = this.g;
            if (z2 || (l instanceof m2d)) {
                if (k(i, l, z ? h21.j : h21.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        f21Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == h21.j || l == h21.k) {
                    break;
                }
                if (l != h21.g && l != h21.f) {
                    if (l == h21.i || l == h21.d || l == h21.l) {
                        return;
                    }
                    ad5.i(l, "unexpected state: ");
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
            f21 f21Var = this.g;
            f21Var.getClass();
            f21Var.F((this.d * h21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, kf3 kf3Var) {
        this.h.set((i << 1) + 1, kf3Var);
    }
}
