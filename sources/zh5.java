// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zh5 implements p84 {
    public final /* synthetic */ byte a;
    public final eqa b;
    public r84 c;
    public p84 d;
    public Pair e;
    public final p84 f;

    public zh5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new eqa(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new ty5() : null;
                break;
            default:
                this.b = new eqa(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new yh5();
                break;
        }
    }

    @Override // p84
    public final p84 a() {
        byte b = this.a;
        return this;
    }

    @Override // p84
    public final int b(q84 q84Var, w11 w11Var) {
        byte b = this.a;
        p84 p84Var = this.b;
        p84 p84Var2 = this.f;
        switch (b) {
            case 0:
                p84 p84Var3 = this.d;
                if (p84Var3 == null) {
                    p84 p84Var4 = (yh5) p84Var2;
                    u0f.p(p84Var3 == null);
                    p84Var4.getClass();
                    if (p84Var4.c(q84Var)) {
                        p84Var = p84Var4;
                    }
                    this.d = p84Var;
                    ((ob3) q84Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        p84Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    p84 p84Var5 = this.d;
                    r84 r84Var = this.c;
                    r84Var.getClass();
                    p84Var5.f(r84Var);
                }
                break;
            default:
                p84 p84Var6 = this.d;
                if (p84Var6 == null) {
                    p84 p84Var7 = (ty5) p84Var2;
                    u0f.p(p84Var6 == null);
                    p84Var7.getClass();
                    if (p84Var7.c(q84Var)) {
                        p84Var = p84Var7;
                    }
                    this.d = p84Var;
                    ((ob3) q84Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        p84Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    p84 p84Var8 = this.d;
                    r84 r84Var2 = this.c;
                    r84Var2.getClass();
                    p84Var8.f(r84Var2);
                }
                break;
        }
        return this.d.b(q84Var, w11Var);
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        byte b = this.a;
        p84 p84Var = this.f;
        switch (b) {
            case 0:
                if (((yh5) p84Var) != null && yse.a((ob3) q84Var, true)) {
                    return true;
                }
                ob3 ob3Var = (ob3) q84Var;
                ob3Var.f = 0;
                return yse.a(ob3Var, false);
            default:
                ty5 ty5Var = (ty5) p84Var;
                if (ty5Var != null && ty5Var.c(q84Var)) {
                    return true;
                }
                ((ob3) q84Var).f = 0;
                return this.b.c(q84Var);
        }
    }

    @Override // p84
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                p84 p84Var = this.d;
                if (p84Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    p84Var.d(j, j2);
                    break;
                }
            default:
                p84 p84Var2 = this.d;
                if (p84Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    p84Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // p84
    public final List e() {
        byte b = this.a;
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        byte b = this.a;
        eqa eqaVar = this.b;
        p84 p84Var = this.f;
        switch (b) {
            case 0:
                this.c = r84Var;
                if (((yh5) p84Var) == null) {
                    this.d = eqaVar;
                    eqaVar.f(r84Var);
                    break;
                }
                break;
            default:
                this.c = r84Var;
                if (((ty5) p84Var) == null) {
                    this.d = eqaVar;
                    eqaVar.f(r84Var);
                    break;
                }
                break;
        }
    }

    @Override // p84
    public final void release() {
        byte b = this.a;
        p84 p84Var = this.f;
        switch (b) {
            case 0:
                yh5 yh5Var = (yh5) p84Var;
                if (yh5Var != null) {
                    yh5Var.release();
                    break;
                }
                break;
            default:
                ty5 ty5Var = (ty5) p84Var;
                if (ty5Var != null) {
                    ty5Var.release();
                    break;
                }
                break;
        }
    }
}
