// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class xy2 extends ng0 {
    private final jz2 _context;
    private transient wy2 intercepted;

    public xy2(wy2 wy2Var) {
        this(wy2Var, wy2Var != null ? wy2Var.getContext() : null);
    }

    @Override // wy2
    public jz2 getContext() {
        jz2 jz2Var = this._context;
        jz2Var.getClass();
        return jz2Var;
    }

    public final wy2 intercepted() {
        wy2 wy2Var = this.intercepted;
        if (wy2Var != null) {
            return wy2Var;
        }
        mz2 mz2Var = (mz2) getContext().get(gl2.b);
        wy2 zq3Var = mz2Var != null ? new zq3(mz2Var, this) : this;
        this.intercepted = zq3Var;
        return zq3Var;
    }

    @Override // ng0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        wy2 wy2Var = this.intercepted;
        if (wy2Var != null && wy2Var != this) {
            hz2 hz2Var = getContext().get(gl2.b);
            hz2Var.getClass();
            zq3 zq3Var = (zq3) wy2Var;
            do {
                unsafe = qx.a;
                j = zq3.n;
            } while (unsafe.getObjectVolatile(zq3Var, j) == rdc.b);
            Object objectVolatile = unsafe.getObjectVolatile(zq3Var, j);
            vb1 vb1Var = objectVolatile instanceof vb1 ? (vb1) objectVolatile : null;
            if (vb1Var != null) {
                vb1Var.n();
            }
        }
        this.intercepted = nr2.b;
    }

    public xy2(wy2 wy2Var, jz2 jz2Var) {
        super(wy2Var);
        this._context = jz2Var;
    }
}
