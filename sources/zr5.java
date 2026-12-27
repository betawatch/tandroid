// default package

import android.util.Pair;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zr5 implements mf4 {
    public final /* synthetic */ byte a;
    public final q5b b;
    public of4 c;
    public mf4 d;
    public Pair e;
    public final mf4 f;

    public zr5(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new q5b(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new i96() : null;
                break;
            default:
                this.b = new q5b(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new yr5();
                break;
        }
    }

    @Override // mf4
    public final mf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // mf4
    public final int b(nf4 nf4Var, q41 q41Var) {
        byte b = this.a;
        mf4 mf4Var = this.b;
        mf4 mf4Var2 = this.f;
        switch (b) {
            case 0:
                mf4 mf4Var3 = this.d;
                if (mf4Var3 == null) {
                    mf4 mf4Var4 = (yr5) mf4Var2;
                    i4h.q(mf4Var3 == null);
                    mf4Var4.getClass();
                    if (mf4Var4.c(nf4Var)) {
                        mf4Var = mf4Var4;
                    }
                    this.d = mf4Var;
                    ((pg3) nf4Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        mf4Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    mf4 mf4Var5 = this.d;
                    of4 of4Var = this.c;
                    of4Var.getClass();
                    mf4Var5.f(of4Var);
                }
                break;
            default:
                mf4 mf4Var6 = this.d;
                if (mf4Var6 == null) {
                    mf4 mf4Var7 = (i96) mf4Var2;
                    i4h.q(mf4Var6 == null);
                    mf4Var7.getClass();
                    if (mf4Var7.c(nf4Var)) {
                        mf4Var = mf4Var7;
                    }
                    this.d = mf4Var;
                    ((pg3) nf4Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        mf4Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    mf4 mf4Var8 = this.d;
                    of4 of4Var2 = this.c;
                    of4Var2.getClass();
                    mf4Var8.f(of4Var2);
                }
                break;
        }
        return this.d.b(nf4Var, q41Var);
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        byte b = this.a;
        mf4 mf4Var = this.f;
        switch (b) {
            case 0:
                if (((yr5) mf4Var) != null && hwg.a((pg3) nf4Var, true)) {
                    return true;
                }
                pg3 pg3Var = (pg3) nf4Var;
                pg3Var.f = 0;
                return hwg.a(pg3Var, false);
            default:
                i96 i96Var = (i96) mf4Var;
                if (i96Var != null && i96Var.c(nf4Var)) {
                    return true;
                }
                ((pg3) nf4Var).f = 0;
                return this.b.c(nf4Var);
        }
    }

    @Override // mf4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                mf4 mf4Var = this.d;
                if (mf4Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    mf4Var.d(j, j2);
                    break;
                }
            default:
                mf4 mf4Var2 = this.d;
                if (mf4Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    mf4Var2.d(j, j2);
                    break;
                }
        }
    }

    @Override // mf4
    public final List e() {
        byte b = this.a;
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        byte b = this.a;
        q5b q5bVar = this.b;
        mf4 mf4Var = this.f;
        switch (b) {
            case 0:
                this.c = of4Var;
                if (((yr5) mf4Var) == null) {
                    this.d = q5bVar;
                    q5bVar.f(of4Var);
                    break;
                }
                break;
            default:
                this.c = of4Var;
                if (((i96) mf4Var) == null) {
                    this.d = q5bVar;
                    q5bVar.f(of4Var);
                    break;
                }
                break;
        }
    }

    @Override // mf4
    public final void release() {
        byte b = this.a;
        mf4 mf4Var = this.f;
        switch (b) {
            case 0:
                yr5 yr5Var = (yr5) mf4Var;
                if (yr5Var != null) {
                    yr5Var.release();
                    break;
                }
                break;
            default:
                i96 i96Var = (i96) mf4Var;
                if (i96Var != null) {
                    i96Var.release();
                    break;
                }
                break;
        }
    }
}
