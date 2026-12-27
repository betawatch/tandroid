// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xr5 implements lf4 {
    public final /* synthetic */ byte a;
    public final r4b b;
    public nf4 c;
    public lf4 d;
    public Pair e;
    public final lf4 f;

    public xr5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new r4b(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new g96() : null;
                break;
            default:
                this.b = new r4b(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new wr5();
                break;
        }
    }

    @Override // lf4
    public final lf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        byte b = this.a;
        lf4 lf4Var = this.b;
        lf4 lf4Var2 = this.f;
        switch (b) {
            case 0:
                lf4 lf4Var3 = this.d;
                if (lf4Var3 == null) {
                    lf4 lf4Var4 = (wr5) lf4Var2;
                    v2h.q(lf4Var3 == null);
                    lf4Var4.getClass();
                    if (lf4Var4.c(mf4Var)) {
                        lf4Var = lf4Var4;
                    }
                    this.d = lf4Var;
                    ((og3) mf4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        lf4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    lf4 lf4Var5 = this.d;
                    nf4 nf4Var = this.c;
                    nf4Var.getClass();
                    lf4Var5.f(nf4Var);
                }
                break;
            default:
                lf4 lf4Var6 = this.d;
                if (lf4Var6 == null) {
                    lf4 lf4Var7 = (g96) lf4Var2;
                    v2h.q(lf4Var6 == null);
                    lf4Var7.getClass();
                    if (lf4Var7.c(mf4Var)) {
                        lf4Var = lf4Var7;
                    }
                    this.d = lf4Var;
                    ((og3) mf4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        lf4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    lf4 lf4Var8 = this.d;
                    nf4 nf4Var2 = this.c;
                    nf4Var2.getClass();
                    lf4Var8.f(nf4Var2);
                }
                break;
        }
        return this.d.b(mf4Var, p41Var);
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        byte b = this.a;
        lf4 lf4Var = this.f;
        switch (b) {
            case 0:
                if (((wr5) lf4Var) != null && xug.a((og3) mf4Var, true)) {
                    return true;
                }
                og3 og3Var = (og3) mf4Var;
                og3Var.f = 0;
                return xug.a(og3Var, false);
            default:
                g96 g96Var = (g96) lf4Var;
                if (g96Var != null && g96Var.c(mf4Var)) {
                    return true;
                }
                ((og3) mf4Var).f = 0;
                return this.b.c(mf4Var);
        }
    }

    @Override // lf4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                lf4 lf4Var = this.d;
                if (lf4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    lf4Var.d(j, j2);
                    break;
                }
            default:
                lf4 lf4Var2 = this.d;
                if (lf4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    lf4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // lf4
    public final List e() {
        byte b = this.a;
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        byte b = this.a;
        r4b r4bVar = this.b;
        lf4 lf4Var = this.f;
        switch (b) {
            case 0:
                this.c = nf4Var;
                if (((wr5) lf4Var) == null) {
                    this.d = r4bVar;
                    r4bVar.f(nf4Var);
                    break;
                }
                break;
            default:
                this.c = nf4Var;
                if (((g96) lf4Var) == null) {
                    this.d = r4bVar;
                    r4bVar.f(nf4Var);
                    break;
                }
                break;
        }
    }

    @Override // lf4
    public final void release() {
        byte b = this.a;
        lf4 lf4Var = this.f;
        switch (b) {
            case 0:
                wr5 wr5Var = (wr5) lf4Var;
                if (wr5Var != null) {
                    wr5Var.release();
                    break;
                }
                break;
            default:
                g96 g96Var = (g96) lf4Var;
                if (g96Var != null) {
                    g96Var.release();
                    break;
                }
                break;
        }
    }
}
