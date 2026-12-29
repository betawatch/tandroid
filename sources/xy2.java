// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class xy2 extends oh0 {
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
        mz2 mz2Var = (mz2) getContext().get(fm5.b);
        wy2 os3Var = mz2Var != null ? new os3(mz2Var, this) : this;
        this.intercepted = os3Var;
        return os3Var;
    }

    @Override // oh0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        wy2 wy2Var = this.intercepted;
        if (wy2Var != null && wy2Var != this) {
            hz2 hz2Var = getContext().get(fm5.b);
            hz2Var.getClass();
            os3 os3Var = (os3) wy2Var;
            do {
                unsafe = ny.a;
                j = os3.n;
            } while (unsafe.getObjectVolatile(os3Var, j) == k6f.b);
            Object objectVolatile = unsafe.getObjectVolatile(os3Var, j);
            mc1 mc1Var = objectVolatile instanceof mc1 ? (mc1) objectVolatile : null;
            if (mc1Var != null) {
                mc1Var.n();
            }
        }
        this.intercepted = ur2.b;
    }

    public xy2(wy2 wy2Var, jz2 jz2Var) {
        super(wy2Var);
        this._context = jz2Var;
    }
}
