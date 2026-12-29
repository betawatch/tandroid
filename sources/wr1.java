// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr1 implements vm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wr1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // vm7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = ((xr1) obj).b;
                if (i > 0 && yv1Var.getParentActivity() != null) {
                    v41.b0(yv1Var).m(this.b ? u41.K : u41.M, i, 0, 0, yv1Var.Na).j();
                    break;
                }
                break;
            default:
                f51 f51Var = (f51) obj;
                yv1 yv1Var2 = ((xr1) f51Var.c).b;
                if (i < 50) {
                    yv1Var2.Sa(yv1Var2.w4, true);
                    break;
                } else {
                    bxb bxbVar = yv1Var2.e;
                    k2d k2dVar = yv1Var2.f;
                    boolean z = this.b;
                    qk.r(yv1Var2, true, bxbVar, k2dVar, false, false, false, z, new md1(f51Var, z));
                    break;
                }
        }
    }
}
