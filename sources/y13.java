// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class y13 extends ki0 {
    private final k23 _context;
    private transient x13 intercepted;

    public y13(x13 x13Var) {
        this(x13Var, x13Var != null ? x13Var.getContext() : null);
    }

    @Override // x13
    public k23 getContext() {
        k23 k23Var = this._context;
        k23Var.getClass();
        return k23Var;
    }

    public final x13 intercepted() {
        x13 x13Var = this.intercepted;
        if (x13Var != null) {
            return x13Var;
        }
        n23 n23Var = (n23) getContext().get(bs5.a);
        x13 uv3Var = n23Var != null ? new uv3(n23Var, this) : this;
        this.intercepted = uv3Var;
        return uv3Var;
    }

    @Override // ki0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        x13 x13Var = this.intercepted;
        if (x13Var != null && x13Var != this) {
            i23 i23Var = getContext().get(bs5.a);
            i23Var.getClass();
            uv3 uv3Var = (uv3) x13Var;
            do {
                unsafe = ez.a;
                j = uv3.n;
            } while (unsafe.getObjectVolatile(uv3Var, j) == we8.b);
            Object objectVolatile = unsafe.getObjectVolatile(uv3Var, j);
            zd1 zd1Var = objectVolatile instanceof zd1 ? (zd1) objectVolatile : null;
            if (zd1Var != null) {
                zd1Var.n();
            }
        }
        this.intercepted = qu2.b;
    }

    public y13(x13 x13Var, k23 k23Var) {
        super(x13Var);
        this._context = k23Var;
    }
}
