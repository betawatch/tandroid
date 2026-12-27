// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj8 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk8 b;

    public /* synthetic */ wj8(yk8 yk8Var, byte b) {
        this.a = b;
        this.b = yk8Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        yk8 yk8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                zt1 zt1Var = yk8Var.M;
                if (zt1Var != null) {
                    zt1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                yk8Var.r = false;
                yk8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    yk8Var.I0();
                    yk8Var.finishFragment();
                    yk8Var.Q0();
                    break;
                }
                break;
        }
    }
}
