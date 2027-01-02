// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vka implements e84 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public g84 f;
    public p8f g;

    public vka(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            fce.a();
            return 0;
        }
        p8f p8fVar = this.g;
        p8fVar.getClass();
        int f = p8fVar.f(f84Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        int i = this.b;
        int i2 = this.a;
        d7i.q((i2 == -1 || i == -1) ? false : true);
        r18 r18Var = new r18(i);
        ((ab3) f84Var).j(r18Var.a, 0, i, false);
        return r18Var.H() == i2;
    }

    @Override // e84
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.f = g84Var;
        p8f D1 = g84Var.D1(1024, 4);
        this.g = D1;
        vo4 vo4Var = new vo4();
        String str = this.c;
        vo4Var.r = ch7.n(str);
        vo4Var.s = ch7.n(str);
        dja.s(vo4Var, D1);
        this.f.J0();
        this.f.I1(new xka());
        this.e = (byte) 1;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
