// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class wz2 extends d2 implements rz2 {
    public static final vz2 b = new vz2(pl2.b, new uz2((byte) 0));

    public wz2() {
        super(pl2.b);
    }

    public void c(tz2 tz2Var, Runnable runnable) {
        ae3.d.c(tz2Var, runnable);
    }

    public boolean d(tz2 tz2Var) {
        return !(this instanceof ghc);
    }

    public wz2 e(int i) {
        v1f.a(i);
        return new ga6(this, i);
    }

    @Override // d2, tz2
    public final rz2 get(sz2 sz2Var) {
        rz2 rz2Var;
        sz2Var.getClass();
        if (!(sz2Var instanceof vz2)) {
            if (pl2.b == sz2Var) {
                return this;
            }
            return null;
        }
        vz2 vz2Var = (vz2) sz2Var;
        sz2 sz2Var2 = this.a;
        if ((sz2Var2 == vz2Var || vz2Var.b == sz2Var2) && (rz2Var = (rz2) vz2Var.a.invoke(this)) != null) {
            return rz2Var;
        }
        return null;
    }

    @Override // d2, tz2
    public final tz2 minusKey(sz2 sz2Var) {
        sz2Var.getClass();
        if (sz2Var instanceof vz2) {
            vz2 vz2Var = (vz2) sz2Var;
            sz2 sz2Var2 = this.a;
            if (sz2Var2 != vz2Var && vz2Var.b != sz2Var2) {
                return this;
            }
            if (((rz2) vz2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (pl2.b != sz2Var) {
            return this;
        }
        return g54.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + ub3.a(this);
    }
}
