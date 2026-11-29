// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yi8 extends cvb {
    public static final Object j = new Object();
    public final dv6 e;
    public final boolean f;
    public final boolean g;
    public final xu6 h;
    public final long i;

    public yi8(zi8 zi8Var) {
        this.e = zi8Var.u();
        this.f = zi8Var.c0();
        this.g = zi8Var.u0();
        this.h = zi8Var.P0() ? xu6.f : null;
        this.i = ifc.T(zi8Var.z());
    }

    @Override // cvb
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // cvb
    public final zub f(int i, zub zubVar, boolean z) {
        ea eaVar = ea.c;
        Object obj = j;
        zubVar.h(obj, obj, 0, this.i, 0L, false);
        return zubVar;
    }

    @Override // cvb
    public final int h() {
        return 1;
    }

    @Override // cvb
    public final Object l(int i) {
        return j;
    }

    @Override // cvb
    public final bvb m(int i, bvb bvbVar, long j2) {
        bvbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        bvbVar.j = false;
        return bvbVar;
    }

    @Override // cvb
    public final int o() {
        return 1;
    }
}
