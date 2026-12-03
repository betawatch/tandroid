// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class yy2 extends og0 {
    private final kz2 _context;
    private transient xy2 intercepted;

    public yy2(xy2 xy2Var) {
        this(xy2Var, xy2Var != null ? xy2Var.getContext() : null);
    }

    @Override // xy2
    public kz2 getContext() {
        kz2 kz2Var = this._context;
        kz2Var.getClass();
        return kz2Var;
    }

    public final xy2 intercepted() {
        xy2 xy2Var = this.intercepted;
        if (xy2Var != null) {
            return xy2Var;
        }
        nz2 nz2Var = (nz2) getContext().get(hl2.b);
        xy2 ar3Var = nz2Var != null ? new ar3(nz2Var, this) : this;
        this.intercepted = ar3Var;
        return ar3Var;
    }

    @Override // og0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        xy2 xy2Var = this.intercepted;
        if (xy2Var != null && xy2Var != this) {
            iz2 iz2Var = getContext().get(hl2.b);
            iz2Var.getClass();
            ar3 ar3Var = (ar3) xy2Var;
            do {
                unsafe = rx.a;
                j = ar3.n;
            } while (unsafe.getObjectVolatile(ar3Var, j) == rdc.b);
            Object objectVolatile = unsafe.getObjectVolatile(ar3Var, j);
            wb1 wb1Var = objectVolatile instanceof wb1 ? (wb1) objectVolatile : null;
            if (wb1Var != null) {
                wb1Var.n();
            }
        }
        this.intercepted = or2.b;
    }

    public yy2(xy2 xy2Var, kz2 kz2Var) {
        super(xy2Var);
        this._context = kz2Var;
    }
}
