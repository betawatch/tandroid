// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z4b {
    public xi7 a;
    public rxb b;
    public int c;
    public int d;
    public float e;

    public final void a(xi7 xi7Var) {
        this.a = xi7Var;
        if (xi7Var == null) {
            this.c = vxb.u0(vxb.u8, this.b);
            this.d = vxb.u0(vxb.m8, this.b);
            this.c = hp2.f(this.e, this.c, 603979776);
            this.d = hp2.f(this.e, this.d, -1);
            return;
        }
        int c = xi7Var.c(vxb.I.o());
        int d = xi7Var.d(vxb.I.o());
        rxb rxbVar = this.b;
        int f = hp2.f(0.75f, d, c);
        int u0 = bm.B(f) > 0.721f ? vxb.u0(vxb.p6, rxbVar) : vxb.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = bm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = hp2.f(this.e, this.c, 603979776);
        this.d = hp2.f(this.e, this.d, -1);
    }
}
