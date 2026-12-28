// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wi9 {
    public final ui0 a;
    public final int b;
    public final ui0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public wi9(ui0 ui0Var, ui0 ui0Var2, int i) {
        this.a = ui0Var;
        this.b = i;
        this.c = ui0Var2;
    }

    public static void b(ui0 ui0Var) {
        byte b = ui0Var.n;
        if (b == 2) {
            evh.q(b == 2);
            ui0Var.n = (byte) 1;
            ui0Var.x();
        }
    }

    public static boolean k(ui0 ui0Var) {
        return ui0Var.n != 0;
    }

    public static void o(ui0 ui0Var, long j) {
        ui0Var.H = true;
        if (ui0Var instanceof xge) {
            xge xgeVar = (xge) ui0Var;
            evh.q(xgeVar.H);
            xgeVar.f0 = j;
        }
    }

    public final void a(ui0 ui0Var, we3 we3Var) {
        evh.q(this.a == ui0Var || this.c == ui0Var);
        if (k(ui0Var)) {
            if (ui0Var == ((ui0) we3Var.e)) {
                we3Var.f = null;
                we3Var.e = null;
                we3Var.a = true;
            }
            b(ui0Var);
            evh.q(ui0Var.n == 1);
            ui0Var.c.b();
            ui0Var.n = (byte) 0;
            ui0Var.r = null;
            ui0Var.s = null;
            ui0Var.H = false;
            ui0Var.p();
            ui0Var.K = null;
            ui0Var.L = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        ui0 ui0Var = this.c;
        return (k ? 1 : 0) + ((ui0Var == null || !k(ui0Var)) ? 0 : 1);
    }

    public final ui0 d(g07 g07Var) {
        f1a f1aVar;
        if (g07Var == null || (f1aVar = g07Var.c[this.b]) == null) {
            return null;
        }
        ui0 ui0Var = this.a;
        if (ui0Var.r == f1aVar) {
            return ui0Var;
        }
        ui0 ui0Var2 = this.c;
        if (ui0Var2 == null || ui0Var2.r != f1aVar) {
            return null;
        }
        return ui0Var2;
    }

    public final boolean e(g07 g07Var, ui0 ui0Var) {
        if (ui0Var == null) {
            return true;
        }
        f1a[] f1aVarArr = g07Var.c;
        int i = this.b;
        f1a f1aVar = f1aVarArr[i];
        f1a f1aVar2 = ui0Var.r;
        if (f1aVar2 == null) {
            return true;
        }
        if (f1aVar2 == f1aVar) {
            if (f1aVar == null || ui0Var.k()) {
                return true;
            }
            g07 g07Var2 = g07Var.m;
            if (g07Var.g.f && g07Var2 != null && g07Var2.e && ((ui0Var instanceof xge) || (ui0Var instanceof om7) || ui0Var.y >= g07Var2.e())) {
                return true;
            }
        }
        do {
            g07Var = g07Var.m;
            if (g07Var == null) {
                return false;
            }
        } while (!Objects.equals(g07Var.c[i], ui0Var.r));
        return true;
    }

    public final boolean f() {
        ui0 ui0Var = this.a;
        boolean l = k(ui0Var) ? ui0Var.l() : true;
        ui0 ui0Var2 = this.c;
        return (ui0Var2 == null || ui0Var2.n == 0) ? l : l & ui0Var2.l();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(g07 g07Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(g07Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(g07Var) == this.c);
    }

    public final boolean i(g07 g07Var) {
        return d(g07Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        ui0 ui0Var = this.c;
        ui0Var.getClass();
        return ui0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                ui0 ui0Var = this.a;
                evh.q(ui0Var.n == 0);
                ui0Var.c.b();
                ui0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ui0 ui0Var2 = this.c;
            ui0Var2.getClass();
            evh.q(ui0Var2.n == 0);
            ui0Var2.c.b();
            ui0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(ui0 ui0Var, g07 g07Var, gxe gxeVar, we3 we3Var) {
        ui0 ui0Var2;
        byte b;
        byte b2;
        f1a[] f1aVarArr = g07Var.c;
        if (ui0Var == null || ui0Var.n == 0 || (ui0Var == (ui0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ui0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        f1a f1aVar = ui0Var.r;
        int i = this.b;
        Object[] objArr = f1aVar != f1aVarArr[i];
        boolean r = gxeVar.r(i);
        if (!r || objArr != false) {
            if (!ui0Var.H) {
                ra4 ra4Var = ((ra4[]) gxeVar.d)[i];
                int length = ra4Var != null ? ra4Var.length() : 0;
                dt4[] dt4VarArr = new dt4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    ra4Var.getClass();
                    dt4VarArr[i2] = ra4Var.i(i2);
                }
                f1a f1aVar2 = f1aVarArr[i];
                f1aVar2.getClass();
                ui0Var.C(dt4VarArr, f1aVar2, g07Var.e(), g07Var.p, g07Var.g.a);
                return 3;
            }
            if (!ui0Var.l()) {
                return 0;
            }
            a(ui0Var, we3Var);
            if (!r || g()) {
                l(ui0Var == ui0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        ui0 ui0Var = this.c;
        if (ui0Var == null || ui0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        ui0 ui0Var = this.a;
        byte b2 = ui0Var.n;
        if (b2 == 1 && this.d != 5) {
            evh.q(b2 == 1);
            ui0Var.n = (byte) 2;
            ui0Var.w();
            return;
        }
        ui0 ui0Var2 = this.c;
        if (ui0Var2 == null || (b = ui0Var2.n) != 1 || this.d == 4) {
            return;
        }
        evh.q(b == 1);
        ui0Var2.n = (byte) 2;
        ui0Var2.w();
    }
}
