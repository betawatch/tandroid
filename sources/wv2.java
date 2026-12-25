// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wv2 implements uc7, hy3 {
    public final Integer a;
    public lr b;
    public gy3 c;
    public final /* synthetic */ yv2 d;

    public wv2(yv2 yv2Var, Integer num) {
        this.d = yv2Var;
        this.b = yv2Var.b(null);
        this.c = new gy3(yv2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // hy3
    public final void J(int i, qc7 qc7Var) {
        if (b(i, qc7Var)) {
            this.c.e();
        }
    }

    @Override // uc7
    public final void O(int i, qc7 qc7Var, on6 on6Var, h67 h67Var, int i2) {
        if (b(i, qc7Var)) {
            lr lrVar = this.b;
            lrVar.i(new cp((Object) lrVar, (Object) on6Var, (Object) c(h67Var, qc7Var), i2, (byte) 5));
        }
    }

    @Override // hy3
    public final void a(int i, qc7 qc7Var, Exception exc) {
        if (b(i, qc7Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, qc7 qc7Var) {
        qc7 qc7Var2;
        Integer num = this.a;
        yv2 yv2Var = this.d;
        if (qc7Var != null) {
            qc7Var2 = yv2Var.u(num, qc7Var);
            if (qc7Var2 == null) {
                return false;
            }
        } else {
            qc7Var2 = null;
        }
        int w = yv2Var.w(i, num);
        lr lrVar = this.b;
        if (lrVar.b != w || !Objects.equals((qc7) lrVar.c, qc7Var2)) {
            this.b = new lr(yv2Var.c.d, w, (Object) qc7Var2, (byte) 10);
        }
        gy3 gy3Var = this.c;
        if (gy3Var.a == w && Objects.equals(gy3Var.b, qc7Var2)) {
            return true;
        }
        this.c = new gy3(yv2Var.d.c, w, qc7Var2);
        return true;
    }

    public final h67 c(h67 h67Var, qc7 qc7Var) {
        long j = h67Var.f;
        yv2 yv2Var = this.d;
        Integer num = this.a;
        long v = yv2Var.v(j, num);
        long j2 = h67Var.g;
        long v2 = yv2Var.v(j2, num);
        return (v == j && v2 == j2) ? h67Var : new h67(h67Var.a, h67Var.b, h67Var.c, h67Var.d, h67Var.e, v, v2);
    }

    @Override // uc7
    public final void i(int i, qc7 qc7Var, h67 h67Var) {
        if (b(i, qc7Var)) {
            lr lrVar = this.b;
            lrVar.i(new tu6(lrVar, c(h67Var, qc7Var), (byte) 10));
        }
    }

    @Override // uc7
    public final void k(int i, qc7 qc7Var, h67 h67Var) {
        if (b(i, qc7Var)) {
            lr lrVar = this.b;
            h67 c = c(h67Var, qc7Var);
            qc7 qc7Var2 = (qc7) lrVar.c;
            qc7Var2.getClass();
            lrVar.i(new cz2((Object) lrVar, (Object) qc7Var2, (Object) c, (byte) 18));
        }
    }

    @Override // hy3
    public final void m(int i, qc7 qc7Var, f6g f6gVar) {
        if (b(i, qc7Var)) {
            this.c.a(f6gVar);
        }
    }

    @Override // hy3
    public final void o(int i, qc7 qc7Var, int i2) {
        if (b(i, qc7Var)) {
            this.c.c(i2);
        }
    }

    @Override // uc7
    public final void t(int i, qc7 qc7Var, on6 on6Var, h67 h67Var) {
        if (b(i, qc7Var)) {
            lr lrVar = this.b;
            lrVar.i(new sc7(lrVar, on6Var, c(h67Var, qc7Var), (byte) 1));
        }
    }

    @Override // uc7
    public final void v(int i, qc7 qc7Var, on6 on6Var, h67 h67Var) {
        if (b(i, qc7Var)) {
            lr lrVar = this.b;
            lrVar.i(new sc7(lrVar, on6Var, c(h67Var, qc7Var), (byte) 0));
        }
    }

    @Override // uc7
    public final void x(int i, qc7 qc7Var, on6 on6Var, h67 h67Var, IOException iOException, boolean z) {
        if (b(i, qc7Var)) {
            lr lrVar = this.b;
            lrVar.i(new nh(lrVar, on6Var, c(h67Var, qc7Var), iOException, z));
        }
    }

    @Override // hy3
    public final void z(int i, qc7 qc7Var) {
        if (b(i, qc7Var)) {
            this.c.b();
        }
    }
}
