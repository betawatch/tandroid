// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wb4 implements Runnable, Comparable, tv3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public wb4(long j) {
        this.a = j;
    }

    public final qtd b() {
        Object obj = this._heap;
        if (obj instanceof qtd) {
            return (qtd) obj;
        }
        return null;
    }

    public final int c(long j, xb4 xb4Var, yb4 yb4Var) {
        synchronized (this) {
            if (this._heap == tjf.a) {
                return 2;
            }
            synchronized (xb4Var) {
                wb4[] wb4VarArr = xb4Var.a;
                wb4 wb4Var = wb4VarArr != null ? wb4VarArr[0] : null;
                int i = yb4.s;
                if (cz.a.getIntVolatile(yb4Var, yb4.n) != 0) {
                    return 1;
                }
                if (wb4Var == null) {
                    xb4Var.c = j;
                } else {
                    long j2 = wb4Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = xb4Var.c;
                    if (j - j3 > 0) {
                        xb4Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                xb4Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((wb4) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(xb4 xb4Var) {
        if (this._heap != tjf.a) {
            this._heap = xb4Var;
        } else {
            no6.j("Failed requirement.");
        }
    }

    @Override // tv3
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            cy2 cy2Var = tjf.a;
            if (obj == cy2Var) {
                return;
            }
            xb4 xb4Var = obj instanceof xb4 ? (xb4) obj : null;
            if (xb4Var != null) {
                xb4Var.c(this);
            }
            this._heap = cy2Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
