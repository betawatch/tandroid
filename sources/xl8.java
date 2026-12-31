// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xl8 extends zye {
    public static final Object j = new Object();
    public final ww6 e;
    public final boolean f;
    public final boolean g;
    public final rw6 h;
    public final long i;

    public xl8(yl8 yl8Var) {
        this.e = yl8Var.u();
        this.f = yl8Var.c0();
        this.g = yl8Var.u0();
        this.h = yl8Var.P0() ? rw6.f : null;
        this.i = pjf.X(yl8Var.z());
    }

    @Override // zye
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // zye
    public final wye f(int i, wye wyeVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        wyeVar.h(obj, obj, 0, this.i, 0L, false);
        return wyeVar;
    }

    @Override // zye
    public final int h() {
        return 1;
    }

    @Override // zye
    public final Object l(int i) {
        return j;
    }

    @Override // zye
    public final yye m(int i, yye yyeVar, long j2) {
        yyeVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        yyeVar.j = false;
        return yyeVar;
    }

    @Override // zye
    public final int o() {
        return 1;
    }
}
