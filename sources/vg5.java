// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vg5 implements n84 {
    public final /* synthetic */ byte a;
    public final xoa b;
    public p84 c;
    public n84 d;
    public Pair e;
    public final n84 f;

    public vg5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new xoa(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new qx5() : null;
                break;
            default:
                this.b = new xoa(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new ug5();
                break;
        }
    }

    @Override // n84
    public final n84 a() {
        byte b = this.a;
        return this;
    }

    @Override // n84
    public final int b(o84 o84Var, w11 w11Var) {
        byte b = this.a;
        n84 n84Var = this.b;
        n84 n84Var2 = this.f;
        switch (b) {
            case 0:
                n84 n84Var3 = this.d;
                if (n84Var3 == null) {
                    n84 n84Var4 = (ug5) n84Var2;
                    yye.p(n84Var3 == null);
                    n84Var4.getClass();
                    if (n84Var4.c(o84Var)) {
                        n84Var = n84Var4;
                    }
                    this.d = n84Var;
                    ((lb3) o84Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        n84Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    n84 n84Var5 = this.d;
                    p84 p84Var = this.c;
                    p84Var.getClass();
                    n84Var5.f(p84Var);
                }
                break;
            default:
                n84 n84Var6 = this.d;
                if (n84Var6 == null) {
                    n84 n84Var7 = (qx5) n84Var2;
                    yye.p(n84Var6 == null);
                    n84Var7.getClass();
                    if (n84Var7.c(o84Var)) {
                        n84Var = n84Var7;
                    }
                    this.d = n84Var;
                    ((lb3) o84Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        n84Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    n84 n84Var8 = this.d;
                    p84 p84Var2 = this.c;
                    p84Var2.getClass();
                    n84Var8.f(p84Var2);
                }
                break;
        }
        return this.d.b(o84Var, w11Var);
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        byte b = this.a;
        n84 n84Var = this.f;
        switch (b) {
            case 0:
                if (((ug5) n84Var) != null && yqe.a((lb3) o84Var, true)) {
                    return true;
                }
                lb3 lb3Var = (lb3) o84Var;
                lb3Var.f = 0;
                return yqe.a(lb3Var, false);
            default:
                qx5 qx5Var = (qx5) n84Var;
                if (qx5Var != null && qx5Var.c(o84Var)) {
                    return true;
                }
                ((lb3) o84Var).f = 0;
                return this.b.c(o84Var);
        }
    }

    @Override // n84
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                n84 n84Var = this.d;
                if (n84Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    n84Var.d(j, j2);
                    break;
                }
            default:
                n84 n84Var2 = this.d;
                if (n84Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    n84Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // n84
    public final List e() {
        byte b = this.a;
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        byte b = this.a;
        xoa xoaVar = this.b;
        n84 n84Var = this.f;
        switch (b) {
            case 0:
                this.c = p84Var;
                if (((ug5) n84Var) == null) {
                    this.d = xoaVar;
                    xoaVar.f(p84Var);
                    break;
                }
                break;
            default:
                this.c = p84Var;
                if (((qx5) n84Var) == null) {
                    this.d = xoaVar;
                    xoaVar.f(p84Var);
                    break;
                }
                break;
        }
    }

    @Override // n84
    public final void release() {
        byte b = this.a;
        n84 n84Var = this.f;
        switch (b) {
            case 0:
                ug5 ug5Var = (ug5) n84Var;
                if (ug5Var != null) {
                    ug5Var.release();
                    break;
                }
                break;
            default:
                qx5 qx5Var = (qx5) n84Var;
                if (qx5Var != null) {
                    qx5Var.release();
                    break;
                }
                break;
        }
    }
}
