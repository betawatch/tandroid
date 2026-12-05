// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ws2 implements h47, qt3 {
    public final Integer a;
    public xp b;
    public pt3 c;
    public final /* synthetic */ ys2 d;

    public ws2(ys2 ys2Var, Integer num) {
        this.d = ys2Var;
        this.b = ys2Var.b(null);
        this.c = new pt3(ys2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // qt3
    public final void I(int i, d47 d47Var) {
        if (b(i, d47Var)) {
            this.c.e();
        }
    }

    @Override // qt3
    public final void N(int i, d47 d47Var, gl2 gl2Var) {
        if (b(i, d47Var)) {
            this.c.a(gl2Var);
        }
    }

    @Override // h47
    public final void O(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var, int i2) {
        if (b(i, d47Var)) {
            xp xpVar = this.b;
            xpVar.h(new nn((Object) xpVar, (Object) ue6Var, (Object) c(rx6Var, d47Var), i2, (byte) 5));
        }
    }

    @Override // qt3
    public final void a(int i, d47 d47Var, Exception exc) {
        if (b(i, d47Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, d47 d47Var) {
        d47 d47Var2;
        Integer num = this.a;
        ys2 ys2Var = this.d;
        if (d47Var != null) {
            d47Var2 = ys2Var.u(num, d47Var);
            if (d47Var2 == null) {
                return false;
            }
        } else {
            d47Var2 = null;
        }
        int w = ys2Var.w(i, num);
        xp xpVar = this.b;
        if (xpVar.b != w || !Objects.equals((d47) xpVar.c, d47Var2)) {
            this.b = new xp(ys2Var.c.d, w, (Object) d47Var2, (byte) 9);
        }
        pt3 pt3Var = this.c;
        if (pt3Var.a == w && Objects.equals(pt3Var.b, d47Var2)) {
            return true;
        }
        this.c = new pt3(ys2Var.d.c, w, d47Var2);
        return true;
    }

    public final rx6 c(rx6 rx6Var, d47 d47Var) {
        long j = rx6Var.f;
        ys2 ys2Var = this.d;
        Integer num = this.a;
        long v = ys2Var.v(j, num);
        long j2 = rx6Var.g;
        long v2 = ys2Var.v(j2, num);
        return (v == j && v2 == j2) ? rx6Var : new rx6(rx6Var.a, rx6Var.b, rx6Var.c, rx6Var.d, rx6Var.e, v, v2);
    }

    @Override // h47
    public final void j(int i, d47 d47Var, rx6 rx6Var) {
        if (b(i, d47Var)) {
            xp xpVar = this.b;
            xpVar.h(new cr6(xpVar, c(rx6Var, d47Var), (byte) 7));
        }
    }

    @Override // h47
    public final void k(int i, d47 d47Var, rx6 rx6Var) {
        if (b(i, d47Var)) {
            xp xpVar = this.b;
            rx6 c = c(rx6Var, d47Var);
            d47 d47Var2 = (d47) xpVar.c;
            d47Var2.getClass();
            xpVar.h(new bw2((Object) xpVar, (Object) d47Var2, (Object) c, (byte) 18));
        }
    }

    @Override // qt3
    public final void n(int i, d47 d47Var, int i2) {
        if (b(i, d47Var)) {
            this.c.c(i2);
        }
    }

    @Override // h47
    public final void s(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var) {
        if (b(i, d47Var)) {
            xp xpVar = this.b;
            xpVar.h(new f47(xpVar, ue6Var, c(rx6Var, d47Var), (byte) 1));
        }
    }

    @Override // h47
    public final void u(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var) {
        if (b(i, d47Var)) {
            xp xpVar = this.b;
            xpVar.h(new f47(xpVar, ue6Var, c(rx6Var, d47Var), (byte) 0));
        }
    }

    @Override // h47
    public final void w(int i, d47 d47Var, ue6 ue6Var, rx6 rx6Var, IOException iOException, boolean z) {
        if (b(i, d47Var)) {
            xp xpVar = this.b;
            xpVar.h(new ag(xpVar, ue6Var, c(rx6Var, d47Var), iOException, z));
        }
    }

    @Override // qt3
    public final void y(int i, d47 d47Var) {
        if (b(i, d47Var)) {
            this.c.b();
        }
    }
}
