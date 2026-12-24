// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yv2 implements jd7, jy3 {
    public final Integer a;
    public lr b;
    public iy3 c;
    public final /* synthetic */ aw2 d;

    public yv2(aw2 aw2Var, Integer num) {
        this.d = aw2Var;
        this.b = aw2Var.b(null);
        this.c = new iy3(aw2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // jy3
    public final void J(int i, fd7 fd7Var) {
        if (b(i, fd7Var)) {
            this.c.e();
        }
    }

    @Override // jd7
    public final void O(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var, int i2) {
        if (b(i, fd7Var)) {
            lr lrVar = this.b;
            lrVar.i(new cp((Object) lrVar, (Object) rn6Var, (Object) c(w67Var, fd7Var), i2, (byte) 5));
        }
    }

    @Override // jy3
    public final void a(int i, fd7 fd7Var, Exception exc) {
        if (b(i, fd7Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, fd7 fd7Var) {
        fd7 fd7Var2;
        Integer num = this.a;
        aw2 aw2Var = this.d;
        if (fd7Var != null) {
            fd7Var2 = aw2Var.u(num, fd7Var);
            if (fd7Var2 == null) {
                return false;
            }
        } else {
            fd7Var2 = null;
        }
        int w = aw2Var.w(i, num);
        lr lrVar = this.b;
        if (lrVar.b != w || !Objects.equals((fd7) lrVar.c, fd7Var2)) {
            this.b = new lr(aw2Var.c.d, w, (Object) fd7Var2, (byte) 10);
        }
        iy3 iy3Var = this.c;
        if (iy3Var.a == w && Objects.equals(iy3Var.b, fd7Var2)) {
            return true;
        }
        this.c = new iy3(aw2Var.d.c, w, fd7Var2);
        return true;
    }

    public final w67 c(w67 w67Var, fd7 fd7Var) {
        long j = w67Var.f;
        aw2 aw2Var = this.d;
        Integer num = this.a;
        long v = aw2Var.v(j, num);
        long j2 = w67Var.g;
        long v2 = aw2Var.v(j2, num);
        return (v == j && v2 == j2) ? w67Var : new w67(w67Var.a, w67Var.b, w67Var.c, w67Var.d, w67Var.e, v, v2);
    }

    @Override // jd7
    public final void i(int i, fd7 fd7Var, w67 w67Var) {
        if (b(i, fd7Var)) {
            lr lrVar = this.b;
            lrVar.i(new wu6(lrVar, c(w67Var, fd7Var), (byte) 10));
        }
    }

    @Override // jd7
    public final void k(int i, fd7 fd7Var, w67 w67Var) {
        if (b(i, fd7Var)) {
            lr lrVar = this.b;
            w67 c = c(w67Var, fd7Var);
            fd7 fd7Var2 = (fd7) lrVar.c;
            fd7Var2.getClass();
            lrVar.i(new ez2((Object) lrVar, (Object) fd7Var2, (Object) c, (byte) 18));
        }
    }

    @Override // jy3
    public final void m(int i, fd7 fd7Var, o7g o7gVar) {
        if (b(i, fd7Var)) {
            this.c.a(o7gVar);
        }
    }

    @Override // jy3
    public final void o(int i, fd7 fd7Var, int i2) {
        if (b(i, fd7Var)) {
            this.c.c(i2);
        }
    }

    @Override // jd7
    public final void t(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var) {
        if (b(i, fd7Var)) {
            lr lrVar = this.b;
            lrVar.i(new hd7(lrVar, rn6Var, c(w67Var, fd7Var), (byte) 1));
        }
    }

    @Override // jd7
    public final void v(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var) {
        if (b(i, fd7Var)) {
            lr lrVar = this.b;
            lrVar.i(new hd7(lrVar, rn6Var, c(w67Var, fd7Var), (byte) 0));
        }
    }

    @Override // jd7
    public final void x(int i, fd7 fd7Var, rn6 rn6Var, w67 w67Var, IOException iOException, boolean z) {
        if (b(i, fd7Var)) {
            lr lrVar = this.b;
            lrVar.i(new nh(lrVar, rn6Var, c(w67Var, fd7Var), iOException, z));
        }
    }

    @Override // jy3
    public final void z(int i, fd7 fd7Var) {
        if (b(i, fd7Var)) {
            this.c.b();
        }
    }
}
