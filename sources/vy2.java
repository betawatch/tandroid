// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vy2 extends oh0 {
    private final hz2 _context;
    private transient uy2 intercepted;

    public vy2(uy2 uy2Var) {
        this(uy2Var, uy2Var != null ? uy2Var.getContext() : null);
    }

    @Override // uy2
    public hz2 getContext() {
        hz2 hz2Var = this._context;
        hz2Var.getClass();
        return hz2Var;
    }

    public final uy2 intercepted() {
        uy2 uy2Var = this.intercepted;
        if (uy2Var != null) {
            return uy2Var;
        }
        kz2 kz2Var = (kz2) getContext().get(dm5.b);
        uy2 ns3Var = kz2Var != null ? new ns3(kz2Var, this) : this;
        this.intercepted = ns3Var;
        return ns3Var;
    }

    @Override // oh0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        uy2 uy2Var = this.intercepted;
        if (uy2Var != null && uy2Var != this) {
            fz2 fz2Var = getContext().get(dm5.b);
            fz2Var.getClass();
            ns3 ns3Var = (ns3) uy2Var;
            do {
                unsafe = ny.a;
                j = ns3.n;
            } while (unsafe.getObjectVolatile(ns3Var, j) == l1g.b);
            Object objectVolatile = unsafe.getObjectVolatile(ns3Var, j);
            lc1 lc1Var = objectVolatile instanceof lc1 ? (lc1) objectVolatile : null;
            if (lc1Var != null) {
                lc1Var.n();
            }
        }
        this.intercepted = tr2.b;
    }

    public vy2(uy2 uy2Var, hz2 hz2Var) {
        super(uy2Var);
        this._context = hz2Var;
    }
}
