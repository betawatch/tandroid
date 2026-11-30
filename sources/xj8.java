// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xj8 extends xvb {
    public static final Object j = new Object();
    public final lv6 e;
    public final boolean f;
    public final boolean g;
    public final fv6 h;
    public final long i;

    public xj8(yj8 yj8Var) {
        this.e = yj8Var.u();
        this.f = yj8Var.c0();
        this.g = yj8Var.u0();
        this.h = yj8Var.P0() ? fv6.f : null;
        this.i = egc.T(yj8Var.z());
    }

    @Override // xvb
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // xvb
    public final uvb f(int i, uvb uvbVar, boolean z) {
        ea eaVar = ea.c;
        Object obj = j;
        uvbVar.h(obj, obj, 0, this.i, 0L, false);
        return uvbVar;
    }

    @Override // xvb
    public final int h() {
        return 1;
    }

    @Override // xvb
    public final Object l(int i) {
        return j;
    }

    @Override // xvb
    public final wvb m(int i, wvb wvbVar, long j2) {
        wvbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        wvbVar.j = false;
        return wvbVar;
    }

    @Override // xvb
    public final int o() {
        return 1;
    }
}
