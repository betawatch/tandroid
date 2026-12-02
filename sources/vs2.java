// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class vs2 implements w37, ot3 {
    public final Integer a;
    public wp b;
    public nt3 c;
    public final /* synthetic */ xs2 d;

    public vs2(xs2 xs2Var, Integer num) {
        this.d = xs2Var;
        this.b = xs2Var.b(null);
        this.c = new nt3(xs2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // ot3
    public final void I(int i, s37 s37Var) {
        if (a(i, s37Var)) {
            this.c.e();
        }
    }

    @Override // ot3
    public final void N(int i, s37 s37Var, gl2 gl2Var) {
        if (a(i, s37Var)) {
            this.c.a(gl2Var);
        }
    }

    @Override // w37
    public final void O(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, int i2) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new mn((Object) wpVar, (Object) je6Var, (Object) b(gx6Var, s37Var), i2, (byte) 5));
        }
    }

    public final boolean a(int i, s37 s37Var) {
        s37 s37Var2;
        Integer num = this.a;
        xs2 xs2Var = this.d;
        if (s37Var != null) {
            s37Var2 = xs2Var.u(num, s37Var);
            if (s37Var2 == null) {
                return false;
            }
        } else {
            s37Var2 = null;
        }
        int w = xs2Var.w(i, num);
        wp wpVar = this.b;
        if (wpVar.b != w || !Objects.equals((s37) wpVar.c, s37Var2)) {
            this.b = new wp(xs2Var.c.d, w, (Object) s37Var2, (byte) 9);
        }
        nt3 nt3Var = this.c;
        if (nt3Var.a == w && Objects.equals(nt3Var.b, s37Var2)) {
            return true;
        }
        this.c = new nt3(xs2Var.d.c, w, s37Var2);
        return true;
    }

    public final gx6 b(gx6 gx6Var, s37 s37Var) {
        long j = gx6Var.f;
        xs2 xs2Var = this.d;
        Integer num = this.a;
        long v = xs2Var.v(j, num);
        long j2 = gx6Var.g;
        long v2 = xs2Var.v(j2, num);
        return (v == j && v2 == j2) ? gx6Var : new gx6(gx6Var.a, gx6Var.b, gx6Var.c, gx6Var.d, gx6Var.e, v, v2);
    }

    @Override // ot3
    public final void h(int i, s37 s37Var, Exception exc) {
        if (a(i, s37Var)) {
            this.c.d(exc);
        }
    }

    @Override // w37
    public final void j(int i, s37 s37Var, gx6 gx6Var) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new qq6(wpVar, b(gx6Var, s37Var), (byte) 7));
        }
    }

    @Override // w37
    public final void k(int i, s37 s37Var, gx6 gx6Var) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            gx6 b = b(gx6Var, s37Var);
            s37 s37Var2 = (s37) wpVar.c;
            s37Var2.getClass();
            wpVar.h(new bw2((Object) wpVar, (Object) s37Var2, (Object) b, (byte) 18));
        }
    }

    @Override // ot3
    public final void n(int i, s37 s37Var, int i2) {
        if (a(i, s37Var)) {
            this.c.c(i2);
        }
    }

    @Override // w37
    public final void s(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new u37(wpVar, je6Var, b(gx6Var, s37Var), (byte) 1));
        }
    }

    @Override // w37
    public final void u(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new u37(wpVar, je6Var, b(gx6Var, s37Var), (byte) 0));
        }
    }

    @Override // w37
    public final void w(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, IOException iOException, boolean z) {
        if (a(i, s37Var)) {
            wp wpVar = this.b;
            wpVar.h(new zf(wpVar, je6Var, b(gx6Var, s37Var), iOException, z));
        }
    }

    @Override // ot3
    public final void y(int i, s37 s37Var) {
        if (a(i, s37Var)) {
            this.c.b();
        }
    }
}
