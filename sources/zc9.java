// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zc9 {
    public final vg0 a;
    public final int b;
    public final vg0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public zc9(vg0 vg0Var, vg0 vg0Var2, int i) {
        this.a = vg0Var;
        this.b = i;
        this.c = vg0Var2;
    }

    public static void b(vg0 vg0Var) {
        byte b = vg0Var.n;
        if (b == 2) {
            yye.p(b == 2);
            vg0Var.n = (byte) 1;
            vg0Var.x();
        }
    }

    public static boolean k(vg0 vg0Var) {
        return vg0Var.n != 0;
    }

    public static void o(vg0 vg0Var, long j) {
        vg0Var.E = true;
        if (vg0Var instanceof lob) {
            lob lobVar = (lob) vg0Var;
            yye.p(lobVar.E);
            lobVar.c0 = j;
        }
    }

    public final void a(vg0 vg0Var, oc3 oc3Var) {
        yye.p(this.a == vg0Var || this.c == vg0Var);
        if (k(vg0Var)) {
            if (vg0Var == ((vg0) oc3Var.e)) {
                oc3Var.f = null;
                oc3Var.e = null;
                oc3Var.a = true;
            }
            b(vg0Var);
            yye.p(vg0Var.n == 1);
            vg0Var.c.t();
            vg0Var.n = (byte) 0;
            vg0Var.r = null;
            vg0Var.s = null;
            vg0Var.E = false;
            vg0Var.q();
            vg0Var.H = null;
            vg0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        vg0 vg0Var = this.c;
        return (k ? 1 : 0) + ((vg0Var == null || !k(vg0Var)) ? 0 : 1);
    }

    public final vg0 d(cv6 cv6Var) {
        jv9 jv9Var;
        if (cv6Var == null || (jv9Var = cv6Var.c[this.b]) == null) {
            return null;
        }
        vg0 vg0Var = this.a;
        if (vg0Var.r == jv9Var) {
            return vg0Var;
        }
        vg0 vg0Var2 = this.c;
        if (vg0Var2 == null || vg0Var2.r != jv9Var) {
            return null;
        }
        return vg0Var2;
    }

    public final boolean e(cv6 cv6Var, vg0 vg0Var) {
        if (vg0Var == null) {
            return true;
        }
        jv9[] jv9VarArr = cv6Var.c;
        int i = this.b;
        jv9 jv9Var = jv9VarArr[i];
        jv9 jv9Var2 = vg0Var.r;
        if (jv9Var2 == null) {
            return true;
        }
        if (jv9Var2 == jv9Var) {
            if (jv9Var == null || vg0Var.m()) {
                return true;
            }
            cv6 cv6Var2 = cv6Var.m;
            if (cv6Var.g.f && cv6Var2 != null && cv6Var2.e && ((vg0Var instanceof lob) || (vg0Var instanceof hh7) || vg0Var.y >= cv6Var2.e())) {
                return true;
            }
        }
        do {
            cv6Var = cv6Var.m;
            if (cv6Var == null) {
                return false;
            }
        } while (!Objects.equals(cv6Var.c[i], vg0Var.r));
        return true;
    }

    public final boolean f() {
        vg0 vg0Var = this.a;
        boolean n = k(vg0Var) ? vg0Var.n() : true;
        vg0 vg0Var2 = this.c;
        return (vg0Var2 == null || vg0Var2.n == 0) ? n : n & vg0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(cv6 cv6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(cv6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(cv6Var) == this.c);
    }

    public final boolean i(cv6 cv6Var) {
        return d(cv6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        vg0 vg0Var = this.c;
        vg0Var.getClass();
        return vg0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                vg0 vg0Var = this.a;
                yye.p(vg0Var.n == 0);
                vg0Var.c.t();
                vg0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            vg0 vg0Var2 = this.c;
            vg0Var2.getClass();
            yye.p(vg0Var2.n == 0);
            vg0Var2.c.t();
            vg0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(vg0 vg0Var, cv6 cv6Var, u4c u4cVar, oc3 oc3Var) {
        vg0 vg0Var2;
        byte b;
        byte b2;
        jv9[] jv9VarArr = cv6Var.c;
        if (vg0Var == null || vg0Var.n == 0 || (vg0Var == (vg0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (vg0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        jv9 jv9Var = vg0Var.r;
        int i = this.b;
        Object[] objArr = jv9Var != jv9VarArr[i];
        boolean q = u4cVar.q(i);
        if (!q || objArr != false) {
            if (!vg0Var.E) {
                n74 n74Var = ((n74[]) u4cVar.d)[i];
                int length = n74Var != null ? n74Var.length() : 0;
                ip4[] ip4VarArr = new ip4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    n74Var.getClass();
                    ip4VarArr[i2] = n74Var.i(i2);
                }
                jv9 jv9Var2 = jv9VarArr[i];
                jv9Var2.getClass();
                vg0Var.C(ip4VarArr, jv9Var2, cv6Var.e(), cv6Var.p, cv6Var.g.a);
                return 3;
            }
            if (!vg0Var.n()) {
                return 0;
            }
            a(vg0Var, oc3Var);
            if (!q || g()) {
                l(vg0Var == vg0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        vg0 vg0Var = this.c;
        if (vg0Var == null || vg0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        vg0 vg0Var = this.a;
        byte b2 = vg0Var.n;
        if (b2 == 1 && this.d != 5) {
            yye.p(b2 == 1);
            vg0Var.n = (byte) 2;
            vg0Var.w();
            return;
        }
        vg0 vg0Var2 = this.c;
        if (vg0Var2 == null || (b = vg0Var2.n) != 1 || this.d == 4) {
            return;
        }
        yye.p(b == 1);
        vg0Var2.n = (byte) 2;
        vg0Var2.w();
    }
}
