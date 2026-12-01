// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xi5 implements l94 {
    public final /* synthetic */ byte a;
    public final kra b;
    public n94 c;
    public l94 d;
    public Pair e;
    public final l94 f;

    public xi5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new kra(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new rz5() : null;
                break;
            default:
                this.b = new kra(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new wi5();
                break;
        }
    }

    @Override // l94
    public final l94 a() {
        byte b = this.a;
        return this;
    }

    @Override // l94
    public final int b(m94 m94Var, h21 h21Var) {
        byte b = this.a;
        l94 l94Var = this.b;
        l94 l94Var2 = this.f;
        switch (b) {
            case 0:
                l94 l94Var3 = this.d;
                if (l94Var3 == null) {
                    l94 l94Var4 = (wi5) l94Var2;
                    x1f.p(l94Var3 == null);
                    l94Var4.getClass();
                    if (l94Var4.c(m94Var)) {
                        l94Var = l94Var4;
                    }
                    this.d = l94Var;
                    ((ic3) m94Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        l94Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    l94 l94Var5 = this.d;
                    n94 n94Var = this.c;
                    n94Var.getClass();
                    l94Var5.f(n94Var);
                }
                break;
            default:
                l94 l94Var6 = this.d;
                if (l94Var6 == null) {
                    l94 l94Var7 = (rz5) l94Var2;
                    x1f.p(l94Var6 == null);
                    l94Var7.getClass();
                    if (l94Var7.c(m94Var)) {
                        l94Var = l94Var7;
                    }
                    this.d = l94Var;
                    ((ic3) m94Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        l94Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    l94 l94Var8 = this.d;
                    n94 n94Var2 = this.c;
                    n94Var2.getClass();
                    l94Var8.f(n94Var2);
                }
                break;
        }
        return this.d.b(m94Var, h21Var);
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        byte b = this.a;
        l94 l94Var = this.f;
        switch (b) {
            case 0:
                if (((wi5) l94Var) != null && bue.a((ic3) m94Var, true)) {
                    return true;
                }
                ic3 ic3Var = (ic3) m94Var;
                ic3Var.f = 0;
                return bue.a(ic3Var, false);
            default:
                rz5 rz5Var = (rz5) l94Var;
                if (rz5Var != null && rz5Var.c(m94Var)) {
                    return true;
                }
                ((ic3) m94Var).f = 0;
                return this.b.c(m94Var);
        }
    }

    @Override // l94
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                l94 l94Var = this.d;
                if (l94Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    l94Var.d(j, j2);
                    break;
                }
            default:
                l94 l94Var2 = this.d;
                if (l94Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    l94Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // l94
    public final List e() {
        byte b = this.a;
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        byte b = this.a;
        kra kraVar = this.b;
        l94 l94Var = this.f;
        switch (b) {
            case 0:
                this.c = n94Var;
                if (((wi5) l94Var) == null) {
                    this.d = kraVar;
                    kraVar.f(n94Var);
                    break;
                }
                break;
            default:
                this.c = n94Var;
                if (((rz5) l94Var) == null) {
                    this.d = kraVar;
                    kraVar.f(n94Var);
                    break;
                }
                break;
        }
    }

    @Override // l94
    public final void release() {
        byte b = this.a;
        l94 l94Var = this.f;
        switch (b) {
            case 0:
                wi5 wi5Var = (wi5) l94Var;
                if (wi5Var != null) {
                    wi5Var.release();
                    break;
                }
                break;
            default:
                rz5 rz5Var = (rz5) l94Var;
                if (rz5Var != null) {
                    rz5Var.release();
                    break;
                }
                break;
        }
    }
}
