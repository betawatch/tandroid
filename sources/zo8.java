// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zo8 extends cne {
    public static final Object j = new Object();
    public final nz6 e;
    public final boolean f;
    public final boolean g;
    public final hz6 h;
    public final long i;

    public zo8(ap8 ap8Var) {
        this.e = ap8Var.u();
        this.f = ap8Var.c0();
        this.g = ap8Var.u0();
        this.h = ap8Var.P0() ? hz6.f : null;
        this.i = t7f.X(ap8Var.z());
    }

    @Override // cne
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // cne
    public final zme f(int i, zme zmeVar, boolean z) {
        fa faVar = fa.c;
        Object obj = j;
        zmeVar.h(obj, obj, 0, this.i, 0L, false);
        return zmeVar;
    }

    @Override // cne
    public final int h() {
        return 1;
    }

    @Override // cne
    public final Object l(int i) {
        return j;
    }

    @Override // cne
    public final bne m(int i, bne bneVar, long j2) {
        bneVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        bneVar.j = false;
        return bneVar;
    }

    @Override // cne
    public final int o() {
        return 1;
    }
}
