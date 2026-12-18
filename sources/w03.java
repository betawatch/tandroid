// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class w03 extends jh0 {
    private final i13 _context;
    private transient v03 intercepted;

    public w03(v03 v03Var) {
        this(v03Var, v03Var != null ? v03Var.getContext() : null);
    }

    @Override // v03
    public i13 getContext() {
        i13 i13Var = this._context;
        i13Var.getClass();
        return i13Var;
    }

    public final v03 intercepted() {
        v03 v03Var = this.intercepted;
        if (v03Var != null) {
            return v03Var;
        }
        l13 l13Var = (l13) getContext().get(uq5.a);
        v03 nu3Var = l13Var != null ? new nu3(l13Var, this) : this;
        this.intercepted = nu3Var;
        return nu3Var;
    }

    @Override // jh0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        v03 v03Var = this.intercepted;
        if (v03Var != null && v03Var != this) {
            g13 g13Var = getContext().get(uq5.a);
            g13Var.getClass();
            nu3 nu3Var = (nu3) v03Var;
            do {
                unsafe = ey.a;
                j = nu3.n;
            } while (unsafe.getObjectVolatile(nu3Var, j) == hd8.b);
            Object objectVolatile = unsafe.getObjectVolatile(nu3Var, j);
            ad1 ad1Var = objectVolatile instanceof ad1 ? (ad1) objectVolatile : null;
            if (ad1Var != null) {
                ad1Var.n();
            }
        }
        this.intercepted = nt2.b;
    }

    public w03(v03 v03Var, i13 i13Var) {
        super(v03Var);
        this._context = i13Var;
    }
}
