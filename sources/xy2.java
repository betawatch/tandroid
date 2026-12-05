// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class xy2 extends og0 {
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
        wy2 ar3Var = mz2Var != null ? new ar3(mz2Var, this) : this;
        this.intercepted = ar3Var;
        return ar3Var;
    }

    @Override // og0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        wy2 wy2Var = this.intercepted;
        if (wy2Var != null && wy2Var != this) {
            hz2 hz2Var = getContext().get(gl2.b);
            hz2Var.getClass();
            ar3 ar3Var = (ar3) wy2Var;
            do {
                unsafe = rx.a;
                j = ar3.n;
            } while (unsafe.getObjectVolatile(ar3Var, j) == gfc.b);
            Object objectVolatile = unsafe.getObjectVolatile(ar3Var, j);
            wb1 wb1Var = objectVolatile instanceof wb1 ? (wb1) objectVolatile : null;
            if (wb1Var != null) {
                wb1Var.n();
            }
        }
        this.intercepted = or2.b;
    }

    public xy2(wy2 wy2Var, jz2 jz2Var) {
        super(wy2Var);
        this._context = jz2Var;
    }
}
