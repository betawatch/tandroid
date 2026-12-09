// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yo2 implements tz2, Serializable {
    public final tz2 a;
    public final rz2 b;

    public yo2(rz2 rz2Var, tz2 tz2Var) {
        tz2Var.getClass();
        this.a = tz2Var;
        this.b = rz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof yo2) {
            yo2 yo2Var = (yo2) obj;
            int i = 2;
            yo2 yo2Var2 = yo2Var;
            int i2 = 2;
            while (true) {
                tz2 tz2Var = yo2Var2.a;
                yo2Var2 = tz2Var instanceof yo2 ? (yo2) tz2Var : null;
                if (yo2Var2 == null) {
                    break;
                }
                i2++;
            }
            yo2 yo2Var3 = this;
            while (true) {
                tz2 tz2Var2 = yo2Var3.a;
                yo2Var3 = tz2Var2 instanceof yo2 ? (yo2) tz2Var2 : null;
                if (yo2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    rz2 rz2Var = this.b;
                    if (!hx5.a(yo2Var.get(rz2Var.getKey()), rz2Var)) {
                        z = false;
                        break;
                    }
                    tz2 tz2Var3 = this.a;
                    if (!(tz2Var3 instanceof yo2)) {
                        tz2Var3.getClass();
                        rz2 rz2Var2 = (rz2) tz2Var3;
                        z = hx5.a(yo2Var.get(rz2Var2.getKey()), rz2Var2);
                        break;
                    }
                    this = (yo2) tz2Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // tz2
    public final Object fold(Object obj, tv4 tv4Var) {
        return tv4Var.invoke(this.a.fold(obj, tv4Var), this.b);
    }

    @Override // tz2
    public final rz2 get(sz2 sz2Var) {
        sz2Var.getClass();
        while (true) {
            rz2 rz2Var = this.b.get(sz2Var);
            if (rz2Var != null) {
                return rz2Var;
            }
            tz2 tz2Var = this.a;
            if (!(tz2Var instanceof yo2)) {
                return tz2Var.get(sz2Var);
            }
            this = (yo2) tz2Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // tz2
    public final tz2 minusKey(sz2 sz2Var) {
        sz2Var.getClass();
        rz2 rz2Var = this.b;
        rz2 rz2Var2 = rz2Var.get(sz2Var);
        tz2 tz2Var = this.a;
        if (rz2Var2 != null) {
            return tz2Var;
        }
        tz2 minusKey = tz2Var.minusKey(sz2Var);
        return minusKey == tz2Var ? this : minusKey == g54.a ? rz2Var : new yo2(rz2Var, minusKey);
    }

    @Override // tz2
    public final tz2 plus(tz2 tz2Var) {
        tz2Var.getClass();
        return tz2Var == g54.a ? this : (tz2) tz2Var.fold(this, new xo2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new xo2((byte) 0))) + ']';
    }
}
