// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class w13 extends ki0 {
    private final i23 _context;
    private transient v13 intercepted;

    public w13(v13 v13Var) {
        this(v13Var, v13Var != null ? v13Var.getContext() : null);
    }

    @Override // v13
    public i23 getContext() {
        i23 i23Var = this._context;
        i23Var.getClass();
        return i23Var;
    }

    public final v13 intercepted() {
        v13 v13Var = this.intercepted;
        if (v13Var != null) {
            return v13Var;
        }
        l23 l23Var = (l23) getContext().get(xr5.a);
        v13 sv3Var = l23Var != null ? new sv3(l23Var, this) : this;
        this.intercepted = sv3Var;
        return sv3Var;
    }

    @Override // ki0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        v13 v13Var = this.intercepted;
        if (v13Var != null && v13Var != this) {
            g23 g23Var = getContext().get(xr5.a);
            g23Var.getClass();
            sv3 sv3Var = (sv3) v13Var;
            do {
                unsafe = ez.a;
                j = sv3.n;
            } while (unsafe.getObjectVolatile(sv3Var, j) == nrc.b);
            Object objectVolatile = unsafe.getObjectVolatile(sv3Var, j);
            xd1 xd1Var = objectVolatile instanceof xd1 ? (xd1) objectVolatile : null;
            if (xd1Var != null) {
                xd1Var.n();
            }
        }
        this.intercepted = ou2.b;
    }

    public w13(v13 v13Var, i23 i23Var) {
        super(v13Var);
        this._context = i23Var;
    }
}
