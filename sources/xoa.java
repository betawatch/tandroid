// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xoa implements n84 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public p84 f;
    public o4c g;

    public xoa(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // n84
    public final int b(o84 o84Var, w11 w11Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            wtb.g();
            return 0;
        }
        o4c o4cVar = this.g;
        o4cVar.getClass();
        int f = o4cVar.f(o84Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        int i = this.b;
        int i2 = this.a;
        yye.p((i2 == -1 || i == -1) ? false : true);
        b08 b08Var = new b08(i);
        ((lb3) o84Var).d(b08Var.a, 0, i, false);
        return b08Var.H() == i2;
    }

    @Override // n84
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.f = p84Var;
        o4c e0 = p84Var.e0(1024, 4);
        this.g = e0;
        hp4 hp4Var = new hp4();
        String str = this.c;
        hp4Var.r = lh7.n(str);
        hp4Var.s = lh7.n(str);
        mqb.v(hp4Var, e0);
        this.f.D();
        this.f.m0(new zoa());
        this.e = (byte) 1;
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
